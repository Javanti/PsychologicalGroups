package com.github.javanti.psychologicalGroups.role.impl;

import com.github.javanti.psychologicalGroups.role.ConfigurablePlayerRole;
import lombok.Getter;
import org.bukkit.Material;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.List;
import java.util.Set;

public class SchizophrenicRole extends ConfigurablePlayerRole {
    @Getter
    private final Material[] cantInteractingMaterials = new Material[] { Material.BONE_MEAL };
    private final List<PotionEffect> foreverEffects = List.of(new PotionEffect(PotionEffectType.STRENGTH, Integer.MAX_VALUE, 1));
    private final Set<Material> notAllowedFoods = Set.of(Material.POTATO, Material.POISONOUS_POTATO, Material.MELON_SLICE, Material.GLOW_BERRIES,
            Material.SWEET_BERRIES, Material.CARROT, Material.CHORUS_FRUIT, Material.APPLE, Material.GOLDEN_APPLE, Material.ENCHANTED_GOLDEN_APPLE,
            Material.BAKED_POTATO, Material.GOLDEN_CARROT, Material.PUMPKIN_PIE, Material.CAKE
    );


    @Override
    public String getRoleName() {
        return "шизофреник";
    }

    @Override
    public Set<Material> getNotAllowedFoods() {
        return notAllowedFoods;
    }

    @Override
    public List<PotionEffect> getForeverEffects() {
        return foreverEffects;
    }

}
