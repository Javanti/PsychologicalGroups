package com.github.javanti.psychologicalGroups.role;

import com.github.javanti.psychologicalGroups.module.BaseAttribute;
import lombok.RequiredArgsConstructor;
import org.bukkit.Material;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;

import java.util.List;
import java.util.Map;
import java.util.Set;

@RequiredArgsConstructor
public abstract class ConfigurablePlayerRole implements PlayerRole{
    @Override
    public void give(Player player){
        if(player == null) return;
        applyForeverEffects(player,true);
        applyModifiers(player,true);
    }

    @Override
    public void remove(Player player){
        if(player == null) return;
        applyForeverEffects(player,false);
        applyModifiers(player,false);
    }

    protected void applyForeverEffects(Player player, boolean give){
        for(PotionEffect effect: getForeverEffects()){
            if(give){
                if(!player.hasPotionEffect(effect.getType())){
                    player.addPotionEffect(effect);
                }
            }
            else {
                if(player.hasPotionEffect(effect.getType())){
                    player.removePotionEffect(effect.getType());
                }
            }
        }
    }

    protected void applyModifiers(Player player, boolean give){
        for(Map.Entry<Attribute, BaseAttribute> entry: getModifiers().entrySet()){
            AttributeInstance instance = player.getAttribute(entry.getKey());
            if(instance == null) continue;
            BaseAttribute baseAttribute = entry.getValue();
            double value = (give ? baseAttribute.value(): baseAttribute.defaultValue());
            instance.setBaseValue(value);
        }
    }

    protected Map<Attribute, BaseAttribute> getModifiers(){
        return Map.of();
    }

    public Set<Material> getAllowedFoods(){
        return Set.of();
    }
    public Set<Material> getNotAllowedFoods(){
        return Set.of();
    }

    public List<PotionEffect> getForeverEffects() {
        return List.of();
    }
}
