package com.github.javanti.psychologicalGroups.role.impl;

import com.github.javanti.psychologicalGroups.module.BaseAttribute;
import com.github.javanti.psychologicalGroups.role.ConfigurablePlayerRole;

import lombok.Getter;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Map;

public class IrradiatedRole extends ConfigurablePlayerRole {
    @Getter
    private final PotionEffect[] randomEffects = new PotionEffect[] {
            new PotionEffect(PotionEffectType.DARKNESS, 2400, 0),
            new PotionEffect(PotionEffectType.SLOW_FALLING, 1200, 0),
            new PotionEffect(PotionEffectType.LEVITATION, 600, 0),
            new PotionEffect(PotionEffectType.WITHER, 900, 0),
            new PotionEffect(PotionEffectType.POISON, 3600, 0),
            new PotionEffect(PotionEffectType.WEAKNESS, 6000, 0),
            new PotionEffect(PotionEffectType.HUNGER, 3600, 0),
            new PotionEffect(PotionEffectType.BLINDNESS, 1200, 0),
            new PotionEffect(PotionEffectType.NAUSEA, 1200, 0),
            new PotionEffect(PotionEffectType.SLOWNESS, 3600, 0) };

    @Getter
    private final PotionEffect[] boostEffects = new PotionEffect[] {
            new PotionEffect(PotionEffectType.SPEED, 6000, 1),
            new PotionEffect(PotionEffectType.STRENGTH, 6000, 1),
            new PotionEffect(PotionEffectType.HASTE, 6000, 1) };

    private final Map<Attribute,BaseAttribute> attributes = Map.of(Attribute.GENERIC_MAX_HEALTH,new BaseAttribute(26,20));



    @Override
    public void give(Player player){
        if(player == null) return;
        applyModifiers(player,true);
    }

    @Override
    public void remove(Player player){
        if(player == null) return;
        applyModifiers(player,false);
    }

    @Override
    public String getRoleName() {
        return "зараженный";
    }

    @Override
    public Map<Attribute, BaseAttribute> getModifiers() {
        return attributes;
    }

}