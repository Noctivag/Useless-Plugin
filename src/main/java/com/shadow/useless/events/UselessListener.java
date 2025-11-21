package com.shadow.useless.events;

import com.shadow.useless.UselessPlugin;
import com.shadow.useless.commands.ChaoticCommands;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.*;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;
import org.bukkit.metadata.FixedMetadataValue;

import java.util.List;
import java.util.Random;

public class UselessListener implements Listener {

    private final UselessPlugin plugin;
    private final Random random = new Random();

    public UselessListener(UselessPlugin plugin) {
        this.plugin = plugin;
    }

    public static boolean oneBlockMode = false;

    @EventHandler
    public void onCommandPreprocess(PlayerCommandPreprocessEvent event) {
        Player player = event.getPlayer();
        if (ChaoticCommands.fakeOpPlayers.contains(player.getUniqueId())) {
            if (event.getMessage().startsWith("/")) {
                event.setCancelled(true);
                player.sendMessage(Component.text("I'm sorry, but you do not have permission to perform this command. Please contact the server administrators if you believe that this is in error.", NamedTextColor.RED));
                
                if (random.nextDouble() < 0.2) {
                    // 20% chance to drop pants
                    ItemStack leggings = player.getInventory().getLeggings();
                    if (leggings != null && leggings.getType() != Material.AIR) {
                        player.getWorld().dropItemNaturally(player.getLocation(), leggings);
                        player.getInventory().setLeggings(null);
                        player.sendMessage(Component.text("Oops, your pants fell down.", NamedTextColor.YELLOW));
                    }
                }
            }
        }
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        ItemStack item = event.getItem();

        if (item == null || !item.hasItemMeta()) return;
        
        Component displayName = item.getItemMeta().displayName();
        if (displayName == null) return;

        // Yeet Stick
        if (displayName.equals(Component.text("Yeet Stick", NamedTextColor.GOLD).decoration(TextDecoration.ITALIC, false))) {
            if (event.getAction().isRightClick()) {
                ItemStack offhand = player.getInventory().getItemInOffHand();
                if (offhand.getType() != Material.AIR) {
                    player.getWorld().dropItem(player.getEyeLocation(), offhand).setVelocity(player.getLocation().getDirection().multiply(2));
                    player.getInventory().setItemInOffHand(null);
                    player.sendMessage(Component.text("YEET!", NamedTextColor.GOLD));
                }
            }
        }
        
        // Obsidian Boat (Placement logic is tricky, better to handle VehicleCreateEvent or just spawn it manually if right clicked on water?)
        // Actually, let's just check if they place it.
        if (displayName.equals(Component.text("Obsidian Boat", NamedTextColor.DARK_PURPLE).decoration(TextDecoration.ITALIC, false))) {
             if (event.getAction().isRightClick() && event.getClickedBlock() != null) {
                 event.setCancelled(true);
                 // Spawn custom boat logic would go here, but for simplicity let's just spawn a boat and add a tag/metadata to it
                 // to handle sinking in a task.
                 Boat boat = (Boat) player.getWorld().spawnEntity(event.getClickedBlock().getLocation().add(0, 1, 0), EntityType.OAK_BOAT);
                 boat.customName(Component.text("Obsidian Boat"));
                 boat.setCustomNameVisible(true);
                 // Remove item
                 item.setAmount(item.getAmount() - 1);
             }
        }
    }

    @EventHandler
    public void onConsume(PlayerItemConsumeEvent event) {
        ItemStack item = event.getItem();
        if (!item.hasItemMeta()) return;
        Component displayName = item.getItemMeta().displayName();
        if (displayName == null) return;

        if (displayName.equals(Component.text("Potion of Corruption", NamedTextColor.DARK_RED).decoration(TextDecoration.ITALIC, false))) {
            event.setCancelled(true); // Don't actually drink it, just kick
            event.getPlayer().kick(Component.text("Internal Server Error: java.lang.NullPointerException at com.mojang.server.MinecraftServer.tick(MinecraftServer.java:123)"));
        }

        if (displayName.equals(Component.text("Potion of Despawning", NamedTextColor.GRAY).decoration(TextDecoration.ITALIC, false))) {
            Player player = event.getPlayer();
            player.setGameMode(GameMode.SPECTATOR);
            player.sendMessage(Component.text("You have despawned.", NamedTextColor.GRAY));
            
            new BukkitRunnable() {
                @Override
                public void run() {
                    if (player.isOnline()) {
                        player.setGameMode(GameMode.SURVIVAL);
                        player.sendMessage(Component.text("You have respawned.", NamedTextColor.GREEN));
                    }
                }
            }.runTaskLater(plugin, 600L); // 30 seconds
        }
    }

