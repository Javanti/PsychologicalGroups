package com.github.javanti.psychologicalGroups.handler.impl;

import com.github.javanti.psychologicalGroups.handler.PlayerRoleEventHandler;
import com.github.javanti.psychologicalGroups.role.ConfigurablePlayerRole;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.bukkit.event.player.PlayerRespawnEvent;


@RequiredArgsConstructor
public class ForeverRoleEffectsAfterRespawnHandler<R extends ConfigurablePlayerRole> implements PlayerRoleEventHandler<PlayerRespawnEvent, R> {
    @Override
    public void handle(@NonNull PlayerRespawnEvent event, @NonNull R role) {
        event.getPlayer().addPotionEffects(role.getForeverEffects());
        System.out.println(role.getForeverEffects());
    }
}
