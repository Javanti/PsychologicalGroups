package com.github.javanti.psychologicalGroups.listener;

import com.github.javanti.psychologicalGroups.registry.PlayerRoleHandlerRegistry;
import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityPotionEffectEvent;
import org.bukkit.event.player.*;
import org.bukkit.plugin.java.JavaPlugin;

@RequiredArgsConstructor
public class PluginListener implements Listener {
    private final PlayerRoleHandlerRegistry handlerRegistry;
    private final JavaPlugin plugin;

    @EventHandler
    public void onJoinGame(PlayerJoinEvent event) {
        Bukkit.getScheduler().runTaskLater(plugin, () -> handlerRegistry.handleEvent(event),20);
    }

    @EventHandler
    public void onLeaveGame(PlayerQuitEvent event) {
        handlerRegistry.handleEvent(event);
    }

    @EventHandler
    public void onSleeping(PlayerBedEnterEvent event) {
        handlerRegistry.handleEvent(event);
    }

    @EventHandler
    public void onRespawn(PlayerRespawnEvent event) {
        Bukkit.getScheduler().runTaskLater(plugin, () -> handlerRegistry.handleEvent(event),20);
    }

    @EventHandler
    public void onItemConsume(PlayerItemConsumeEvent event) {
        handlerRegistry.handleEvent(event);
    }

    @EventHandler
    public void onPotionEffect(EntityPotionEffectEvent event) {
        handlerRegistry.handleEvent(event,event.getEntity().getUniqueId());
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        handlerRegistry.handleEvent(event);
    }

    @EventHandler
    public void onAttack(EntityDamageByEntityEvent event) {
        handlerRegistry.handleEvent(event,event.getDamager().getUniqueId(),event.getEntity().getUniqueId());
    }

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        handlerRegistry.handleEvent(event);
    }


}
