package com.direwolf20.mininggadgets.client.particles;

import com.direwolf20.mininggadgets.api.RegHolder;
import com.direwolf20.mininggadgets.client.particles.laserparticle.LaserParticle;
import com.direwolf20.mininggadgets.client.particles.laserparticle.LaserParticleType;
import com.direwolf20.mininggadgets.client.particles.lightparticle.LightParticleType;
import com.direwolf20.mininggadgets.client.particles.playerparticle.PlayerParticleType;
import com.direwolf20.mininggadgets.common.MiningGadgets;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;

public class ModParticles {
    public static final RegHolder<LaserParticleType> LASERPARTICLE;
    public static final RegHolder<PlayerParticleType> PLAYERPARTICLE;
    public static final RegHolder<SimpleParticleType> LIGHT_PARTICLE;

    static {
        LASERPARTICLE = new RegHolder<>(
                Registry.register(BuiltInRegistries.PARTICLE_TYPE,
                        ResourceLocation.fromNamespaceAndPath(MiningGadgets.MOD_ID, "laserparticle"),
                        new LaserParticleType(false))
        );
        PLAYERPARTICLE = new RegHolder<>(
                Registry.register(BuiltInRegistries.PARTICLE_TYPE,
                        ResourceLocation.fromNamespaceAndPath(MiningGadgets.MOD_ID, "playerparticle"),
                        new PlayerParticleType(false))
        );
        LIGHT_PARTICLE = new RegHolder<>(
                Registry.register(BuiltInRegistries.PARTICLE_TYPE,
                        ResourceLocation.fromNamespaceAndPath(MiningGadgets.MOD_ID, "light_particle"),
                        new LightParticleType())
        );
    }

    /** Registers particle factories on the client side */
    public static void registerFactories() {
        ParticleFactoryRegistry.getInstance().register(LASERPARTICLE.get(), LaserParticle.FACTORY);
        ParticleFactoryRegistry.getInstance().register(PLAYERPARTICLE.get(), PlayerParticleType.FACTORY::new);
        ParticleFactoryRegistry.getInstance().register(LIGHT_PARTICLE.get(), LightParticleType.LightParticleFactory::new);
    }

    /** Called to trigger static initialization */
    public static void init() {
        // Static fields register on class load
    }
}
