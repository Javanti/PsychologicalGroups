package com.github.javanti.psychologicalGroups.handler.impl.vampire;

import com.github.javanti.psychologicalGroups.handler.PlayerRoleEventHandler;
import com.github.javanti.psychologicalGroups.role.impl.VampireRole;
import lombok.NonNull;
import org.bukkit.event.entity.EntityPotionEffectEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class VampirePotionResistanceEffectImmunityHandler implements PlayerRoleEventHandler<EntityPotionEffectEvent, VampireRole> {
    @Override
    public void handle(@NonNull EntityPotionEffectEvent event, @NonNull VampireRole role) {
        PotionEffect effect = event.getNewEffect();
        if (effect == null) return;
        if (effect.getType() == PotionEffectType.HUNGER || effect.getType() == PotionEffectType.POISON) event.setCancelled(true);
    }
}
