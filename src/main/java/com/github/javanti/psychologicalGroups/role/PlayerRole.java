package com.github.javanti.psychologicalGroups.role;

import org.bukkit.entity.Player;


public interface PlayerRole {
    String getRoleName();
    void give(Player player);
    void remove(Player player);
}

