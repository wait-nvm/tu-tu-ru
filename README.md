# Tu Tu Ru!

Replace the Soulflame horn with Mayuri’s famous “Tu Tu Ru!” from *Steins;Gate* for a laugh. A familiar voice can also be easier to distinguish for players who have trouble hearing the original horn.

## When does it play?

One local clip plays when you buff at least one ally with Entice or another player buffs you, provided the game confirms the buff and sends a matching horn sound. Blow the horn into the wind and you get the usual sound. Someone else’s cast that misses you, an unsuccessful click and a buff expiring never trigger the clip by themselves.

## Setup after Plugin Hub approval

1. Install **Tu Tu Ru!** through the official RuneLite Plugin Hub once available.
2. Supply your own short audio file that you have permission to use. Name it `tuturu.wav` and place it directly inside `~/.runelite/` on macOS or Linux, or `%USERPROFILE%\.runelite\` on Windows. On Mac, press Shift + Command + G in Finder and paste the folder path.
3. Use a PCM WAV up to 1 MiB. A mono 16-bit file at 44.1 kHz works well. Keep the relevant sound effects and area sounds enabled. The plugin uses the volume setting of the matching channel.

No recording is bundled or downloaded. The change is local. If the file cannot play, the plugin leaves native audio alone.

## Scope and review

This source awaits RuneLite review. No specific encounter is approved by this project. There is no region filter in this proposal. Reviewers should explicitly evaluate eligibility in Yama and Theatre of Blood.

Only positive English game messages can arm a replacement. A matching sound event within 55 client cycles starts playback. Only the horn whoosh (10220), fire (10233) and buff (10236) are eligible. Players cannot configure sound IDs, triggers or timers. There is no boss tracking, prayer advice, automation or network access.

The plugin does not replay earlier sounds. A late or missing confirmation can leave some or all of the original audio intact. A sound with no source could overlap another horn in the same window. The game may apply additional distance or mixer processing after the event. Live timing, volume and overlapping horns still need testing.

## Development

Run `gradle test` with Gradle 8 and JDK 17. The code targets Java 11. Twelve JUnit tests were run directly against RuneLite 1.13.10. They simulate confirmation messages and audio events, including all 16-bit IDs outside the three horn sounds. Live gameplay and the Hub build have not been tested.

The event meanings follow the [Soulflame Horn plugin](https://github.com/Scaleee/soulflame-horn-plugin/tree/d9c6fdc14f229f8c20a2a34060b22eed5f2b0f2b). Sound IDs use RuneLite gameval constants.
