package com.github.javanti.psychologicalGroups.task;

import com.github.javanti.psychologicalGroups.registry.PlayerRoleRegistry;
import com.github.javanti.psychologicalGroups.role.impl.IrradiatedRole;
import lombok.NonNull;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;

public class BoostEffectsTask implements Runnable {
    private final PlayerRoleRegistry registry;

    public BoostEffectsTask(@NonNull PlayerRoleRegistry registry) {
        this.registry = registry;
    }

    public void run() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            IrradiatedRole playerRole = this.registry.getRole(player.getUniqueId(),IrradiatedRole.class);
            if (playerRole != null && playerRole.getRoleName().equalsIgnoreCase("зараженный"))
                for (PotionEffect effect : playerRole.getBoostEffects())
                    player.addPotionEffect(effect);
        }
    }
}
