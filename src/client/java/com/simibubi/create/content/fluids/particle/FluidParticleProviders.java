package com.simibubi.create.content.fluids.particle;

import com.simibubi.create.AllParticleTypes;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;

/** Actual native providers for all three original fluid particle identities. */
public final class FluidParticleProviders {
    private static boolean registered;

    public static synchronized void register() {
        if (registered) return;
        registered = true;
        var registry = ParticleProviderRegistry.getInstance();
        // 26.4 refuses one provider instance under two keys, so every key gets its own object.
        for (var type :
            java.util.List.of(
                AllParticleTypes.FLUID_PARTICLE,
                AllParticleTypes.BASIN_FLUID,
                AllParticleTypes.FLUID_DRIP))
            registry.register(
                type,
                new net.minecraft.client.particle.ParticleProvider<FluidParticleData>() {
                    @Override
                    public net.minecraft.client.particle.Particle createParticle(
                        FluidParticleData data,
                        net.minecraft.client.multiplayer.ClientLevel world,
                        double x,
                        double y,
                        double z,
                        double vx,
                        double vy,
                        double vz,
                        net.minecraft.util.RandomSource random) {
                        return FluidStackParticle.create(
                            data.getType(), world, data.getFluid(), x, y, z, vx, vy, vz);
                    }
                });
    }

    private FluidParticleProviders() {}
}
