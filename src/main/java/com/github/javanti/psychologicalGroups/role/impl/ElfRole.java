package com.github.javanti.psychologicalGroups.role.impl;

import com.github.javanti.psychologicalGroups.module.BaseAttribute;
import com.github.javanti.psychologicalGroups.role.ConfigurablePlayerRole;
import lombok.NonNull;
import org.bukkit.attribute.Attribute;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class ElfRole extends ConfigurablePlayerRole {
    private final Map<UUID, Long> lastSleepTime = new HashMap<>();
    private final Map<Attribute,BaseAttribute> attributes = Map.of(Attribute.GENERIC_MAX_HEALTH, new BaseAttribute(16, 20));
    private final List<PotionEffect> foreverEffects = List.of(
            new PotionEffect(PotionEffectType.REGENERATION, Integer.MAX_VALUE, 0),
            new PotionEffect(PotionEffectType.NIGHT_VISION, Integer.MAX_VALUE, 0),
            new PotionEffect(PotionEffectType.WEAKNESS, Integer.MAX_VALUE, 0));

    @Override
    public String getRoleName() {
        return "эльф";
    }

    @Override
    public List<PotionEffect> getForeverEffects() {
        return foreverEffects;
    }

    @Override
    public Map<Attribute, BaseAttribute> getModifiers() {
        return attributes;
    }

    public boolean canSleep(@NonNull UUID playerUuid) {
        long currentTime = System.currentTimeMillis();
        long lastSleep = lastSleepTime.getOrDefault(playerUuid, 0L);
        long timeSinceLastSleep = currentTime - lastSleep;
        return timeSinceLastSleep >= 24000L * 50;
    }

    public void updateSleeping(@NonNull UUID playerUuid) {
        lastSleepTime.put(playerUuid, System.currentTimeMillis());
    }
}

