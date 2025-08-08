package com.github.javanti.psychologicalGroups.handler.impl.sociophobic;

import com.github.javanti.psychologicalGroups.handler.PlayerRoleEventHandler;
import com.github.javanti.psychologicalGroups.role.impl.SociophobicRole;
import lombok.NonNull;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class SociohobicAttackingHandler implements PlayerRoleEventHandler<EntityDamageByEntityEvent, SociophobicRole> {
    @Override
    public void handle(@NonNull EntityDamageByEntityEvent event, @NonNull SociophobicRole role) {
        Entity damager = event.getDamager();
        Entity target = event.getEntity();

        // Социофоб не может атаковать и не может быть атакован игроками или монстрами
        if (damager instanceof Player || damager instanceof org.bukkit.entity.Monster ||
                target instanceof Player || target instanceof org.bukkit.entity.Monster) {
            event.setCancelled(true);
        }
    }
}
