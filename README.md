![Brewing+](docs/img/page/title.png)

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/brewing-plus"><img src="https://img.shields.io/curseforge/dt/1756438?style=flat-square&logo=curseforge&logoColor=white&label=downloads&color=F16436" alt="CurseForge downloads"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/brewing-plus/files"><img src="https://img.shields.io/badge/Minecraft-26.1%20--%2026.4-62B47A?style=flat-square" alt="Minecraft 26.1 to 26.4"></a>
  <img src="https://img.shields.io/badge/loaders-Fabric%2C%20Forge%2C%20NeoForge-1E88E5?style=flat-square" alt="Fabric, Forge, NeoForge">
  <img src="https://img.shields.io/badge/side-client%2C%20server%20optional-8E44AD?style=flat-square" alt="Client side, server optional">
  <img src="https://img.shields.io/badge/Java-25-E76F00?style=flat-square&logo=openjdk&logoColor=white" alt="Java 25">
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="https://img.shields.io/badge/requires-Mycel-F16436?style=flat-square&logo=curseforge&logoColor=white" alt="Requires Mycel"></a>
  <a href="https://wiki.mycelium-gg.org/brewingplus/"><img src="https://img.shields.io/badge/docs-wiki-0A7BBB?style=flat-square" alt="Docs on the wiki"></a>
  <a href="https://github.com/MyCelium-GG/Brewing-Plus/blob/main/LICENSE"><img src="https://img.shields.io/github/license/MyCelium-GG/Brewing-Plus?style=flat-square&color=F2C14E" alt="License"></a>
</p>

<p align="center">
  <a href="https://wiki.mycelium-gg.org/brewingplus/"><img src="docs/img/page/b-wiki.png" alt="Wiki" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="docs/img/page/b-mycel.png" alt="Get Mycel" height="45"></a>
</p>

![Looking at a brewing stand: 3 Water Bottles, brewing with Nether Wart, 59 brews of fuel left, next ingredient Golden Carrot](docs/img/page/stand-card.png)

![What it does](docs/img/page/h-what-it-does.png)

Nobody remembers every potion recipe. Brewing+ puts them where you need them: on the brewing stand. Pick a potion and it shows the whole way from a water bottle to the finished potion, which ingredients you already carry, and what to add next.

![The guide](docs/img/page/h-the-guide.png)

Click the potion button on the brewing stand, no key needed. The guide lists every potion the game can brew, including splash and lingering ones.

Search for a potion or for an ingredient. Type "carrot" and it finds Night Vision. Turn on **Have all** to see only what you can brew right now with the things in your inventory.

![The guide showing every step of a Splash Potion of Night Vision](docs/img/page/guide-splash-night-vision.png)

![Step by step](docs/img/page/h-step-by-step.png)

Track a potion and the brewing stand shows the next ingredient right in its slot, with how many steps are left. You put it in, wait, and the next one appears.

![A tracked potion: the brewing stand shows the next ingredient and how many steps are left](docs/img/page/stand-hint-next.png)

![Walk away while it brews](docs/img/page/h-walk-away-while-it-brews.png)

You don't have to stand there and wait. When your potions are done, a chat message tells you what's ready, where the stand is, and what comes next.

Look at any brewing stand to see what's inside, how much time is left and how much fuel it has, without opening it.

![How to install](docs/img/page/h-how-to-install.png)

Put Brewing+ and Mycel, the small library all our mods use, into your mods folder. On Fabric you also need Fabric API. The guide runs in your own game and works on every server. The ready message and the look at the stand also need it on the server. In singleplayer everything works.

- **Minecraft**: 26.1 to 26.4
- **Loaders**: Fabric, Forge and NeoForge
- **Java**: 25
- **Languages**: English, German, Spanish, French, Dutch, Brazilian Portuguese, Russian, Polish, Italian, Japanese, Simplified Chinese

![Settings](docs/img/page/h-settings.png)

The settings are in `config/brewingplus.json`. You can also change them in game: from the mod list, on Fabric with Mod Menu, or with `/mycel set brewingplus`.

| Key | Default | What it does |
| --- | --- | --- |
| `enabled` | `true` | Master switch. Set it to `false` and the button and stand hint disappear until you flip it back. |
| `showButton` | `true` | Show the guide button on brewing stand screens. The button is added when the stand opens, so a change shows up the next time you open one. |
| `showStandHint` | `true` | While a potion is tracked, show the ghost ingredient and the next-step card at the stand. Turn it off if you only want the guide. |
| `readyMessage` | `true` | A chat line when a brew you started finishes, with the tracked potion's next step. See your potions are ready. |
| `standCard` | `true` | Look at a brewing stand to see its bottles, time left and fuel. See the stand card. |
| `debug` | `false` | Write recipe loading, guide clicks and filters to the game log (lines tagged `[debug]`). Handy when reporting a problem; leave it off otherwise. |

![Anonymous stats](docs/img/page/h-anonymous-stats.png)

Brewing+ can send anonymous stats and errors in its own code. In your own game a screen asks you first, and nothing is sent before you agree. On servers it is on unless the owner sets `shareStats` and `shareErrors` to `false` in `config/mycel.json`. Nothing is sent on the very first start. [What is sent](https://wiki.mycelium-gg.org/privacy#stats-brewingplus)

Every detail is on the wiki.

<p align="center">
  <a href="https://wiki.mycelium-gg.org/brewingplus/"><img src="docs/img/page/b-wiki.png" alt="Wiki" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="docs/img/page/b-mycel.png" alt="Get Mycel" height="45"></a>
</p>

![More from MyCelium](docs/img/page/h-more-from-mycelium.png)

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/anvil-cost-calculator"><img src="docs/img/page/b-anvil-cost-calculator.png" alt="Anvil Cost Calculator" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/better-librarians"><img src="docs/img/page/b-better-librarians.png" alt="Better Librarians" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/item-highlighter-mod"><img src="docs/img/page/b-itemhighlighter.png" alt="ItemHighlighter" height="45"></a>
</p>
