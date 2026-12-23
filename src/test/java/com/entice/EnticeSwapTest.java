package com.entice;

import static net.runelite.api.ChatMessageType.*;
import static org.junit.Assert.*;
import org.junit.Test;

public class EnticeSwapTest
{
    private final EnticeSwap swap = new EnticeSwap();
    private int calls;
    private static final String SENT = "You encourage nearby allies with your soulflame horn.";
    private static final String GOT = "<col=ff0000>Other</col> encourages you with their soulflame horn.";
    private static final String MISS = "You blow your horn into the wind.";

    private void game(String text)
    {
        swap.message(GAMEMESSAGE, text, "Me", 100);
    }

    private boolean sound(int id, String source, String self, int cycle)
    {
        return swap.replace(id, source, self, cycle, 70, v -> ++calls > 0);
    }

    @Test public void successfulCast()
    {
        game(SENT);
        assertEquals(0, calls);
        assertTrue(sound(10220, "Me", "Me", 108));
        assertTrue(sound(10233, "Me", "Me", 113));
        assertTrue(sound(10236, null, "Me", 116));
        assertEquals(1, calls);
    }

    @Test public void received()
    {
        game(GOT);
        assertEquals(0, calls);
        assertTrue(sound(10233, "Other", "Me", 110));
        assertTrue(sound(10236, "Me", "Me", 110));
        assertFalse(sound(10233, "Stranger", "Me", 110));
    }

    @Test public void missKeepsOriginal()
    {
        game(MISS);
        assertEquals(0, calls);
        assertFalse(sound(10220, "Me", "Me", 112));
    }

    @Test public void missClearsWindow()
    {
        game(SENT);
        sound(10233, "Me", "Me", 100);
        game(MISS);
        assertEquals(1, calls);
        assertFalse(sound(10220, null, "Me", 112));
    }

    @Test public void noFakeChatOrExpiry()
    {
        swap.message(PUBLICCHAT, GOT, "Me", 100);
        game("Your soulflame horn's effect fades away.");
        game("You do not have enough special attack energy.");
        assertEquals(0, calls);
    }

    @Test public void unrelatedSoundsAndLateEventsPass()
    {
        game(GOT);
        assertFalse(sound(10214, null, "Me", 115));
        assertFalse(sound(10233, null, "Me", 156));
        assertFalse(sound(10236, "Other", "Me", 115));
    }

    @Test public void playbackFailure()
    {
        game(SENT);
        assertFalse(swap.replace(10233, "Me", "Me", 100, 80, v -> false));
        assertFalse(sound(10233, null, "Me", 101));
    }

    @Test public void noNearbyTrigger()
    {
        assertFalse(sound(10233, "Other", "Me", 110));
        assertEquals(0, calls);
    }

    @Test public void onePlaybackPerConfirmation()
    {
        game(GOT);
        assertTrue(sound(10236, "Me", "Me", 100));
        game(GOT);
        assertTrue(sound(10233, "Other", "Me", 107));
        assertEquals(1, calls);
        swap.reset();
        assertFalse(sound(10236, null, "Me", 110));
    }

    @Test public void mutedChannelStaysSilent()
    {
        game(GOT);
        assertFalse(swap.replace(10236, "Me", "Me", 105, 0, v -> ++calls > 0));
        assertEquals(0, calls);
    }

    @Test public void noAlertFromChatAlone()
    {
        game(SENT);
        game(GOT);
        assertFalse(sound(10233, "Other", "Me", 200));
        assertEquals(0, calls);
    }

    @Test public void everyOtherSoundPasses()
    {
        game(SENT);
        for (int i = 0; i <= 65535; i++)
        {
            if (i != 10220 && i != 10233 && i != 10236)
            {
                assertFalse(sound(i, null, "Me", 101));
            }
        }
        assertEquals(0, calls);
    }
}
