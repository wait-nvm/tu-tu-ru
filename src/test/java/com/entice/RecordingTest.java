package com.entice;

import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Base64;
import org.junit.Test;
import static org.junit.Assert.*;

public class RecordingTest
{
    @Test public void exactRecordingIsPackaged() throws Exception
    {
        try (InputStream stream = getClass().getResourceAsStream(EnticePlugin.CLIP))
        {
            assertNotNull(stream);
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(stream.readAllBytes());
            assertEquals("35oP23iTg4pEx6LF19cp2Hur/BV6DyAOrEugnToor58=", Base64.getEncoder().encodeToString(digest));
        }
    }

    @Test public void recordingIsMonoPcm() throws Exception
    {
        try (InputStream stream = getClass().getResourceAsStream(EnticePlugin.CLIP))
        {
            assertNotNull(stream);
            try (javax.sound.sampled.AudioInputStream decoded =
                javax.sound.sampled.AudioSystem.getAudioInputStream(new java.io.BufferedInputStream(stream)))
            {
                assertEquals(1, decoded.getFormat().getChannels());
                assertEquals(16, decoded.getFormat().getSampleSizeInBits());
                assertEquals(44100, decoded.getFormat().getSampleRate(), 0.01);
                assertEquals(javax.sound.sampled.AudioFormat.Encoding.PCM_SIGNED, decoded.getFormat().getEncoding());
                assertEquals(52860L, decoded.getFrameLength());
            }
        }
    }
}
