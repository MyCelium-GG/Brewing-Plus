# Changelog

All notable changes to Brewing+ are documented here.
The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/).
Brewing+ is versioned semantically (`MAJOR.MINOR.PATCH`).
It runs on Minecraft 26.4 (Fabric only for now), 26.3, 26.2 and 26.1 (Fabric + Forge + NeoForge, Java 25) and requires
[Mycel](https://github.com/MyCelium-GG/MyCel-Lib) (`my.celium.org`).

## [1.5.4] - 2026-12-18

### Changed
- NeoForge and Forge: also for Minecraft 26.4.1.
- Requires Mycel 1.9.2 or newer.

### Fixed
- NeoForge 26.4: no more crash at startup on NeoForge 26.4.0.6-beta and newer (NeoForge renamed the HUD event the mod draws with).
- Forge 26.4: no more crash at startup on Forge 26.4-67.0.6 and newer, which includes Forge for 26.4.1 (Forge removed the call the mod used to add its settings screen).

## [1.5.3] - 2026-12-17

### Changed
- Fabric: also for Minecraft 26.4.1 (the 26.4 jar runs on it unchanged).
- Requires Mycel 1.9.1 or newer.

## [1.5.2] - 2026-12-11

### Added
- Forge support on Minecraft 26.4.

### Changed
- Requires Mycel 1.8.2 or newer.

## [1.5.1] - 2026-12-09

### Added
- NeoForge support on Minecraft 26.4.

### Changed
- Requires Mycel 1.8.1 or newer.

## [1.5.0] - 2026-12-08

### Added
- Minecraft 26.4 support on Fabric. Forge and NeoForge follow as soon as they support 26.4.

### Changed
- Requires Mycel 1.8.0 or newer.

## [1.4.0] - 2026-11-27

### Changed
- The guide looks like a vanilla screen now: a grey window in the middle of the screen with normal Minecraft buttons, inventory slots, a checkbox for "Have all" and the creative inventory's scrollbar. One button switches the bottle type (All, Potion, Splash, Lingering).
- The hint beside the brewing stand uses the same grey panel as the stand, and the card you see when looking at a stand is drawn like an item tooltip. The card is wider, so long next steps fit.

### Fixed
- Fabric: the look-at card and the "your potions are ready" message never showed, because the mod's network messages were not registered on Fabric.

## [1.3.0] - 2026-11-19

### Added
- In 11 languages: English, German, Spanish, French, Dutch, Brazilian Portuguese, Russian, Polish, Italian, Japanese and Simplified Chinese. Messages from the server reach each player in their own game language.

### Changed
- Needs Mycel 1.7.0.

## [1.2.0] - 2026-11-16

### Added
- Your potions are ready: when a brew you started finishes, a chat line tells you what is ready and where the stand is ("Ready: 3 x Awkward Potion   14 blocks south"). Tracking a potion in the guide adds its next step ("Next for Potion of Swiftness: Sugar (last step)"). Setting `readyMessage`.
- Look at a brewing stand to see a card with its bottles, the brew's time left, how many brews of fuel are left and the tracked potion's next step. Setting `standCard`.
- Both need Brewing+ on the server too (always there in singleplayer). On a server with Brewing+, players without the mod still get a plain chat line when their brew is ready.

### Changed
- Installed without Mycel, the game still starts: Brewing+ stays off and says in chat that Mycel is missing, with a download link.
- New icon: a real brewing stand with a Potion of Healing and a Potion of Swiftness in front of a blurred crimson forest.

## [1.1.2] - 2026-11-04

### Changed
- Built for Mycel 1.6.1: chat messages get the new MyCelium look, and Mycel can share anonymous stats if you agree. What is sent: https://wiki.mycelium-gg.org/privacy#mycel-stats

### Added
- Anonymous stats (which potions and ingredients get looked up and tracked) so we know what to improve. They follow your answer on Mycel's stats screen; nothing else is asked. What is sent: https://wiki.mycelium-gg.org/privacy#stats-brewingplus

## [1.1.1] - 2026-11-02

### Changed
- Settings screen: on/off settings now show their real state when it opens (fixed in Mycel).
- Built against the newest Fabric API, Forge and NeoForge, including the first stable NeoForge for 26.3.

## [1.1.0] - 2026-10-28

### Added

- Minecraft 26.2 and 26.1 (26.1, 26.1.1, 26.1.2) support. Each release now
  has jars for 26.3, 26.2 and 26.1 on Fabric, Forge and NeoForge; pick the
  ones named for your Minecraft.

### Changed

- Requires Mycel 1.5.1 (for the same Minecraft version).

## [1.0.3] - 2026-10-26

### Changed

- Requires Mycel 1.4.1.

### Fixed

- NeoForge no longer stops at a warning screen during start-up because of
  this mod's icon setting.

## [1.0.2] - 2026-10-25

### Changed

- Requires Mycel 1.4.0. Operators now get one chat line per session when a
  MyCelium mod has an update, and `/mycel mods` marks it.

## [1.0.1] - 2026-10-23

### Changed

- Requires Mycel 1.3.1. The guide and brewing stand hints draw with Mycel's
  shared wiki theme (`MycelTheme`) instead of a private copy; same colors.

## [1.0.0] - 2026-10-20

### Added

- Initial release.
- Potion button on the brewing stand opens a guide (the stand stays open).
- **Potions** page: every potion the world can brew, filterable by
  potion / splash / lingering, searchable by name or ingredient, and a
  **Have all** filter for what you can brew right now. Each potion shows its
  full chain from a water bottle with per-step ingredient counts, what it
  brews into next, other recipes that make it, missing ingredients and the
  stand's remaining fuel.
- **Ingredients** page: every reagent and every recipe it is used in.
- **Track at stand**: ghost of the next ingredient in the stand and a card
  with the next step, wrapping to fit small screens; flags wrong
  ingredients, dead-end bottles, mixed bottles and missing fuel.
- Recipes read from the integrated server in singleplayer (datapacks
  included); on remote servers, vanilla recipes filtered by the server's
  reagent list, with unknown server reagents marked.
- Config (`config/brewingplus.json`): `enabled`, `showButton`,
  `showStandHint`, `debug`; live reload via `/mycel reload brewingplus`;
  config screen available from the mod list on Forge and NeoForge.
- Client-side only, no keybinds. Built on Mycel 1.3.0
  (`com.github.MyCelium-GG:MyCel-Lib:1.3.0` via JitPack).
