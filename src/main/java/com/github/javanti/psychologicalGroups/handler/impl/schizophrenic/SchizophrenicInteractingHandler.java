package com.github.javanti.psychologicalGroups.handler.impl.schizophrenic;

import com.github.javanti.psychologicalGroups.handler.PlayerRoleEventHandler;
import com.github.javanti.psychologicalGroups.role.impl.SchizophrenicRole;
import lombok.NonNull;
import org.bukkit.Material;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class SchizophrenicInteractingHandler implements PlayerRoleEventHandler<PlayerInteractEvent, SchizophrenicRole> {
    @Override
    public void handle(@NonNull PlayerInteractEvent event, @NonNull SchizophrenicRole role) {
        ItemStack itemStack = event.getItem();
        if (itemStack == null || itemStack.getType().isAir())
            return;
        for (Material material : role.getCantInteractingMaterials()) {
            if (material == itemStack.getType() && (event.getAction() == Action.RIGHT_CLICK_BLOCK || event.getAction() == Action.RIGHT_CLICK_AIR))
                event.setCancelled(true);
        }
    }
}
