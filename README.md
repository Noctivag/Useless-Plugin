# UselessPlugin

A comprehensive chaos and troll plugin for Paper/Spigot servers (1.21.1+). Everything is **100% server-side** - no client mods required!

## Features

### 🎮 Chaotic Commands
- `/clutch` - Teleports you to build height with one random item to survive
- `/pain` - Sets max health to 0.5 hearts
- `/straightdown` - Removes all blocks below you
- `/fakeop <player>` - Trolls a player with fake OP status
- `/baby` - Makes you tiny (uses 1.20.6+ scale attribute)
- `/giant` - Makes you huge
- `/beans` - Fills inventory with beans
- `/mobshaming <player>` - Spawns a judging villager that follows them
- `/fakeban <player>` - Kicks a player with a fake ban message
- `/uselessitems` - Gives you all the useless items and weapons
- `/chaos` - Manually trigger a random chaos event

### 🎲 Random Chaos Events
Triggers automatically every 5 minutes (configurable):
- **Inventory Salad** - Shuffles everyone's inventory
- **Falling Floor** - Blocks under you become falling blocks
- **Fake Lag** - Teleports you back with fake "Connection Lost" messages
- **Random Yeet** - Launches you in a random direction
- **Mob Swap** - Swaps your position with a nearby mob
- **Slippery Hands** - 5% chance to drop blocks when placing
- **Anti-Gravity** - Levitation for 10 seconds
- **Sound Spam** - Plays random scary sounds

### 🗡️ Lore-Based Enchantments
Weapons with special lore text trigger effects:
- **Fairness** - Gives your opponent a copy of your weapon and armor
- **Rocks** - Fills your inventory with cobblestone on hit
- **Eco-Friendly** - Killed mobs become trees
- **Disloyalty** - Trident returns to hurt you
- **Knock-BAD** - Pulls enemies toward you instead of away

### 🎁 Useless Items
- **Yeet Stick** - Right-click to throw your offhand item
- **Obsidian Boat** - A boat that sinks in water
- **Potion of Corruption** - Kicks you with fake error message
- **Potion of Despawning** - Spectator mode for 30 seconds
- **Lashing Potato** - Fishing rod that pulls YOU to the hook
- **Invisibility Cloak** - Leather chestplate that grants invisibility
- **Lead Boots** - Heavy boots that slow you down
- **Hot Potato** - Randomly sets you on fire
- **Sponge of Soaking** - Places water instead of absorbing it
- **Ender Pearl of Confusion** - Teleports you to a random location

### 🐔 Special Mobs
- **Mob Stacking** - Shift + right-click mobs to pick them up and stack them
- **Love Creepers** - Explode with hearts and heal players
- **Diamond Chickens** - Rare chickens that lay diamonds
- **Ghost Cows** - Invisible but glowing cows
- **Long Mobs** - Zombies spawn stacked on each other
- **Speedy Turtles** - Turtles with Speed V

### 🌙 Game Modes
- `/toggleoneblock` - Can only hold one item at a time
- `/togglemoon` - Moon physics (high jump + slow falling)

## Installation

1. Download the plugin JAR
2. Place in your `plugins/` folder
3. Restart the server
4. Edit `plugins/UselessPlugin/config.yml` to adjust chaos interval

## Configuration

```yaml
# Interval for Chaos Events in seconds (default: 300 = 5 minutes)
chaos-interval: 300

# Enable/Disable specific chaos events
events:
  inventory-salad: true
  falling-floor: true
  fake-lag: true
  random-yeet: true
  mob-swap: true
```

## Building

```bash
mvn clean package
```

The compiled JAR will be in `target/useless-plugin-1.0-SNAPSHOT.jar`

## Permissions

- `useless.admin` - Access to all commands (default: op)

## Requirements

- Paper/Spigot 1.21.1+
- Java 21+
- Some features (baby/giant) require 1.20.6+ for scale attribute

## Credits

Inspired by HighlandChaos, Knarfy's chaos videos, and various Minecraft April Fools features.