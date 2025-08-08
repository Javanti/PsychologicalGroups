package com.github.javanti.psychologicalGroups.handler.impl;

import com.github.javanti.psychologicalGroups.handler.PlayerRoleEventHandler;
import com.github.javanti.psychologicalGroups.role.PlayerRole;
import lombok.NonNull;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerLeaveGameHandler<R extends PlayerRole> implements PlayerRoleEventHandler<PlayerQuitEvent,R> {
    @Override
    public void handle(@NonNull PlayerQuitEvent event, @NonNull R role) {
        role.remove(event.getPlayer());
    }
}
