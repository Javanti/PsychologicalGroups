package com.github.javanti.psychologicalGroups.util;

import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;

import java.util.Collections;
import java.util.List;

public final class PluginUtils {
    public static boolean playerNerdy(Player player, double radius) {
        if (player == null) return false;
        if (radius < 0.0) radius = 5.0;
        return player.getNearbyEntities(radius, radius, radius).stream()
                .anyMatch(entity -> entity instanceof Player);
    }

    public static List<Monster> getMonstersInNerdy(Player player, double radius) {
        if (player == null) return Collections.emptyList();
        return player.getNearbyEntities(radius, radius, radius).stream()
                .filter(entity -> entity instanceof Monster).map(entity -> (Monster)entity).toList();
    }
}

