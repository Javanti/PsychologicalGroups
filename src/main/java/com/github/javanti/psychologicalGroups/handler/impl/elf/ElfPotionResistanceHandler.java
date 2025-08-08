package com.github.javanti.psychologicalGroups.handler.impl.elf;

import com.github.javanti.psychologicalGroups.handler.PlayerRoleEventHandler;
import com.github.javanti.psychologicalGroups.role.impl.ElfRole;
import lombok.NonNull;
import org.bukkit.event.entity.EntityPotionEffectEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class ElfPotionResistanceHandler implements PlayerRoleEventHandler<EntityPotionEffectEvent, ElfRole> {
    @Override
    public void handle(@NonNull EntityPotionEffectEvent event, @NonNull ElfRole role) {
        PotionEffect potionEffect = event.getNewEffect();
        if(potionEffect == null) return;
        if(potionEffect.getType() != PotionEffectType.WEAKNESS){
            event.setCancelled(true);
        }
    }
}
