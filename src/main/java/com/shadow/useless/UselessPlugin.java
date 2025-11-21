package com.shadow.useless;

import org.bukkit.plugin.java.JavaPlugin;

public class UselessPlugin extends JavaPlugin {

    private static UselessPlugin instance;

    @Override
    public void onEnable() {
        instance = this;
        
        try {
            saveDefaultConfig();
            getLogger().info("UselessPlugin has been enabled! Prepare for chaos.");
            
            // Register Commands
            com.shadow.useless.commands.ChaoticCommands cmdExecutor = new com.shadow.useless.commands.ChaoticCommands(this);
            String[] commands = {"clutch", "pain", "straightdown", "fakeop", "baby", "giant", "beans", 
                                "mobshaming", "uselessitems", "toggleoneblock", "togglemoon", "chaos", "fakeban"};
            for (String cmd : commands) {
                if (getCommand(cmd) != null) {
                    getCommand(cmd).setExecutor(cmdExecutor);
                } else {
                    getLogger().warning("Command '" + cmd + "' not found in plugin.yml!");
                }
            }

            
            // Register Listeners
            getServer().getPluginManager().registerEvents(new com.shadow.useless.events.UselessListener(this), this);

            // Start Tasks
            new com.shadow.useless.tasks.UselessTask(this).runTaskTimer(this, 0L, 20L); // Changed to every second instead of every tick
            
            long chaosInterval = getConfig().getLong("chaos-interval", 300) * 20L;
            if (chaosInterval > 0) {
                new org.bukkit.scheduler.BukkitRunnable() {
                    @Override
                    public void run() {
                        try {
                            com.shadow.useless.events.ChaosEvents.triggerRandomEvent(UselessPlugin.this);
                        } catch (Exception e) {
                            getLogger().warning("Error during chaos event: " + e.getMessage());
                        }
                    }
                }.runTaskTimer(this, chaosInterval, chaosInterval);
                getLogger().info("Chaos events scheduled every " + (chaosInterval / 20) + " seconds.");
            }
            
            getLogger().info("All features loaded successfully!");
        } catch (Exception e) {
            getLogger().severe("Failed to enable plugin: " + e.getMessage());
            e.printStackTrace();
            getServer().getPluginManager().disablePlugin(this);
        }
    }

    @Override
    public void onDisable() {
        try {
            // Clear fake OP players
            com.shadow.useless.commands.ChaoticCommands.fakeOpPlayers.clear();
            getLogger().info("UselessPlugin has been disabled. Peace restored.");
        } catch (Exception e) {
            getLogger().warning("Error during plugin disable: " + e.getMessage());
        }
    }

    public static UselessPlugin getInstance() {
        return instance;
    }
}
