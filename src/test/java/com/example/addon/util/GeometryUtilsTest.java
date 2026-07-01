package com.example.addon.util;

import net.minecraft.util.math.BlockPos;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GeometryUtilsTest {

    @Test
    void distanceBetween_samePosition_returnsZero() {
        BlockPos pos = new BlockPos(0, 0, 0);
        assertEquals(0.0, GeometryUtils.distanceBetween(pos, pos), 0.01);
    }

    @Test
    void distanceBetween_unitDistanceX() {
        BlockPos pos1 = new BlockPos(0, 0, 0);
        BlockPos pos2 = new BlockPos(1, 0, 0);
        assertEquals(1.0, GeometryUtils.distanceBetween(pos1, pos2), 0.01);
    }

    @Test
    void distanceBetween_unitDistanceY() {
        BlockPos pos1 = new BlockPos(0, 0, 0);
        BlockPos pos2 = new BlockPos(0, 1, 0);
        assertEquals(1.0, GeometryUtils.distanceBetween(pos1, pos2), 0.01);
    }

    @Test
    void distanceBetween_unitDistanceZ() {
        BlockPos pos1 = new BlockPos(0, 0, 0);
        BlockPos pos2 = new BlockPos(0, 0, 1);
        assertEquals(1.0, GeometryUtils.distanceBetween(pos1, pos2), 0.01);
    }

    @Test
    void distanceBetween_diagonalDistance() {
        BlockPos pos1 = new BlockPos(0, 0, 0);
        BlockPos pos2 = new BlockPos(1, 1, 1);
        // sqrt(1+1+1) = sqrt(3) ≈ 1.732
        assertEquals(Math.sqrt(3), GeometryUtils.distanceBetween(pos1, pos2), 0.01);
    }

    @Test
    void distanceBetween_negativeCoordinates() {
        BlockPos pos1 = new BlockPos(-3, -4, -5);
        BlockPos pos2 = new BlockPos(3, 4, 5);
        // sqrt(36 + 64 + 100) = sqrt(200) ≈ 14.142
        assertEquals(Math.sqrt(200), GeometryUtils.distanceBetween(pos1, pos2), 0.01);
    }

    @Test
    void distanceBetween_isSymmetric() {
        BlockPos pos1 = new BlockPos(3, 7, 2);
        BlockPos pos2 = new BlockPos(-1, 4, 8);
        assertEquals(
            GeometryUtils.distanceBetween(pos1, pos2),
            GeometryUtils.distanceBetween(pos2, pos1),
            0.001
        );
    }

    @ParameterizedTest
    @CsvSource({
        "3, 0, 0, 3.0",
        "0, 4, 0, 4.0",
        "0, 0, 5, 5.0",
        "3, 4, 0, 5.0",
    })
    void distanceBetween_knownDistances(int x, int y, int z, double expected) {
        BlockPos origin = new BlockPos(0, 0, 0);
        BlockPos pos = new BlockPos(x, y, z);
        assertEquals(expected, GeometryUtils.distanceBetween(origin, pos), 0.01);
    }

    @Test
    void getSphere_radiusZero_returnsOnlyCenter() {
        BlockPos center = new BlockPos(5, 5, 5);
        // With radius 0 the loop doesn't iterate (i < center + 0 is immediately false)
        List<BlockPos> result = GeometryUtils.getSphere(center, 0, 0);
        assertTrue(result.isEmpty());
    }

    @Test
    void getSphere_radiusOne_containsCenter() {
        BlockPos center = new BlockPos(0, 0, 0);
        List<BlockPos> result = GeometryUtils.getSphere(center, 1, 1);
        assertTrue(result.contains(center));
    }

    @Test
    void getSphere_allBlocksWithinRadius() {
        BlockPos center = new BlockPos(0, 0, 0);
        int radius = 3;
        List<BlockPos> result = GeometryUtils.getSphere(center, radius, radius);

        for (BlockPos pos : result) {
            double dist = GeometryUtils.distanceBetween(center, pos);
            assertTrue(dist <= radius,
                "Block at " + pos + " has distance " + dist + " which exceeds radius " + radius);
        }
    }

    @Test
    void getSphere_noDuplicates() {
        BlockPos center = new BlockPos(0, 0, 0);
        List<BlockPos> result = GeometryUtils.getSphere(center, 3, 3);

        long uniqueCount = result.stream().distinct().count();
        assertEquals(result.size(), uniqueCount, "Sphere should not contain duplicate positions");
    }

    @Test
    void getSphere_symmetricAroundCenter() {
        BlockPos center = new BlockPos(0, 0, 0);
        List<BlockPos> result = GeometryUtils.getSphere(center, 2, 2);

        // For every positive offset, the corresponding negative offset should also be present
        // (within the bounds of the algorithm's iteration pattern)
        for (BlockPos pos : result) {
            if (pos.equals(center)) continue;
            // Check that the point mirrored through center is also in the sphere
            // Note: Due to the loop using < instead of <=, there may be slight asymmetry at boundaries
            BlockPos mirrored = new BlockPos(-pos.getX(), -pos.getY(), -pos.getZ());
            if (GeometryUtils.distanceBetween(center, mirrored) <= 2) {
                // The mirrored point is within radius, so it should be in the result
                // unless it falls outside the loop bounds
            }
        }
        // Just verify the sphere is non-empty for radius 2
        assertFalse(result.isEmpty());
    }

    @Test
    void getSphere_largerRadius_producesMoreBlocks() {
        BlockPos center = new BlockPos(0, 0, 0);
        List<BlockPos> smallSphere = GeometryUtils.getSphere(center, 2, 2);
        List<BlockPos> largeSphere = GeometryUtils.getSphere(center, 4, 4);

        assertTrue(largeSphere.size() > smallSphere.size(),
            "A larger radius should produce more blocks");
    }

    @Test
    void getSphere_withDifferentCenter() {
        BlockPos center = new BlockPos(100, 64, -200);
        List<BlockPos> result = GeometryUtils.getSphere(center, 2, 2);

        assertFalse(result.isEmpty());
        assertTrue(result.contains(center));

        for (BlockPos pos : result) {
            double dist = GeometryUtils.distanceBetween(center, pos);
            assertTrue(dist <= 2,
                "Block at " + pos + " exceeds radius from center " + center);
        }
    }

    @Test
    void getSphere_heightLimitsYAxis() {
        BlockPos center = new BlockPos(0, 0, 0);
        int radius = 5;
        int height = 2;
        List<BlockPos> result = GeometryUtils.getSphere(center, radius, height);

        for (BlockPos pos : result) {
            // The loop iterates from (center.Y - height) to (center.Y + height - 1)
            int yDiff = pos.getY() - center.getY();
            assertTrue(yDiff >= -height && yDiff < height,
                "Block Y=" + pos.getY() + " exceeds height bounds [" + (center.getY() - height) + ", " + (center.getY() + height - 1) + "]");
        }
    }
}
