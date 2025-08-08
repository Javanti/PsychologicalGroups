package com.github.javanti.psychologicalGroups.handler.impl;

import com.github.javanti.psychologicalGroups.handler.PlayerRoleEventHandler;
import com.github.javanti.psychologicalGroups.role.ConfigurablePlayerRole;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class ForeverRoleEffectsAfterMilkHandler<R extends ConfigurablePlayerRole> implements PlayerRoleEventHandler<PlayerItemConsumeEvent, R> {


    @Override
    public void handle(@NonNull PlayerItemConsumeEvent event, @NonNull R role) {
        ItemStack itemStack = event.getItem();
        Player player = event.getPlayer();

        if (itemStack.getType() == Material.MILK_BUCKET) {
            event.setCancelled(true);

            // Получаем типы "вечных" эффектов для исключения
            Set<PotionEffectType> foreverEffectTypes = role.getForeverEffects().stream()
                    .map(PotionEffect::getType)
                    .collect(Collectors.toSet());

            // Удаляем все эффекты, кроме тех, которые должны быть постоянными
            for (PotionEffect activeEffect : new HashSet<>(player.getActivePotionEffects())) {
                if (!foreverEffectTypes.contains(activeEffect.getType())) {
                    player.removePotionEffect(activeEffect.getType());
                }
            }
        }
    }

}
