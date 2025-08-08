package com.github.javanti.psychologicalGroups.task;

import com.github.javanti.psychologicalGroups.registry.PlayerRoleRegistry;
import com.github.javanti.psychologicalGroups.role.PlayerRole;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class BurningInSonTask implements Runnable {
  private final PlayerRoleRegistry registry;
  
  private final int burnTicks;
  
  public BurningInSonTask(PlayerRoleRegistry registry, int burnTicks) {
    this.registry = registry;
    this.burnTicks = burnTicks;
  }
  
  public void run() {
    for (Player player : Bukkit.getOnlinePlayers()) {
      PlayerRole playerRole = this.registry.getRole(player.getUniqueId());
      if(playerRole == null) continue;
      if(!playerRole.getRoleName().equalsIgnoreCase("вампир")) continue;
      if(!isInSunlight(player)) continue;
      player.setFireTicks(this.burnTicks);
    }
  }

  private boolean isInSunlight(Player player) {
    int playerY = player.getLocation().getBlockY();
    int highestBlockY = player.getWorld().getHighestBlockYAt(player.getLocation());

    // Проверяем наличие блоков над игроком
    if (playerY < highestBlockY) {
      return false; // Над игроком есть блоки
    }

    long time = player.getWorld().getTime();
      // Утро и день
      return time >= 0 && time <= 12300;
  }

}
