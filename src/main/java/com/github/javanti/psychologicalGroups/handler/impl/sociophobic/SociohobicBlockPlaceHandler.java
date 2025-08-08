package com.github.javanti.psychologicalGroups.handler.impl.sociophobic;

import com.github.javanti.psychologicalGroups.handler.PlayerRoleEventHandler;
import com.github.javanti.psychologicalGroups.role.impl.SociophobicRole;
import lombok.NonNull;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.util.Vector;

import java.util.Random;

public class SociohobicBlockPlaceHandler implements PlayerRoleEventHandler<BlockPlaceEvent, SociophobicRole> {
    private static final Random RANDOM = new Random();
    @Override
    public void handle(@NonNull BlockPlaceEvent event, @NonNull SociophobicRole role) {
        double chance = Math.random() * 100.0D;
        if (chance <= 10.0D) {
            Location originalLocation = event.getBlock().getLocation();
            Location newLocation = getRandomAdjacentLocation(originalLocation);
            if (newLocation.getBlock().getType() == Material.AIR) {
                newLocation.getBlock().setType(event.getBlock().getType());
                event.setCancelled(true);
            }
        }
    }

    private Location getRandomAdjacentLocation(Location originalLocation) {
        int direction = RANDOM.nextBoolean() ? -1 : 1;
        Vector offset = new Vector(direction, 0, 0);
        return originalLocation.clone().add(offset);
    }
}
