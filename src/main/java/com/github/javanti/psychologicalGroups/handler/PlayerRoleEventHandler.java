package com.github.javanti.psychologicalGroups.handler;

import com.github.javanti.psychologicalGroups.role.PlayerRole;
import lombok.NonNull;
import org.bukkit.event.Event;

public interface PlayerRoleEventHandler<E extends Event,R extends PlayerRole> {
    void handle(@NonNull E event, @NonNull R role);
}
