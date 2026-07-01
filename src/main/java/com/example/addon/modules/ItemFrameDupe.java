package com.example.addon.modules;

import com.example.addon.ItemFrameDupeAddon;
import com.example.addon.utils.EntityUtils;
import com.example.addon.utils.SpatialUtils;
import com.example.addon.utils.ThreadUtils;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.Utils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ItemFrameDupe extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    private final Setting<Integer> distance = sgGeneral.add(new IntSetting.Builder()
        .name("distance")
        .description("The max distance to search for pistons.")
        .min(1)
        .sliderMin(1)
        .defaultValue(5)
        .sliderMax(6)
        .max(6)
        .build()
    );

    private final Setting<Integer> delay = sgGeneral.add(new IntSetting.Builder()
        .name("delay")
        .description("The delay between rotations in ticks.")
        .min(1)
        .defaultValue(1)
        .sliderMax(10)
        .build()
    );

    private final Setting<Boolean> rotate = sgGeneral.add(new BoolSetting.Builder()
        .name("rotate")
        .description("Should the player rotate his head to the item frame.")
        .defaultValue(true)
        .build()
    );

    private final Setting<Boolean> rotateItem = sgGeneral.add(new BoolSetting.Builder()
        .name("rotate item")
        .description("Whether or not to keep rotating the item frame")
        .defaultValue(true)
        .build()
    );

    private final Setting<Boolean> swapBack = sgGeneral.add(new BoolSetting.Builder()
        .name("swap-back")
        .description("Whether or not to swap back to the previous held item after placing.")
        .defaultValue(true)
        .build()
    );

    private final Setting<Integer> breakDelay = sgGeneral.add(new IntSetting.Builder()
        .name("item-break-delay")
        .description("The amount of delay between breaking the item in ticks.")
        .defaultValue(3)
        .min(3)
        .sliderMax(60)
        .build()
    );

    private static final double SEARCH_RANGE = 3.0;
    private static final long INTERACT_DELAY_MS = 600;

    public ItemFrameDupe() {
        super(ItemFrameDupeAddon.CATEGORY, "Auto Dupe", "Automatically places item frames on pistons (or not) and performs the item frame dupe");
    }

    private int timer;
    private final ArrayList<BlockPos> positions = new ArrayList<>();
    private Thread placeThread = null;
    private int breakDelayTimer;
    private ItemStack previousMainHandItem;

    @Override
    public void onActivate() {
        timer = delay.get();
        breakDelayTimer = 0;
        previousMainHandItem = mc.player.getMainHandStack().copy();
    }

    @Override
    public void onDeactivate() {
        super.onDeactivate();
        placeThread = null;
        breakDelayTimer = 0;
    }

    @EventHandler
    private void onTick(TickEvent.Pre event) {
        if (!Utils.canUpdate()) return;

        ClientPlayerInteractionManager interactionManager = mc.interactionManager;
        assert mc.world != null;
        assert mc.player != null;

        if (timer > 0) {
            timer--;
            return;
        } else {
            timer = delay.get();
        }

        placeThread = new Thread(() -> {
            Optional<ItemFrameEntity> optionalFrame = EntityUtils.findNearest(
                mc.player.getWorld(), mc.player, ItemFrameEntity.class, SEARCH_RANGE
            );

            if (optionalFrame.isEmpty()) return;

            ItemFrameEntity itemFrame = optionalFrame.get();
            assert interactionManager != null;

            interactionManager.interactEntity(mc.player, itemFrame, Hand.MAIN_HAND);

            if (itemFrame.getHeldItemStack().getCount() > 0) {
                if (rotateItem.get()) {
                    interactionManager.interactEntity(mc.player, itemFrame, Hand.MAIN_HAND);
                }

                ThreadUtils.safeSleep(INTERACT_DELAY_MS);

                breakDelayTimer++;
                if (breakDelayTimer > breakDelay.get()) {
                    if (itemFrame.getHeldItemStack().isEmpty() && mc.player.getMainHandStack().isEmpty()) {
                        breakDelayTimer = 0;
                        return;
                    }
                    interactionManager.attackEntity(mc.player, itemFrame);
                    breakDelayTimer = 0;
                }
            }
        });
        placeThread.setName("PB-Thread");
        placeThread.start();
    }

    public static List<BlockPos> getSphere(BlockPos centerPos, int radius, int height) {
        return SpatialUtils.getSphere(centerPos, radius, height);
    }

    public static double distanceBetween(BlockPos pos1, BlockPos pos2) {
        return SpatialUtils.distanceBetween(pos1, pos2);
    }
}
