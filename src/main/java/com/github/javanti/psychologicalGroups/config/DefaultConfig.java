package com.github.javanti.psychologicalGroups.config;

import lombok.Getter;
import lombok.NonNull;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
@Getter
public class DefaultConfig extends PluginConfig {
    private static final String CONFIG_PATH = "config.yml";
    private long boostEffectsTicks;
    private int burnInSunTicks;
    private int flyingTicks;
    private long playersNerdyTicks;
    private long randomNegativeEffectsTicks;
    private double playerRadius;
    private double monstersRadius;

    public DefaultConfig(@NonNull JavaPlugin plugin) {
        super(plugin, CONFIG_PATH);
    }

    public void loadConfig() {
        FileConfiguration fileConfiguration = this.configFile.getConfig();
        this.boostEffectsTicks = fileConfiguration.getLong("ticks.boost-effects-interval", 36000L);
        this.burnInSunTicks = fileConfiguration.getInt("ticks.burn-in-sun-interval", 20);
        this.flyingTicks = fileConfiguration.getInt("ticks.check-is-night-interval", 20);
        this.playersNerdyTicks = fileConfiguration.getLong("ticks.players-nerdy-interval", 20L);
        this.randomNegativeEffectsTicks = fileConfiguration.getLong("ticks.random-negative-effects-interval", 18000L);
        this.playerRadius = fileConfiguration.getDouble("players-nerdy-radius", 5);
        monstersRadius = fileConfiguration.getDouble("monsters-nerdy-radius",5);
    }
}