    @EventHandler
    public void onFish(PlayerFishEvent event) {
        if (event.getState() == PlayerFishEvent.State.IN_GROUND || event.getState() == PlayerFishEvent.State.CAUGHT_ENTITY) {
            Player player = event.getPlayer();
            ItemStack item = player.getInventory().getItemInMainHand();
            if (!item.hasItemMeta()) return;
            Component displayName = item.getItemMeta().displayName();
            
            if (displayName != null && displayName.equals(Component.text("Lashing Potato", NamedTextColor.GOLD).decoration(TextDecoration.ITALIC, false))) {
                Location hookLoc = event.getHook().getLocation();
                Location playerLoc = player.getLocation();
                Vector direction = hookLoc.toVector().subtract(playerLoc.toVector()).normalize().multiply(2.0);
                player.setVelocity(direction);
            }
        }
    }

    @EventHandler
    public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {
        if (event.getDamager() instanceof Player attacker && event.getEntity() instanceof LivingEntity victim) {
            ItemStack weapon = attacker.getInventory().getItemInMainHand();
            if (!weapon.hasItemMeta() || !weapon.getItemMeta().hasLore()) return;
            
            List<Component> lore = weapon.getItemMeta().lore();
            if (lore == null) return;

            // Fairness
            if (hasLore(lore, "Fairness")) {
                if (victim instanceof Player victimPlayer) {
                    victimPlayer.getInventory().addItem(weapon.clone());
                    ItemStack[] armor = attacker.getInventory().getArmorContents();
                    victimPlayer.getInventory().addItem(armor); // Gives copy of armor
                    attacker.sendMessage(Component.text("Fair play!", NamedTextColor.GREEN));
                }
            }

            // Rocks
            if (hasLore(lore, "Rocks")) {
                attacker.getInventory().addItem(new ItemStack(Material.COBBLESTONE, random.nextInt(16) + 1));
            }

            // Knock-BAD
            if (hasLore(lore, "Knock-BAD")) {
                Vector direction = attacker.getLocation().toVector().subtract(victim.getLocation().toVector()).normalize();
                victim.setVelocity(direction.multiply(0.5));
            }
        }
    }

    @EventHandler
    public void onEntityDeath(EntityDeathEvent event) {
        LivingEntity entity = event.getEntity();
        Player killer = entity.getKiller();
        if (killer != null) {
            ItemStack weapon = killer.getInventory().getItemInMainHand();
            if (weapon.hasItemMeta() && weapon.getItemMeta().hasLore()) {
                List<Component> lore = weapon.getItemMeta().lore();
                if (lore != null && hasLore(lore, "Eco-Friendly")) {
                    Location loc = entity.getLocation();
                    entity.getWorld().generateTree(loc, TreeType.TREE);
                }
            }
        }
    }

    @EventHandler
    public void onProjectileHit(ProjectileHitEvent event) {
        if (event.getEntity() instanceof Trident trident && trident.getShooter() instanceof Player shooter) {
            ItemStack item = trident.getItem(); // Get the trident item stack
            if (item.hasItemMeta() && item.getItemMeta().hasLore()) {
                List<Component> lore = item.getItemMeta().lore();
                if (lore != null && hasLore(lore, "Disloyalty")) {
                    // Return to sender but hurt them
                    if (event.getHitEntity() != shooter) { // Don't trigger if it already hit the shooter
                        trident.remove();
                        shooter.damage(4.0);
                        shooter.getInventory().addItem(item);
                        shooter.sendMessage(Component.text("Ouch! Your trident returned aggressively.", NamedTextColor.RED));
                    }
                }
            }
        }
    }

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        if (random.nextDouble() < 0.05) { // 5% chance
            event.setCancelled(true);
            Player player = event.getPlayer();
            ItemStack item = event.getItemInHand();
            if (item.getType() != Material.AIR) {
                player.getWorld().dropItemNaturally(player.getLocation(), item.clone());
                item.setAmount(0); // Remove from hand
                player.sendMessage(Component.text("Oops, slippery hands!", NamedTextColor.YELLOW));
            }
        }

