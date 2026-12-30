// Copyright (c) 2026 zetayuzu
// SPDX-License-Identifier: LGPL-2.1-only

package io.github.zetayuzu.ircouplingfix;

import cam72cam.immersiverailroading.entity.physics.Simulation;
import cam72cam.mod.math.Vec3i;
import cam72cam.mod.world.World;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(Simulation.class)
abstract class SimulationMixin {
    // Only the missing partner check follows the last-known position lookup.
    // The earlier check in simulateTick controls chunk loading itself.
    @WrapOperation(
        method = "simulateTick(I)V",
        slice = @Slice(from = @At(value = "INVOKE",
            target = "Ljava/util/Optional;orElse(Ljava/lang/Object;)Ljava/lang/Object;")),
        at = @At(value = "INVOKE",
            target = "Lcam72cam/mod/world/World;isBlockLoaded(Lcam72cam/mod/math/Vec3i;)Z"),
        require = 1, allow = 1
    )
    private boolean irCouplingFix$partnerChunkReady(World world, Vec3i pos, Operation<Boolean> original) {
        // Block data can arrive before the car entities in the same chunk.
        return original.call(world, pos) && (!(world.internal instanceof ServerLevel level)
            || level.areEntitiesLoaded(ChunkPos.asLong(pos.x >> 4, pos.z >> 4)));
    }
}
