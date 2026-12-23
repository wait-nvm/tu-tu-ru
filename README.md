# Tu Tu Ru!

Give successful Soulflame horn specials a different voice. This plugin uses one local file named `tuturu.wav`. It ships without audio and never downloads or uploads sound files.

## Add the sound

1. [Preview Tu Tu Ru! on Myinstants](https://www.myinstants.com/en/instant/tuturu/) or [download the MP3 directly](https://www.myinstants.com/media/sounds/tuturu_1.mp3). Both links open Myinstants. You can also record your own voice. Use a recording you have permission to use.
2. **Convert the MP3 to WAV** in an audio editor. Export as 16-bit PCM WAV, preferably mono at 44.1 kHz, under 1 MiB. Save it as **tuturu.wav**. Renaming the extension alone won’t convert the audio. If you have FFmpeg, run this in your download folder (adjust the input filename if needed).

   ```sh
   ffmpeg -i tuturu_1.mp3 -ac 1 -ar 44100 -c:a pcm_s16le tuturu.wav
   ```

3. In RuneLite’s Plugin Hub, install and enable **Tu Tu Ru!** to create its folder. Place the file in that folder using the instructions below. If you previously saved it in the main RuneLite folder, move it here.

| System | How to open the folder |
| --- | --- |
| Windows | Press Win + R, enter `%USERPROFILE%\.runelite\plugin-data\tu-tu-ru` and press Enter. |
| macOS | In Finder press Shift + Command + G, enter `~/.runelite/plugin-data/tu-tu-ru` and press Return. |
| Linux | In your file manager press Ctrl + L, enter `~/.runelite/plugin-data/tu-tu-ru` and press Enter. |

4. Turn up the in-game sound effects and area sounds. The plugin reads the file on each successful special. No restart is needed.

To restore the original sound, disable the plugin or remove the file. If the file is missing, too large or cannot be played, the game keeps its original sound.

## When it plays

The clip plays once when you buff at least one ally or another player buffs you. A missed special keeps its normal audio. A nearby cast that misses you, a failed click and a buff expiring do not trigger playback.

## Review notes

A successful English Entice game message and a matching native sound must occur in that order within 55 client cycles. Only the horn whoosh (10220), fire (10233) and buff (10236) can be replaced. These IDs are fixed. There are no boss triggers, timers displayed to the player, overlays, network requests or automatic inputs. The [merged Plugin Hub submission](https://github.com/runelite/plugin-hub/pull/22999) has no regional exclusions.

A late or missing confirmation may leave the original sound intact. Overlapping horns without source information may be indistinguishable. Live timing and mixing still need testing.

## Development

Run `gradle test` using Gradle 8 and JDK 17. The source targets Java 11. The event meanings follow the [Soulflame Horn plugin](https://github.com/Scaleee/soulflame-horn-plugin/tree/d9c6fdc14f229f8c20a2a34060b22eed5f2b0f2b).
