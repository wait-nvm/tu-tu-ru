# Tu Tu Ru!

Give successful Soulflame horn specials a different voice. This plugin uses one local file named `tuturu.wav`. It ships without audio and never downloads or uploads sound files.

## Add the sound

1. Record yourself saying “Tu Tu Ru!” or use a short recording you have permission to use. Export it as a **16-bit PCM WAV**. Mono at 44.1 kHz is recommended. Keep it under 1 MiB. Renaming an MP3 does not convert it.
2. Name it exactly **tuturu.wav**. Check for a hidden second extension like `tuturu.wav.wav`.
3. Once available in the Plugin Hub, enable **Tu Tu Ru!** to create its folder. Place the file in that folder using the instructions below. If you previously saved it in the main RuneLite folder, move it here.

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

A successful English Entice game message and a matching native sound must occur in that order within 55 client cycles. Only the horn whoosh (10220), fire (10233) and buff (10236) can be replaced. These IDs are fixed. There are no boss triggers, timers displayed to the player, overlays, network requests or automatic inputs. The proposal has no regional exclusions and awaits review.

A late or missing confirmation may leave the original sound intact. Overlapping horns without source information may be indistinguishable. Live timing and mixing still need testing.

## Development

Run `gradle test` using Gradle 8 and JDK 17. The source targets Java 11. The event meanings follow the [Soulflame Horn plugin](https://github.com/Scaleee/soulflame-horn-plugin/tree/d9c6fdc14f229f8c20a2a34060b22eed5f2b0f2b).
