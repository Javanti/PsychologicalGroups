package com.github.javanti.psychologicalGroups.handler.impl;

import com.github.javanti.psychologicalGroups.handler.PlayerRoleEventHandler;
import com.github.javanti.psychologicalGroups.role.PlayerRole;
import lombok.NonNull;
import org.bukkit.event.player.PlayerJoinEvent;

public class PlayerJoinGameHandler<R extends PlayerRole> implements PlayerRoleEventHandler<PlayerJoinEvent, R> {
    @Override
    public void handle(@NonNull PlayerJoinEvent event, @NonNull R role) {
        role.give(event.getPlayer());
    }
}
