package com.github.javanti.psychologicalGroups.role.impl;

import com.github.javanti.psychologicalGroups.module.BaseAttribute;
import com.github.javanti.psychologicalGroups.role.ConfigurablePlayerRole;
import org.bukkit.Material;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class VampireRole extends ConfigurablePlayerRole {
    private final Set<Material> allowedFoodMaterials = Set.of(Material.CHORUS_FRUIT, Material.ROTTEN_FLESH, Material.BEEF, Material.RABBIT,
            Material.PORKCHOP, Material.CHICKEN, Material.COD, Material.SALMON, Material.MUTTON, Material.SPIDER_EYE, Material.DRIED_KELP
    );
    private final List<PotionEffect> foreverEffects = List.of(
            new PotionEffect(PotionEffectType.NIGHT_VISION, Integer.MAX_VALUE, 0, false, false)
    );
    private final Map<Attribute,BaseAttribute> attributes = Map.of(Attribute.GENERIC_MAX_HEALTH, new BaseAttribute(14, 20));

    @Override
    public String getRoleName() {
        return "вампир";
    }

    @Override
    public void remove(Player player) {
        if (player == null) return;
        applyForeverEffects(player, false);
        applyModifiers(player,false);
        player.setAllowFlight(false);

    }

    @Override
    public Set<Material> getAllowedFoods() {
        return allowedFoodMaterials;
    }

    @Override
    public List<PotionEffect> getForeverEffects() {
        return foreverEffects;
    }

    @Override
    public Map<Attribute, BaseAttribute> getModifiers() {
        return attributes;
    }


}
