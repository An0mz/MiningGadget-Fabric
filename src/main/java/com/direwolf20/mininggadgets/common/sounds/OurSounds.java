package com.direwolf20.mininggadgets.common.sounds;

import com.direwolf20.mininggadgets.common.MiningGadgets;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

import java.util.function.Supplier;

public interface OurSounds {
    Supplier<SoundEvent> LASER_LOOP = register("mining_laser_loop");
    Supplier<SoundEvent> LASER_START = register("mining_laser_start1");
    Supplier<SoundEvent> LASER_END = register("mining_laser_end1");

    private static Supplier<SoundEvent> register(String name) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(MiningGadgets.MOD_ID, name);
        SoundEvent event = SoundEvent.createVariableRangeEvent(id);
        Registry.register(BuiltInRegistries.SOUND_EVENT, id, event);
        return () -> event;
    }

    /** Called to trigger static initialization */
    static void init() {
        // Class load triggers static field initialization
    }
}
