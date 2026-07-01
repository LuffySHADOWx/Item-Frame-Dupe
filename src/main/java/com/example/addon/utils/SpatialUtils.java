package com.example.addon.utils;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

import java.util.ArrayList;
import java.util.List;

public final class SpatialUtils {
    private static final ArrayList<BlockPos> REUSABLE_BLOCK_LIST = new ArrayList<>();

    private SpatialUtils() {}

    public static List<BlockPos> getSphere(BlockPos centerPos, int radius, int height) {
        REUSABLE_BLOCK_LIST.clear();

        for (int i = centerPos.getX() - radius; i < centerPos.getX() + radius; i++) {
            for (int j = centerPos.getY() - height; j < centerPos.getY() + height; j++) {
                for (int k = centerPos.getZ() - radius; k < centerPos.getZ() + radius; k++) {
                    BlockPos pos = new BlockPos(i, j, k);
                    if (distanceBetween(centerPos, pos) <= radius && !REUSABLE_BLOCK_LIST.contains(pos)) {
                        REUSABLE_BLOCK_LIST.add(pos);
                    }
                }
            }
        }

        return REUSABLE_BLOCK_LIST;
    }

    public static double distanceBetween(BlockPos pos1, BlockPos pos2) {
        double d = pos1.getX() - pos2.getX();
        double e = pos1.getY() - pos2.getY();
        double f = pos1.getZ() - pos2.getZ();
        return MathHelper.sqrt((float) (d * d + e * e + f * f));
    }
}
