package com.github.javanti.psychologicalGroups.task;

import com.github.javanti.psychologicalGroups.registry.PlayerRoleRegistry;
import com.github.javanti.psychologicalGroups.role.impl.IrradiatedRole;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.Random;

public class RandomNegativeEffectsTask implements Runnable {
  private final PlayerRoleRegistry registry;
  
  private static final Random RANDOM = new Random();
  
  public RandomNegativeEffectsTask(PlayerRoleRegistry registry) {
    this.registry = registry;
  }

  public void run() {
    for (Player player : Bukkit.getOnlinePlayers()) {
      IrradiatedRole role = registry.getRole(player.getUniqueId(),IrradiatedRole.class);
      if (role != null && role.getRoleName().equalsIgnoreCase("зараженный")) {
        int index = RANDOM.nextInt(role.getRandomEffects().length);
        player.addPotionEffect(role.getRandomEffects()[index]);
      }
    } 
  }
}