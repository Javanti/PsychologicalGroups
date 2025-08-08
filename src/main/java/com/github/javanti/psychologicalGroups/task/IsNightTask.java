package com.github.javanti.psychologicalGroups.task;

import com.github.javanti.psychologicalGroups.registry.PlayerRoleRegistry;
import com.github.javanti.psychologicalGroups.role.PlayerRole;
import com.github.javanti.psychologicalGroups.role.impl.WerwolfRole;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;

public class IsNightTask implements Runnable {
    private final PlayerRoleRegistry registry;

    public IsNightTask(PlayerRoleRegistry registry) {
        this.registry = registry;
    }

    public void run() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            if(player.getGameMode() != GameMode.SURVIVAL) continue;
            PlayerRole playerRole = this.registry.getRole(player.getUniqueId());
            if (playerRole != null && playerRole.getRoleName().equalsIgnoreCase("вампир")) {
                boolean shouldAllowFlight = isNight(player);
                if (player.getAllowFlight() != shouldAllowFlight){
                    player.setAllowFlight(shouldAllowFlight);
                }
                continue;
            }
            if(playerRole != null && playerRole.getRoleName().equalsIgnoreCase("оборотень")){
                WerwolfRole werwolfRole = (WerwolfRole) playerRole;
                if(isNight(player)) player.addPotionEffects(werwolfRole.getSunEffects());
                else player.addPotionEffects(werwolfRole.getNightEffects());
            }
        }
    }

    private boolean isNight(Player player){
        long time = player.getWorld().getTime();
        return (time >= 12541L && time <= 23458L);
    }
}