package com.shadow.useless.commands;

import com.shadow.useless.UselessPlugin;
import com.shadow.useless.events.UselessListener;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.entity.Villager;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.scheduler.BukkitRunnable;
import org.jetbrains.annotations.NotNull;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.*;

public class ChaoticCommands implements CommandExecutor {

    private final UselessPlugin plugin;
    private final Random random = new Random();
    public static final Set<UUID> fakeOpPlayers = new HashSet<>();
    public static boolean moonPhysics = false;

    public ChaoticCommands(UselessPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can use this command.");
            return true;
        }

        switch (label.toLowerCase()) {
            case "clutch":
                handleClutch(player);
                break;
            case "pain":
                handlePain(player);
                break;
            case "straightdown":
                handleStraightDown(player);
                break;
            case "fakeop":
                handleFakeOp(sender, args);
                break;
            case "baby":
                handleScale(player, 0.2);
                break;
            case "giant":
                handleScale(player, 3.0);
                break;
            case "beans":
                handleBeans(player);
                break;
            case "mobshaming":
                handleMobShaming(sender, args);
                break;
            case "uselessitems":
                handleUselessItems(player);
                break;
            case "toggleoneblock":
                UselessListener.oneBlockMode = !UselessListener.oneBlockMode;
                player.sendMessage(Component.text("One Block Mode: " + UselessListener.oneBlockMode, NamedTextColor.YELLOW));
                break;
            case "togglemoon":
                moonPhysics = !moonPhysics;
                player.sendMessage(Component.text("Moon Physics: " + moonPhysics, NamedTextColor.YELLOW));
                if (!moonPhysics) {
                    for (Player p : Bukkit.getOnlinePlayers()) {
                        p.removePotionEffect(PotionEffectType.JUMP_BOOST);
                        p.removePotionEffect(PotionEffectType.SLOW_FALLING);
                    }
                }
                break;
            case "chaos":
                com.shadow.useless.events.ChaosEvents.triggerRandomEvent(plugin);
                sender.sendMessage(Component.text("Chaos has been triggered!", NamedTextColor.DARK_PURPLE));
                break;
            case "fakeban":
                handleFakeBan(sender, args);
                break;
        }
        return true;
    }

    private void handleClutch(Player player) {
        Location loc = player.getLocation();
        loc.setY(320);
        player.teleport(loc);

        Material[] clutchItems = {
                Material.WATER_BUCKET, Material.SLIME_BLOCK, Material.OAK_BOAT,
                Material.HAY_BLOCK, Material.COBWEB, Material.SWEET_BERRIES,
                Material.TWISTING_VINES, Material.LADDER, Material.SCAFFOLDING,
                Material.HONEY_BLOCK, Material.WHITE_BED, Material.DEAD_BUSH
        };

        Material item = clutchItems[random.nextInt(clutchItems.length)];
        player.getInventory().setItemInMainHand(new ItemStack(item));
        player.sendMessage(Component.text("Good luck!", NamedTextColor.RED));
    }

    private void handlePain(Player player) {
        Objects.requireNonNull(player.getAttribute(Attribute.GENERIC_MAX_HEALTH)).setBaseValue(1.0);
        player.setHealth(1.0);
        player.sendMessage(Component.text("You are now extremely fragile.", NamedTextColor.RED));
    }

    private void handleStraightDown(Player player) {
        Location loc = player.getLocation().clone();
        int y = loc.getBlockY() - 1;
        World world = player.getWorld();

        for (int i = y; i > world.getMinHeight(); i--) {
            loc.setY(i);
            world.getBlockAt(loc).setType(Material.AIR);
        }
        player.sendMessage(Component.text("Don't dig straight down... oh wait.", NamedTextColor.YELLOW));
    }

    private void handleFakeOp(CommandSender sender, String[] args) {
        if (args.length < 1) {
            sender.sendMessage(Component.text("Usage: /fakeop <player>", NamedTextColor.RED));
            return;
        }
        Player target = Bukkit.getPlayer(args[0]);
        if (target == null) {
            sender.sendMessage(Component.text("Player not found.", NamedTextColor.RED));
            return;
        }

        fakeOpPlayers.add(target.getUniqueId());
        target.sendMessage(Component.text("You are now op!", NamedTextColor.GRAY).append(Component.text(" (It might take a few seconds to update permissions)", NamedTextColor.ITALIC)));
        sender.sendMessage(Component.text("Trolled " + target.getName(), NamedTextColor.GREEN));
    }

    private void handleScale(Player player, double scale) {
        Objects.requireNonNull(player.getAttribute(Attribute.GENERIC_SCALE)).setBaseValue(scale);
        player.sendMessage(Component.text("Size changed!", NamedTextColor.GREEN));
    }

    private void handleBeans(Player player) {
        ItemStack bean = new ItemStack(Material.COCOA_BEANS);
        ItemMeta meta = bean.getItemMeta();
        meta.displayName(Component.text("Bean", NamedTextColor.GOLD));
        bean.setItemMeta(meta);

        for (int i = 0; i < player.getInventory().getSize(); i++) {
            if (player.getInventory().getItem(i) == null) {
                player.getInventory().setItem(i, bean);
            }
        }
        player.sendMessage(Component.text("BEANS!", NamedTextColor.GOLD));
    }

    private void handleMobShaming(CommandSender sender, String[] args) {
        if (args.length < 1) {
            sender.sendMessage(Component.text("Usage: /mobshaming <player>", NamedTextColor.RED));
            return;
        }
        Player target = Bukkit.getPlayer(args[0]);
        if (target == null) {
            sender.sendMessage(Component.text("Player not found.", NamedTextColor.RED));
            return;
        }

        Villager villager = (Villager) target.getWorld().spawnEntity(target.getLocation(), EntityType.VILLAGER);
        villager.setCustomName("Judge");
        villager.setCustomNameVisible(true);
        villager.setAI(true); // Needs AI to look at player, but we might want to restrict movement

        // Simple task to make villager follow/teleport to player
        new BukkitRunnable() {
            @Override
            public void run() {
                if (!villager.isValid() || !target.isOnline()) {
                    this.cancel();
                    return;
                }

                if (villager.getLocation().distance(target.getLocation()) > 5) {
                    villager.teleport(target.getLocation());
                }
                villager.lookAt(target);
                // Make judging noise
                if (random.nextDouble() < 0.05) {
                    target.playSound(target.getLocation(), org.bukkit.Sound.ENTITY_VILLAGER_NO, 1f, 1f);
                }
            }
        }.runTaskTimer(plugin, 0L, 20L);

        sender.sendMessage(Component.text("The judge has arrived.", NamedTextColor.GREEN));
    }

    private void handleUselessItems(Player player) {
        player.getInventory().addItem(
            com.shadow.useless.items.UselessItems.getYeetStick(),
            com.shadow.useless.items.UselessItems.getObsidianBoat(),
            com.shadow.useless.items.UselessItems.getCorruptionPotion(),
            com.shadow.useless.items.UselessItems.getDespawnPotion(),
            com.shadow.useless.items.UselessItems.getLashingPotato(),
            com.shadow.useless.items.UselessItems.getInvisibilityCloak(),
            com.shadow.useless.items.UselessItems.getLeadBoots(),
            com.shadow.useless.items.UselessItems.getHotPotato(),
            com.shadow.useless.items.UselessItems.getSpongeOfSoaking(),
            com.shadow.useless.items.UselessItems.getConfusionPearl(),
            com.shadow.useless.items.EnchantedWeapons.getFairnessAxe(),
            com.shadow.useless.items.EnchantedWeapons.getRockySword(),
            com.shadow.useless.items.EnchantedWeapons.getEcoSword(),
            com.shadow.useless.items.EnchantedWeapons.getDisloyalTrident(),
            com.shadow.useless.items.EnchantedWeapons.getKnockBadSword()
        );
        player.sendMessage(Component.text("Here are your useless items.", NamedTextColor.GREEN));
    }

    private void handleFakeBan(CommandSender sender, String[] args) {
        if (args.length < 1) {
            sender.sendMessage(Component.text("Usage: /fakeban <player>", NamedTextColor.RED));
            return;
        }
        Player target = Bukkit.getPlayer(args[0]);
        if (target == null) {
            sender.sendMessage(Component.text("Player not found.", NamedTextColor.RED));
            return;
        }

        target.kick(Component.text("You have been banned from this server.\nReason: Being too awesome (JK, it's a prank).", NamedTextColor.RED));
        sender.sendMessage(Component.text("Fake banned " + target.getName(), NamedTextColor.GREEN));
    }
}
