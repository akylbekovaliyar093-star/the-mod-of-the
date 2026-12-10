package ru.plank.voidworld;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;

/**
 * Creates the initial one-block-wide support column for a player entering
 * a newly created Void World. This is an early prototype; vertical-only
 * world generation is not implemented yet.
 */
public final class VoidWorldEvents {
    private static final String INITIALIZED_KEY = "voidworld_initial_column";

    private VoidWorldEvents() {}

    public static void register() {
        MinecraftForge.EVENT_BUS.register(VoidWorldEvents.class);
    }

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        if (!(player.level() instanceof ServerLevel level)) {
            return;
        }
        if (player.getPersistentData().getBoolean(INITIALIZED_KEY).orElse(false)) {
            return;
        }

        int x = player.blockPosition().getX();
        int z = player.blockPosition().getZ();
        int spawnY = 128;
        int bottomY = level.getMinY();

        for (int y = bottomY; y < spawnY; y++) {
            level.setBlock(new BlockPos(x, y, z), Blocks.STONE.defaultBlockState(), 3);
        }

        player.teleportTo(x + 0.5D, spawnY, z + 0.5D);
        player.getPersistentData().putBoolean(INITIALIZED_KEY, true);
    }
}
