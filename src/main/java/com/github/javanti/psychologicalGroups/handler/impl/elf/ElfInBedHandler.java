package com.github.javanti.psychologicalGroups.handler.impl.elf;

import com.github.javanti.psychologicalGroups.handler.PlayerRoleEventHandler;
import com.github.javanti.psychologicalGroups.role.impl.ElfRole;
import lombok.NonNull;
import org.bukkit.event.player.PlayerBedEnterEvent;

public class ElfInBedHandler implements PlayerRoleEventHandler<PlayerBedEnterEvent, ElfRole> {
    @Override
    public void handle(@NonNull PlayerBedEnterEvent event, @NonNull ElfRole role) {
        if(!role.canSleep(event.getPlayer().getUniqueId())){
            event.setCancelled(true);
            return;
        }
        role.updateSleeping(event.getPlayer().getUniqueId());
    }
}
