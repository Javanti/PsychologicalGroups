package com.github.javanti.psychologicalGroups.task;

import lombok.Getter;
import org.bukkit.entity.LivingEntity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Getter
public class ScaredMonsterTask implements Runnable {
  private final List<LivingEntity> livingEntities = new ArrayList<>();

  public void run() {
    Iterator<LivingEntity> iterator = this.livingEntities.iterator();
    while (iterator.hasNext()) {
      LivingEntity entity = iterator.next();
      entity.setAI(true);
      iterator.remove();
    } 
  }
}