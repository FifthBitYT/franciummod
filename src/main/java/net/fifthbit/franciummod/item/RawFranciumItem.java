package net.fifthbit.franciummod.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.world.explosion.Explosion;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class RawFranciumItem extends Item {
    // Track when each player first got francium in their inventory
    private static final Map<UUID, Long> playerTimers = new HashMap<>();
    private static final long EXPLOSION_DELAY = 4000; // 4 seconds in milliseconds

    public RawFranciumItem(Settings settings) {
        super(settings);
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        if (world.isClient || !(entity instanceof PlayerEntity player)) {
            return;
        }

        UUID playerId = player.getUuid();

        // Check if player has francium in inventory
        boolean hasFrancium = false;
        for (ItemStack itemStack : player.getInventory().main) {
            if (itemStack.getItem() instanceof RawFranciumItem) {
                hasFrancium = true;
                break;
            }
        }

        if (hasFrancium) {
            // Start timer if not already started
            if (!playerTimers.containsKey(playerId)) {
                playerTimers.put(playerId, System.currentTimeMillis());
            } else {
                // Check if 4 seconds have passed
                long timeElapsed = System.currentTimeMillis() - playerTimers.get(playerId);
                if (timeElapsed >= EXPLOSION_DELAY) {
                    // BOOM! Create massive explosion that kills the player
                    world.createExplosion(null, player.getX(), player.getY(), player.getZ(),
                            10.0F, World.ExplosionSourceType.TNT);

                    // Remove all francium from player's inventory
                    for (int i = 0; i < player.getInventory().size(); i++) {
                        ItemStack itemStack = player.getInventory().getStack(i);
                        if (itemStack.getItem() instanceof RawFranciumItem) {
                            player.getInventory().setStack(i, ItemStack.EMPTY);
                        }
                    }

                    // Reset timer
                    playerTimers.remove(playerId);
                }
            }
        } else {
            // Player no longer has francium, reset timer
            playerTimers.remove(playerId);
        }
    }
}