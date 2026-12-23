package com.entice;

import javax.inject.Inject;
import net.runelite.api.Actor;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.Player;
import net.runelite.api.events.AreaSoundEffectPlayed;
import net.runelite.api.events.ChatMessage;
import net.runelite.api.events.GameStateChanged;
import net.runelite.api.events.SoundEffectPlayed;
import net.runelite.client.audio.AudioPlayer;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.util.Filepath;

@PluginDescriptor(
    name = "Tu Tu Ru!",
    internalName = "tu-tu-ru",
    description = "Replaces successful Soulflame horn sounds with your local tuturu.wav. See 'Add the sound' on the Plugin Hub page for the MP3 and setup.",
    tags = {"horn", "soulflame", "entice", "sound", "tuturu"}
)
public class EnticePlugin extends Plugin
{
    @Inject private Client client;
    @Inject private AudioPlayer audio;
    private final EnticeSwap swap = new EnticeSwap();

    private Filepath clip;

    @Override
    protected void startUp() throws Exception
    {
        Filepath folder = getPluginDirectory();
        folder.createDirectories();
        clip = folder.joinSegment("tuturu.wav");
    }

    @Subscribe
    public void onChatMessage(ChatMessage event)
    {
        Player local = client.getLocalPlayer();
        if (local != null)
        {
            swap.message(event.getType(), event.getMessage(), local.getName(),
                client.getGameCycle());
        }
    }

    private boolean play(int volume)
    {
        if (volume <= 0)
        {
            return false;
        }
        try
        {
            if (clip == null || !clip.isFile() || clip.size() > 1024 * 1024)
            {
                return false;
            }
            audio.play(clip, (float) (20 * Math.log10(volume / 127.0)));
            return true;
        }
        catch (Exception unavailable)
        {
            // Preserve native audio on missing, invalid or unsupported audio.
            return false;
        }
    }

    private boolean matches(int id, Actor source, int volume)
    {
        Player local = client.getLocalPlayer();
        return local != null && (source == null || source instanceof Player)
            && swap.replace(id, source == null ? null : source.getName(),
                local.getName(), client.getGameCycle(), volume, this::play);
    }

    @Subscribe
    public void onAreaSoundEffectPlayed(AreaSoundEffectPlayed event)
    {
        if (matches(event.getSoundId(), event.getSource(), client.getPreferences().getAreaSoundEffectVolume()))
        {
            event.consume();
        }
    }

    @Subscribe
    public void onSoundEffectPlayed(SoundEffectPlayed event)
    {
        if (matches(event.getSoundId(), event.getSource(), client.getPreferences().getSoundEffectVolume()))
        {
            event.consume();
        }
    }

    @Subscribe
    public void onGameStateChanged(GameStateChanged event)
    {
        if (event.getGameState() != GameState.LOGGED_IN)
        {
            swap.reset();
        }
    }

    @Override
    protected void shutDown()
    {
        clip = null;
        swap.reset();
    }
}
