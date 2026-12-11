# ✨ CustomEnchantments

🌍 **English** | [Русский](README.ru.md)

[![Paper/Spigot](https://img.shields.io/badge/Paper%2FSpigot-1.16.5-blue)](https://papermc.io)
[![Java](https://img.shields.io/badge/Java-16-orange)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Build-Maven-red)](https://maven.apache.org/)

A plugin for Minecraft servers (Paper/Spigot, version 1.16.5) that expands the standard enchantment system by adding unique "mechanics" for tools, weapons, and armor, as well as an archeology system with artifacts.

---

## 🚀 Features

- **Anvil integration:** custom enchantments can be combined and transferred to items via the anvil.
- **Rarity and balance:** every enchantment has its own rarity, level cap, and level-up costs.
- **Vanilla enchanting table support:** enchantments are discoverable in the enchanting table.
- **Grindstone handling:** custom enchantments are properly removed (with XP refund) on the grindstone.
- **NamespacedKey registration:** guaranteed compatibility with other plugins.

---

## 📜 Enchantments

### ⚔️ Combat

| Name | Max level | Item | Description |
| :--- | :---: | :--- | :--- |
| Жажда крови | 4 | Sword, Axe | Restores health to the attacker by stealing hearts from the enemy. Chance and drain increase with level. |
| Заморозка | 2 | Sword | Applies a slowing effect to the enemy. Chance and duration increase with level. |
| Громовержец | 5 | Axe | Strikes the enemy with a lightning bolt, dealing significant damage. Chance increases with level. |
| Светлый след | 1 | Sword, Axe | Highlights the enemy for a while. |
| Отравление | 2 | Sword, Axe | Applies a poisoning effect to the enemy. Chance and effect strength increase with level. |
| Иссушение | 4 | Sword | Applies a withering effect to the enemy. Chance and effect strength increase with level. |
| Проклятие ифрита | 1 | Chestplate | While worn, prevents fire damage, but the wearer still takes damage from water and rain. |
| Огненные шипы | 4 | Chestplate | Ignites a player who attacks a player/mob wearing this chestplate. Ignite duration and damage to the chestplate increase with level. |

### ⛏️ Tools and mining

| Name | Max level | Item | Description |
| :--- | :---: | :--- | :--- |
| Археология | 3 | Shovel, Pickaxe | Allows you to find rare artifacts with a chance. Chance increases with level. |
| Обжиг | 1 | Axe, Shovel, Pickaxe | Smelts the broken block automatically. |
| Садоводство | 3 | Hoe | Allows you to plant seeds from your inventory by right-clicking. Planting area increases with level. |
| Спешный | 2 | Axe, Pickaxe | Applies the "Haste" effect to the player using the tool. Chance and effect strength increase with level. |
| Премиум | 3 | Sword, Pickaxe | Allows you to gain more experience. Bonus XP increases with level. |
| Эффективная пахота | 3 | Hoe | Allows you to till a larger area. Area increases with level. |
| Пересадка | 1 | Hoe, Axe | The crop replants itself automatically during harvesting. |

---

## 🛠 Technical information

The plugin uses the `NamespacedKey` system to register enchantments (`customenchants:...`), ensuring compatibility with other plugins. Enchantments are integrated with the vanilla enchanting table, anvil, and grindstone. Interface language (messages and enchantment names) is configurable: set `language: en` or `language: ru` in `config.yml`; texts are stored in `lang/en.yml` and `lang/ru.yml`.

---

## ⚙️ Installation

1. Download the compiled `.jar` file.
2. Place it in the `/plugins/` folder of your server.
3. Restart the server.
4. Done! New enchantments will begin appearing in the game.

## 🔨 Building from source

```bash
git clone https://github.com/Zvezdo444et/CustomEnchantments.git
cd CustomEnchantments
mvn package
```

The finished plugin jar will be in the `target/` folder.
