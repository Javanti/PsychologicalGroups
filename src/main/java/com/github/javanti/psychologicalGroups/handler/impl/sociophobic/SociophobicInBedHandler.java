package com.github.javanti.psychologicalGroups.handler.impl.sociophobic;

import com.github.javanti.psychologicalGroups.config.DefaultConfig;
import com.github.javanti.psychologicalGroups.handler.PlayerRoleEventHandler;
import com.github.javanti.psychologicalGroups.role.impl.SociophobicRole;
import com.github.javanti.psychologicalGroups.util.PluginUtils;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.bukkit.event.player.PlayerBedEnterEvent;

@RequiredArgsConstructor
public class SociophobicInBedHandler implements PlayerRoleEventHandler<PlayerBedEnterEvent, SociophobicRole> {
    private final DefaultConfig config;

    @Override
    public void handle(@NonNull PlayerBedEnterEvent event, @NonNull SociophobicRole role) {
        if (PluginUtils.playerNerdy(event.getPlayer(), this.config.getPlayerRadius())){
            event.setCancelled(true);
        }
    }
}
