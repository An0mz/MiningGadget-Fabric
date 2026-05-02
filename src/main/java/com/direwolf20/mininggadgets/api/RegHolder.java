package com.direwolf20.mininggadgets.api;

import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

/**
 * Simple registry holder that wraps a registered object and provides
 * a Supplier interface to maintain API compatibility with NeoForge's DeferredHolder.
 */
public class RegHolder<T> implements Supplier<T>, DataComponentType<T> {
    private final T value;

    public RegHolder(T value) {
        this.value = value;
    }

    @Override
    public T get() {
        return value;
    }

    @Override
    public @Nullable Codec<T> codec() {
        return null;
    }

    @Override
    public StreamCodec<? super RegistryFriendlyByteBuf, T> streamCodec() {
        return null;
    }
}

