package com.github.javanti.psychologicalGroups.handler.impl;

import com.github.javanti.psychologicalGroups.handler.PlayerRoleEventHandler;
import com.github.javanti.psychologicalGroups.role.PlayerRole;
import lombok.NonNull;
import org.bukkit.event.player.PlayerBedEnterEvent;

public class PlayerCantSleepingHandler<R extends PlayerRole> implements PlayerRoleEventHandler<PlayerBedEnterEvent, R> {
    @Override
    public void handle(@NonNull PlayerBedEnterEvent event, @NonNull R role) {
        event.setCancelled(true);
    }

}
