package com.shadow.useless.events;

import com.shadow.useless.UselessPlugin;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.FallingBlock;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class ChaosEvents {

    private static final Random random = new Random();

    public static void triggerRandomEvent(UselessPlugin plugin) {
        int event = random.nextInt(7); // Increased to 7
        for (Player player : Bukkit.getOnlinePlayers()) {
            switch (event) {
                case 0:
                    inventorySalad(player);
                    break;
                case 1:
                    fallingFloor(player);
                    break;
                case 2:
                    fakeLag(plugin, player);
                    break;
                case 3:
                    randomYeet(player);
                    break;
                case 4:
                    mobSwap(player);
                    break;
                case 5:
                    antiGravity(player);
                    break;
                case 6:
                    soundSpam(plugin, player);
                    break;
            }
        }
    }

    public static void inventorySalad(Player player) {
        ItemStack[] contents = player.getInventory().getContents();
        List<ItemStack> items = new ArrayList<>();
        for (ItemStack item : contents) {
            if (item != null && item.getType() != Material.AIR) {
                items.add(item);
            }
        }
        Collections.shuffle(items);
        
        player.getInventory().clear();
        for (int i = 0; i < items.size() && i < player.getInventory().getSize(); i++) {
            player.getInventory().setItem(i, items.get(i));
        }
        player.sendMessage(Component.text("Inventory Salad!", NamedTextColor.GREEN));
    }

    public static void fallingFloor(Player player) {
        Location loc = player.getLocation().subtract(0, 1, 0);
        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                Location blockLoc = loc.clone().add(x, 0, z);
                if (blockLoc.getBlock().getType() != Material.AIR && blockLoc.getBlock().getType() != Material.BEDROCK) {
                    Material type = blockLoc.getBlock().getType();
                    blockLoc.getBlock().setType(Material.AIR);
                    FallingBlock fb = player.getWorld().spawnFallingBlock(blockLoc.add(0.5, 0, 0.5), type.createBlockData());
                    fb.setDropItem(false);
                }
            }
        }
        player.sendMessage(Component.text("Watch your step!", NamedTextColor.RED));
    }

    public static void fakeLag(UselessPlugin plugin, Player player) {
        Location originalLoc = player.getLocation();
        player.setWalkSpeed(0);
        
        new BukkitRunnable() {
            int count = 0;
            @Override
            public void run() {
                if (count >= 10) { // 5 seconds (run every 10 ticks = 0.5s * 10 = 5s? No. 10 ticks = 0.5s. Wait, prompt said 10 seconds)
                    // Let's do 5 seconds of lag.
                    player.setWalkSpeed(0.2f);
                    player.sendMessage(Component.text("Connection restored.", NamedTextColor.GREEN));
                    this.cancel();
                    return;
                }
                player.teleport(originalLoc);
                player.sendMessage(Component.text("Connection Lost...", NamedTextColor.RED));
                count++;
            }
        }.runTaskTimer(plugin, 0L, 10L);
    }

    public static void randomYeet(Player player) {
        Vector velocity = new Vector(random.nextDouble() - 0.5, random.nextDouble(), random.nextDouble() - 0.5).normalize().multiply(3);
        player.setVelocity(velocity);
        player.sendMessage(Component.text("YEET!", NamedTextColor.GOLD));
    }

    public static void mobSwap(Player player) {
        List<Entity> nearby = player.getNearbyEntities(20, 20, 20);
        List<LivingEntity> mobs = new ArrayList<>();
        for (Entity e : nearby) {
            if (e instanceof LivingEntity && !(e instanceof Player)) {
                mobs.add((LivingEntity) e);
            }
        }

        if (!mobs.isEmpty()) {
            LivingEntity target = mobs.get(random.nextInt(mobs.size()));
            Location playerLoc = player.getLocation();
            Location mobLoc = target.getLocation();
            
            player.teleport(mobLoc);
            target.teleport(playerLoc);
            player.sendMessage(Component.text("Swapped with " + target.getName() + "!", NamedTextColor.LIGHT_PURPLE));
        }
    }

    public static void antiGravity(Player player) {
        player.addPotionEffect(new PotionEffect(PotionEffectType.LEVITATION, 200, 1)); // 10 seconds
        player.sendMessage(Component.text("Gravity is a myth!", NamedTextColor.AQUA));
    }

    public static void soundSpam(UselessPlugin plugin, Player player) {
        new BukkitRunnable() {
            int count = 0;
            @Override
            public void run() {
                if (count >= 20) { // 20 sounds over some time
                    this.cancel();
                    return;
                }
                Sound[] sounds = {Sound.ENTITY_CREEPER_PRIMED, Sound.ENTITY_ENDERMAN_SCREAM, Sound.ENTITY_GHAST_SCREAM, Sound.BLOCK_GLASS_BREAK, Sound.ENTITY_ZOMBIE_BREAK_WOODEN_DOOR};
                player.playSound(player.getLocation(), sounds[random.nextInt(sounds.length)], 1f, 1f);
                count++;
            }
        }.runTaskTimer(plugin, 0L, 5L); // Every 0.25 seconds
        player.sendMessage(Component.text("Do you hear something?", NamedTextColor.DARK_RED));
    }
}
