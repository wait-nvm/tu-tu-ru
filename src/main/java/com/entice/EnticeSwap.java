package com.entice;

import java.util.Locale;
import java.util.function.IntPredicate;
import net.runelite.api.ChatMessageType;
import net.runelite.api.gameval.SoundEffectID;

/** No sound mapping input. Only a native horn event after a positive message can play. */
final class EnticeSwap
{
    // A client cycle is 20 ms. Allow the animation time to reach its fire frame.
    private static final int WINDOW = 55;
    private static final String RECEIVED = " encourages you with their soulflame horn";
    private int start;
    private String caster;
    private boolean active;
    private boolean played;

    void reset()
    {
        active = false;
        caster = null;
    }

    void message(ChatMessageType type, String raw, String self, int cycle)
    {
        if (type != ChatMessageType.GAMEMESSAGE || raw == null || self == null)
        {
            return;
        }
        String line = normalize(raw);
        if (line.startsWith("you blow your horn into the wind"))
        {
            reset();
            return;
        }
        String sender;
        int suffix = line.indexOf(RECEIVED);
        if (line.startsWith("you encourage nearby allies"))
        {
            sender = normalize(self);
        }
        else if (suffix > 0)
        {
            sender = line.substring(0, suffix).trim();
        }
        else
        {
            return;
        }
        if (sender.isEmpty() || (active && start == cycle && sender.equals(caster)))
        {
            return;
        }
        active = true;
        played = false;
        start = cycle;
        caster = sender;
    }

    private static String normalize(String value)
    {
        return value.toLowerCase(Locale.ROOT).replaceAll("<[^>]*>|@[a-z0-9_]+@", "")
            .replace('\u00a0', ' ').replace('_', ' ').trim();
    }

    boolean replace(int id, String source, String self, int cycle, int volume, IntPredicate play)
    {
        if (!active || volume <= 0 || cycle - start < 0 || cycle - start > WINDOW)
        {
            return false;
        }
        if (!matches(id, source, self))
        {
            return false;
        }
        if (!played)
        {
            played = play.test(volume);
            active = played;
        }
        return played;
    }

    private boolean matches(int id, String source, String self)
    {
        if (id == SoundEffectID.YAMA_SOULFLAME_HORN_BUFF_01)
        {
            return source == null || (self != null && normalize(source).equals(normalize(self)));
        }
        if (id == SoundEffectID.YAMA_SOULFLAME_HORN_FIRE_01 ||
            id == SoundEffectID.YAMA_SOULFLAME_HORN_WHOOSH_01)
        {
            return source == null || normalize(source).equals(caster);
        }
        return false;
    }
}
