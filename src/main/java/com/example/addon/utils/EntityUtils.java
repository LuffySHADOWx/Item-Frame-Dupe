package com.example.addon.utils;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;

import java.util.List;
import java.util.Optional;

public final class EntityUtils {
    private EntityUtils() {}

    public static <T extends Entity> Optional<T> findNearest(World world, ClientPlayerEntity player, Class<T> entityClass, double range) {
        Box box = new Box(
            player.getEyePos().add(-range, -range, -range),
            player.getEyePos().add(range, range, range)
        );
        List<T> entities = world.getEntitiesByClass(entityClass, box, entity -> true);
        if (entities.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(entities.get(0));
    }
}
