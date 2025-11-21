package com.shadow.useless.tasks;

import com.shadow.useless.UselessPlugin;
import com.shadow.useless.commands.ChaoticCommands;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Boat;
import org.bukkit.entity.Chicken;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

import java.util.Random;

public class UselessTask extends BukkitRunnable {

    private final UselessPlugin plugin;
    private final Random random = new Random();

    public UselessTask(UselessPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        try {
            for (Player player : Bukkit.getOnlinePlayers()) {
                try {
                    handleArmor(player);
                    handleHotPotato(player);
                    
                    if (ChaoticCommands.moonPhysics) {
                        player.addPotionEffect(new PotionEffect(PotionEffectType.JUMP_BOOST, 40, 4, false, false));
                        player.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_FALLING, 40, 0, false, false));
                    }
                } catch (Exception e) {
                    // Silent fail for individual players
                }
            }
            
            handleSinkingBoats();
            handleDiamondChickens();
        } catch (Exception e) {
            plugin.getLogger().warning("Error in UselessTask: " + e.getMessage());
        }
    }

    private void handleArmor(Player player) {
        ItemStack chestplate = player.getInventory().getChestplate();
        if (chestplate != null && chestplate.hasItemMeta()) {
            Component name = chestplate.getItemMeta().displayName();
            if (name != null && name.equals(Component.text("Invisibility Cloak", NamedTextColor.WHITE).decoration(TextDecoration.ITALIC, false))) {
                player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 40, 0, false, false));
            }
        }

        ItemStack boots = player.getInventory().getBoots();
        if (boots != null && boots.hasItemMeta()) {
            Component name = boots.getItemMeta().displayName();
            if (name != null && name.equals(Component.text("Lead Boots", NamedTextColor.DARK_GRAY).decoration(TextDecoration.ITALIC, false))) {
                player.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 40, 3, false, false));
                player.addPotionEffect(new PotionEffect(PotionEffectType.JUMP_BOOST, 40, 250, false, false)); // Negative jump boost prevents jumping
            }
        }
    }

    private void handleHotPotato(Player player) {
        ItemStack mainHand = player.getInventory().getItemInMainHand();
        if (mainHand.getType() == Material.BAKED_POTATO && mainHand.hasItemMeta()) {
            Component name = mainHand.getItemMeta().displayName();
            if (name != null && name.equals(Component.text("Hot Potato", NamedTextColor.RED).decoration(TextDecoration.ITALIC, false))) {
                // Now runs every second (20 ticks), so 5% chance per second is reasonable
                if (random.nextDouble() < 0.05) {
                    player.setFireTicks(20);
                    player.playSound(player.getLocation(), org.bukkit.Sound.ENTITY_GENERIC_BURN, 1f, 1f);
                }
            }
        }
    }

    private void handleSinkingBoats() {
        for (org.bukkit.World world : Bukkit.getWorlds()) {
            for (Entity entity : world.getEntities()) {
                if (entity instanceof Boat boat) {
                    Component name = boat.customName();
                    if (name != null && name.equals(Component.text("Obsidian Boat"))) {
                        if (boat.isInWater()) {
                            Vector velocity = boat.getVelocity();
                            velocity.setY(-0.1);
                            boat.setVelocity(velocity);
                        }
                    }
                }
            }
        }
    }

    private void handleDiamondChickens() {
        for (org.bukkit.World world : Bukkit.getWorlds()) {
            for (Entity entity : world.getEntities()) {
                if (entity instanceof Chicken chicken) {
                    Component name = chicken.customName();
                    if (name != null && name.equals(Component.text("Diamond Chicken", NamedTextColor.AQUA))) {
                        if (random.nextDouble() < 0.001) { // Rare drop
                            world.dropItem(chicken.getLocation(), new ItemStack(Material.DIAMOND));
                            chicken.getWorld().playSound(chicken.getLocation(), org.bukkit.Sound.ENTITY_CHICKEN_EGG, 1f, 1f);
                        }
                    }
                }
            }
        }
    }
}
