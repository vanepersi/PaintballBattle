# PaintballBattle (Paper 26.1.2+)

Paper 26 port of [Ajneb97/PaintballBattle](https://github.com/Ajneb97/PaintballBattle).

## Compatibility

- Minecraft / Paper **26.1.2+**
- Java **25**

## Build

```bash
./gradlew jar
```

Output: `build/libs/PaintballBattle-1.12.0-paper26.jar`

## Notes

- Fixes CraftBukkit remapping crash (`ServerVersion.org.bukkit.craftbukkit`)
- Updates particles / potion / entity names for modern Paper
- Keeps existing `plugins/PaintballBattle/` data (arenas, players, shop)

MIT License — original copyright Ajneb97.
