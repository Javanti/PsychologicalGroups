package com.github.javanti.psychologicalGroups.role.impl;

import com.github.javanti.psychologicalGroups.config.DefaultConfig;
import com.github.javanti.psychologicalGroups.role.ConfigurablePlayerRole;
import lombok.NonNull;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Collection;
import java.util.List;
public class WerwolfRole extends ConfigurablePlayerRole {
    private final DefaultConfig config;

    public WerwolfRole(@NonNull DefaultConfig config){
        this.config = config;
    }
    @Override
    public String getRoleName() {
        return "оборотень";
    }

    public Collection<PotionEffect> getNightEffects() {
        return  List.of(new PotionEffect(PotionEffectType.SLOWNESS, config.getFlyingTicks(),0,false,false),
                new PotionEffect(PotionEffectType.WEAKNESS,config.getFlyingTicks(),1,false,false));
    }

    public Collection<PotionEffect> getSunEffects() {
        return List.of(new PotionEffect(PotionEffectType.STRENGTH,config.getFlyingTicks(),1,false,false),
                new PotionEffect(PotionEffectType.SPEED,config.getFlyingTicks(),1,false,false));
    }
}