        // Sponge of Soaking
        ItemStack item = event.getItemInHand();
        if (item.hasItemMeta() && item.getItemMeta().displayName() != null && 
            item.getItemMeta().displayName().equals(Component.text("Sponge of Soaking", NamedTextColor.BLUE).decoration(TextDecoration.ITALIC, false))) {
            
            event.getBlock().setType(Material.WATER);
            event.getPlayer().sendMessage(Component.text("Sploosh!", NamedTextColor.BLUE));
        }
    }

    @EventHandler
    public void onProjectileLaunch(ProjectileLaunchEvent event) {
        if (event.getEntity() instanceof EnderPearl pearl && event.getEntity().getShooter() instanceof Player player) {
            ItemStack item = player.getInventory().getItemInMainHand();
            if (item.getType() == Material.ENDER_PEARL && item.hasItemMeta() && item.getItemMeta().displayName() != null &&
                item.getItemMeta().displayName().equals(Component.text("Ender Pearl of Confusion", NamedTextColor.LIGHT_PURPLE).decoration(TextDecoration.ITALIC, false))) {
                pearl.setMetadata("confusion", new FixedMetadataValue(plugin, true));
            }
        }
    }

    @EventHandler
    public void onPearlHit(ProjectileHitEvent event) {
        if (event.getEntity() instanceof EnderPearl pearl) {
            if (pearl.hasMetadata("confusion")) {
                if (pearl.getShooter() instanceof Player player) {
                    player.setMetadata("confused_teleport", new FixedMetadataValue(plugin, true));
                }
            }
        }
    }
    
    @EventHandler
    public void onTeleport(org.bukkit.event.player.PlayerTeleportEvent event) {
        if (event.getCause() == org.bukkit.event.player.PlayerTeleportEvent.TeleportCause.ENDER_PEARL) {
            Player player = event.getPlayer();
            if (player.hasMetadata("confused_teleport")) {
                event.setCancelled(true);
                player.removeMetadata("confused_teleport", plugin);
                
                Location hitLoc = event.getTo();
                double x = hitLoc.getX() + (random.nextDouble() * 100 - 50);
                double z = hitLoc.getZ() + (random.nextDouble() * 100 - 50);
                double y = hitLoc.getWorld().getHighestBlockYAt((int)x, (int)z) + 1;
                
                Location target = new Location(hitLoc.getWorld(), x, y, z);
                player.teleport(target);
                player.sendMessage(Component.text("Confused?", NamedTextColor.LIGHT_PURPLE));
            }
        }
    }

    @EventHandler
    public void onEntitySpawn(EntitySpawnEvent event) {
        if (event.getEntity() instanceof Chicken chicken) {
            if (random.nextDouble() < 0.05) { // 5% chance for Diamond Chicken
                chicken.customName(Component.text("Diamond Chicken", NamedTextColor.AQUA));
                chicken.setCustomNameVisible(true);
                // Drop logic handled in a task or ItemSpawnEvent (egg lay)
            }
        }
        
        if (event.getEntity() instanceof Cow cow) {
            if (random.nextDouble() < 0.1) { // 10% chance for Ghost Cow
                cow.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, Integer.MAX_VALUE, 0, false, false));
                cow.setGlowing(true);
                cow.customName(Component.text("Ghost Cow"));
            }
        }

        if (event.getEntity() instanceof Zombie zombie) {
             // Long Mobs (Stacking)
             if (random.nextDouble() < 0.1) {
                 Zombie z2 = (Zombie) zombie.getWorld().spawnEntity(zombie.getLocation(), EntityType.ZOMBIE);
                 Zombie z3 = (Zombie) zombie.getWorld().spawnEntity(zombie.getLocation(), EntityType.ZOMBIE);
                 zombie.addPassenger(z2);
                 z2.addPassenger(z3);
             }
        }

        if (event.getEntity() instanceof Turtle turtle) {
            if (random.nextDouble() < 0.2) { // 20% chance
                turtle.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 4, false, false)); // Speed 5
                turtle.customName(Component.text("Speedy Turtle", NamedTextColor.GREEN));
                turtle.setCustomNameVisible(true);
            }
        }
    }

    @EventHandler
    public void onPickup(EntityPickupItemEvent event) {
        if (oneBlockMode && event.getEntity() instanceof Player player) {
            ItemStack mainHand = player.getInventory().getItemInMainHand();
            if (mainHand.getType() != Material.AIR) {
                // Drop current item
                player.getWorld().dropItemNaturally(player.getLocation(), mainHand);
                player.getInventory().setItemInMainHand(null);
            }
        }
    }

    @EventHandler
    public void onBlockBreak(org.bukkit.event.block.BlockBreakEvent event) {
        Material type = event.getBlock().getType();
        if ((type == Material.STONE || type == Material.DIRT || type == Material.COBBLESTONE) && random.nextDouble() < 0.01) {
            Location loc = event.getBlock().getLocation();
            loc.getWorld().playSound(loc, org.bukkit.Sound.ENTITY_TNT_PRIMED, 1f, 1f);
            loc.getWorld().spawnParticle(org.bukkit.Particle.EXPLOSION_EMITTER, loc.add(0.5, 0.5, 0.5), 1);
            event.getPlayer().sendMessage(Component.text("BOOM!", NamedTextColor.RED));
        }
    }

    private boolean hasLore(List<Component> lore, String keyword) {
        for (Component line : lore) {
            String text = net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer.plainText().serialize(line);
            if (text.contains(keyword)) return true;
        }
        return false;
    }
}
