# Changelog

All notable changes to UselessPlugin will be documented in this file.

## [1.0.0] - 2025-11-21

### Added
#### Commands
- `/clutch` - Teleport to build height with random survival item
- `/pain` - Set max health to 0.5 hearts
- `/straightdown` - Remove all blocks below player
- `/fakeop <player>` - Troll players with fake OP (drops pants on command use)
- `/fakeban <player>` - Kick player with fake ban message
- `/baby` - Make player tiny (requires 1.20.6+)
- `/giant` - Make player huge (requires 1.20.6+)
- `/beans` - Fill inventory with beans
- `/mobshaming <player>` - Spawn judging villager
- `/uselessitems` - Get all chaos items
- `/toggleoneblock` - Enable one-item-at-a-time mode
- `/togglemoon` - Enable moon physics
- `/chaos` - Manually trigger random chaos event

#### Chaos Events (Auto-trigger)
- Inventory Salad - Shuffles player inventories
- Falling Floor - Blocks become falling blocks
- Fake Lag - Teleport player back with fake connection messages
- Random Yeet - Launch players randomly
- Mob Swap - Swap positions with nearby mobs
- Slippery Hands - 5% chance to drop placed blocks
- Anti-Gravity - Levitation effect
- Sound Spam - Random scary sounds
- Explosive Mining - 1% fake TNT on mining

#### Items
- Yeet Stick - Throw offhand items
- Obsidian Boat - Sinks in water
- Potion of Corruption - Kick with fake error
- Potion of Despawning - Spectator mode for 30 seconds
- Lashing Potato - Fishing rod pulls YOU
- Invisibility Cloak - Grants invisibility while worn
- Lead Boots - Heavy slowness boots
- Hot Potato - Random fire damage
- Sponge of Soaking - Places water instead of absorbing
- Ender Pearl of Confusion - Random teleport

#### Enchantments (Lore-based)
- Fairness - Give enemy your gear
- Rocks - Fill inventory with cobblestone on hit
- Eco-Friendly - Dead mobs become trees
- Disloyalty - Trident returns to hurt you
- Knock-BAD - Pull enemies toward you

#### Special Mobs
- Mob Stacking - Stack mobs on your head
- Love Creepers - Heal players instead of damage
- Diamond Chickens - Rare diamond-laying chickens
- Ghost Cows - Invisible glowing cows
- Long Zombies - Zombies spawn stacked
- Speedy Turtles - Turtles with Speed V

#### Configuration
- Configurable chaos event interval
- Toggle individual events/mobs/mechanics
- Performance tuning options

### Technical
- Error handling and try-catch blocks
- Null checks for commands
- Optimized task scheduling (20 ticks instead of 1)
- Proper cleanup on disable
- Comprehensive logging

### Documentation
- Detailed README with all features
- BUILD.md with compilation instructions
- DEPLOYMENT.md with production checklist
- GitHub Actions CI/CD workflow
- .gitignore for clean repository

## [Unreleased]

### Planned Features
- Config-based event enable/disable (currently hardcoded)
- Custom messages in config.yml
- More special armor pieces
- Additional chaos events
- Statistics tracking
- Admin GUI for configuration

---

## Version Format
This project uses [Semantic Versioning](https://semver.org/):
- **MAJOR**: Incompatible API changes or Minecraft version updates
- **MINOR**: New features in a backwards-compatible manner
- **PATCH**: Backwards-compatible bug fixes
