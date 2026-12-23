# Tu Tu Ru!

A Soulflame horn with a sense of humor. When you give or receive an Entice buff, hear Mayuri’s “Tu Tu Ru!” from *Steins;Gate*. The plugin includes **one fixed recording**. There’s nothing else to download, and players can’t choose a different sound.

## When does it play?

| What happens | What you hear |
| --- | --- |
| You buff one or more allies | One “Tu Tu Ru!” |
| Another player buffs you | One “Tu Tu Ru!” |
| Your horn reaches nobody | The usual game audio |
| Another player’s horn misses you | The usual game audio |

A failed click, an expired buff or a chat message on its own never plays the clip. A familiar spoken phrase may be easier for some players with hearing loss to pick out among other game sounds.

## Setup

Once RuneLite approves and publishes the plugin, enable **Tu Tu Ru!** in the Plugin Hub. Keep the relevant sound effects and area sounds enabled. Playback follows the matching channel’s volume setting. Only you hear the replacement.

The WAV is packaged inside the plugin. The plugin ignores external files, including any previously installed tuturu.wav. If playback fails, the native effect passes through.

## Scope and review

This source awaits RuneLite review. No specific encounter is approved by this project. There is no region filter in this proposal. Reviewers should explicitly evaluate eligibility in Yama and Theatre of Blood.

Only positive English game messages can arm a replacement. A matching sound event within 55 client cycles starts playback. Only the horn whoosh (10220), fire (10233) and buff (10236) are eligible. Players cannot configure sound IDs, triggers or timers. There is no boss tracking, prayer advice, automation or network access.

The plugin does not replay earlier sounds. A late or missing confirmation can leave some or all of the original audio intact. A sound with no source could overlap another horn in the same window. The game may apply additional distance or mixer processing after the event. Live timing, volume and overlapping horns still need testing.

## Development

Run `gradle test` with Gradle 8 and JDK 17. The code targets Java 11. Fourteen JUnit tests were run against RuneLite 1.13.10. They check the bundled recording, confirmation messages and sound events, including all 16-bit IDs outside the three horn sounds. Live gameplay and the Hub build have not been tested.

The event meanings follow the [Soulflame Horn plugin](https://github.com/Scaleee/soulflame-horn-plugin/tree/d9c6fdc14f229f8c20a2a34060b22eed5f2b0f2b). Sound IDs use RuneLite gameval constants.

## Recording credits

The bundled voice clip is Mayuri’s “Tu Tu Ru!” from *Steins;Gate*, sourced from [Myinstants](https://www.myinstants.com/en/instant/tuturu/). The project owner has confirmed permission to redistribute this recording. The BSD license covers the code only. Rights to the recording remain with its respective owners.
