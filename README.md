# Fabric Enchantment Disabler

Server-side Fabric mod for Minecraft 1.18.2 that blocks chosen enchantments on specific items through a JSONC config file.

![Fabric](https://img.shields.io/badge/Fabric-Server--side-DBD0B4?style=flat-square)
![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
[![License](https://img.shields.io/badge/license-MIT-blue?style=flat-square)](https://github.com/jukefr/fabric-enchantment-disabler/blob/main/LICENSE)
[![Ko-fi](https://img.shields.io/badge/Ko--fi-Support-FF5E5B?style=flat-square&logo=ko-fi&logoColor=white)](https://ko-fi.com/cmoswipe)

> This is a server-side mod. Clients do not need to install it.

## Requirements

- Minecraft 1.18.2 server with Fabric Loader (`0.14.21`+)
- [Fabric API](https://modrinth.com/mod/fabric-api) (`0.76.0+1.18.2`)

## Configuration

The mod reads `config/fabric-enchantment-disabler.jsonc`. Entries use Minecraft translation strings:

```jsonc
{
  "configVersion": 1,
  "debugAllAvailableEnchantments": false,
  "debugAllAvailableItems": false,
  "disabledEnchantments": [
    "enchantment.minecraft.mending",
    "enchantment.minecraft.unbreaking",
    "enchantment.minecraft.efficiency"
  ],
  "disableOnItems": [
    "item.minecraft.netherite_sword",
    "item.minecraft.netherite_pickaxe",
    "item.minecraft.netherite_axe",
    "item.minecraft.netherite_shovel",
    "item.minecraft.netherite_hoe",
    "item.minecraft.netherite_helmet"
  ]
}
```

In its current state, the mod applies to new items and enchanting attempts; it does not retroactively strip enchantments from existing items in inventories.

Set `debugAllAvailableEnchantments` or `debugAllAvailableItems` to `true` to dump valid translation keys into the server log.

## Build from source

Requires JDK 17.

```bash
git clone https://github.com/jukefr/fabric-enchantment-disabler.git
cd fabric-enchantment-disabler
./gradlew build
```

Built JARs appear in `build/libs/`.

## License

MIT. See [LICENSE](./LICENSE).
