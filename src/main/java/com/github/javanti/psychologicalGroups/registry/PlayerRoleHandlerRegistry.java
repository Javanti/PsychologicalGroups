package com.github.javanti.psychologicalGroups.registry;

import com.github.javanti.psychologicalGroups.handler.PlayerRoleEventHandler;
import com.github.javanti.psychologicalGroups.role.PlayerRole;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerEvent;


import java.util.UUID;

@RequiredArgsConstructor
public class PlayerRoleHandlerRegistry {
    private final Multimap<HandlerKey, PlayerRoleEventHandler<?, ?>> eventHandlers = ArrayListMultimap.create();
    private final PlayerRoleRegistry roleRegistry;

    public <E extends Event, R extends PlayerRole> void registerHandler(@NonNull PlayerRoleEventHandler<E, R> handler, @NonNull Class<E> eventClass, @NonNull Class<R> roleClass) {
        eventHandlers.put(new HandlerKey(eventClass, roleClass), handler);
    }

    public <E extends Event, R extends PlayerRole> void registerForAll(@NonNull PlayerRoleEventHandler<E, R> handler, @NonNull Class<E> eventClass, @NonNull Class<R> roleClass) {
        for (PlayerRole role : roleRegistry.getRoles().values()) {
            Class<? extends PlayerRole> roleClazz = role.getClass();
            registerHandler(handler, eventClass, (Class<R>) roleClazz);
        }
    }

    public <E extends Event> void handleEvent(E event, UUID playerUuid) {
        if(playerUuid == null) return;
        PlayerRole role = roleRegistry.getRole(playerUuid);
        if(role == null) return;
        handle(event, role);

    }

    public <E extends Event> void handleEvent(E event, UUID... playerUuids){
        if(playerUuids == null) return;
        for(UUID uuid : playerUuids){
            handleEvent(event, uuid);
        }
    }

    public <E extends PlayerEvent> void handleEvent(E event){
        Player player = event.getPlayer();
        PlayerRole role = roleRegistry.getRole(player.getUniqueId());
        if(role == null) return;
        handle(event, role);
    }
    @SuppressWarnings("unchecked")
    private <E extends Event, R extends PlayerRole> void handle(E event, R role) {
        HandlerKey key = new HandlerKey(event.getClass(), role.getClass());
        for(PlayerRoleEventHandler<?,?> handler : eventHandlers.get(key)) {
            PlayerRoleEventHandler<E,R> neededHandler = (PlayerRoleEventHandler<E,R>) handler;
            neededHandler.handle(event, role);
        }
    }

    private record HandlerKey(Class<? extends Event> eventClass, Class<? extends PlayerRole> roleClass) {

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            HandlerKey that = (HandlerKey) o;
            return eventClass.equals(that.eventClass) && roleClass.equals(that.roleClass);
        }
    }
}
