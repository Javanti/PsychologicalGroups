package com.github.javanti.psychologicalGroups.task;

import com.github.javanti.psychologicalGroups.config.DefaultConfig;
import com.github.javanti.psychologicalGroups.registry.PlayerRoleRegistry;

import com.github.javanti.psychologicalGroups.role.PlayerRole;
import com.github.javanti.psychologicalGroups.util.PluginUtils;
import lombok.NonNull;
import org.bukkit.Bukkit;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class PlayersNerdyTask implements Runnable {
  private final PlayerRoleRegistry registry;
  
  private final ScaredMonsterTask scaredMonsterTask;
  
  private final DefaultConfig defaultConfig;
  
  public PlayersNerdyTask(@NonNull PlayerRoleRegistry registry, @NonNull ScaredMonsterTask scaredMonsterTask, @NonNull DefaultConfig defaultConfig) {
      this.registry = registry;
    this.scaredMonsterTask = scaredMonsterTask;
    this.defaultConfig = defaultConfig;
  }
  
  public void run() {
    for (Player player : Bukkit.getOnlinePlayers()) {
      PlayerRole role = registry.getRole(player.getUniqueId());
      if(role != null && role.getRoleName().equalsIgnoreCase("социофоб")){
        if (PluginUtils.playerNerdy(player, this.defaultConfig.getPlayerRadius())) {
          player.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 100, 1));
          player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 100, 1));
        }
        for (Monster monster : PluginUtils.getMonstersInNerdy(player,defaultConfig.getMonstersRadius())) {
          this.scaredMonsterTask.getLivingEntities().add(monster);
          monster.setAI(false);
        }
      }
    } 
  }
}
