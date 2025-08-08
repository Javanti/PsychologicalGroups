package com.github.javanti.psychologicalGroups.handler.impl;

import com.github.javanti.psychologicalGroups.handler.PlayerRoleEventHandler;
import com.github.javanti.psychologicalGroups.role.ConfigurablePlayerRole;
import lombok.NonNull;
import org.bukkit.Material;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Set;

public class FoodFilterHandler<R extends ConfigurablePlayerRole> implements PlayerRoleEventHandler<PlayerItemConsumeEvent, R> {

    @Override
    public void handle(@NonNull PlayerItemConsumeEvent event, @NonNull R role) {
        ItemStack itemStack = event.getItem();
        Material itemType = itemStack.getType();

        // Если тип предмета — воздух, выходим
        if (itemType.isAir()) return;

        Set<Material> allowedMaterials = role.getAllowedFoods();
        Set<Material> notAllowedMaterials = role.getNotAllowedFoods();

        // Приоритет белого списка
        if (!allowedMaterials.isEmpty()) {
            event.setCancelled(!allowedMaterials.contains(itemType));
            return;
        }

        // Если белый список пуст, проверяем чёрный список
        if (!notAllowedMaterials.isEmpty()) {
            event.setCancelled(notAllowedMaterials.contains(itemType));
        }
    }
}
