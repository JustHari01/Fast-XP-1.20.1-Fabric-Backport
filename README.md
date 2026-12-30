# Fast XP (UNOFFICIAL)

Independent Minecraft 1.20.1 Fabric client backport based on [Fast XP by Shikaru0](https://modrinth.com/mod/fast-xp). Install Fabric API. No server installation required. Only use where permitted. High rates can cause lag or disconnects.

Hold Use with experience bottles, splash potions, lingering potions, eggs or snowballs. Glass bottles take priority when looking at water or a water cauldron. /cFastXPRate and /cFastFillRate report session rates. Append 0 through 50 to change the extra interaction budget per tick (default 5). Zero disables extra actions. Ordinary Minecraft use still applies. A new press attempts at most one extra interaction. The backport follows the configured Use key, stops on loss of focus and checks item cooldowns and interaction results.

Reference artifact fastexp-1.0.0.jar listed for 1.21.1, SHA-256 2b02e93f5c314ad6e7c6ca6826475fdf1cabd11f3cd4ebb38f8d10763a7cb4aa. Its embedded license and manifest say CC0-1.0. The upstream [repository](https://github.com/Shikaru0/fast-xp/tree/ce9a04c4d1433dd03510b004d3dea2d6ed7491cf) and project page specify MIT. This implementation uses MIT and retains Shikaru's notice. No upstream artwork bundled.

Run gradle build with Gradle 8.14.3 and Java 21 targeting Java 17. The checkRepeat task tests interaction budgets and early stopping. In-game behavior remains unverified.

AI tools assisted with backport development, testing and documentation.
