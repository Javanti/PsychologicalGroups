package com.github.javanti.psychologicalGroups.registry;

import com.github.javanti.psychologicalGroups.role.PlayerRole;
import lombok.Getter;
import lombok.NonNull;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

public class PlayerRoleRegistry {
    @Getter
    private final Map<String, PlayerRole> roles = new HashMap<>();
    private final Map<UUID,PlayerRole> givenRoles = new HashMap<>();

    public void registerRole(@NonNull PlayerRole role) {
        if(roles.containsKey(role.getRoleName())) {
            throw new IllegalArgumentException("Role already registered: " + role.getRoleName());
        }
        roles.put(role.getRoleName().toLowerCase(Locale.ENGLISH), role);
    }

    public PlayerRole getRole(@NonNull String roleName) {
        return roles.get(roleName.toLowerCase(Locale.ENGLISH));
    }

    public <R extends PlayerRole> R getRole(@NonNull String roleName, @NonNull Class<R> roleClass) {
        PlayerRole role = getRole(roleName);
        if(!roleClass.isInstance(role)){
            return null;
        }
        return roleClass.cast(role);
    }

    public boolean giveRole(@NonNull String roleName, @NonNull UUID playerUUID) {
        Player player = Bukkit.getPlayer(playerUUID);
        if(roleNotRegistered(roleName) || player == null) return false;
        PlayerRole role = getRole(roleName);
        removeRole(player);
        giveRole(player,role);
        return true;
    }

    public PlayerRole getRole(@NonNull UUID playerUUID){
        return givenRoles.get(playerUUID);
    }

    public <R extends PlayerRole> R getRole(@NonNull UUID playerUUID, @NonNull Class<R> roleClass) {
        PlayerRole role = getRole(playerUUID);
        if(!roleClass.isInstance(role)){
            return null;
        }
        return roleClass.cast(role);
    }

    public boolean roleNotRegistered(String roleName){
        return !roles.containsKey(roleName.toLowerCase(Locale.ENGLISH));
    }

    public boolean removeRole(@NonNull UUID playerUUID){
        Player player = Bukkit.getPlayer(playerUUID);
        PlayerRole role = getRole(playerUUID);
        if(role == null) return false;
        removeRole(player);
        return true;
    }

    private void giveRole(Player player, @NonNull PlayerRole role){
        if(player != null){
            role.give(player);
            givenRoles.put(player.getUniqueId(),role);
        }
    }

    private void removeRole(Player player){
        if(player != null){
            PlayerRole role = getRole(player.getUniqueId());
            if(role != null){
                role.remove(player);
                givenRoles.remove(player.getUniqueId());
            }
        }
    }

    public void clearAll() {
        for(Map.Entry<UUID,PlayerRole> entry: givenRoles.entrySet()){
            Player player = Bukkit.getPlayer(entry.getKey());
            if(player != null) removeRole(player);


        }
    }
}
