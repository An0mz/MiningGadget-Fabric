package com.direwolf20.mininggadgets.setup;

import com.direwolf20.mininggadgets.api.RegHolder;
import com.direwolf20.mininggadgets.common.MiningGadgets;
import com.direwolf20.mininggadgets.common.containers.handlers.DireItemContainerContents;
import com.direwolf20.mininggadgets.common.util.CodecHelpers;
import com.mojang.serialization.Codec;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

public class MGDataComponents {

    private static <T> RegHolder<DataComponentType<T>> register(String name, Codec<T> codec,
                                                                StreamCodec<? super RegistryFriendlyByteBuf, T> streamCodec) {
        DataComponentType<T> type = streamCodec == null
                ? DataComponentType.<T>builder().persistent(codec).build()
                : DataComponentType.<T>builder().persistent(codec).networkSynchronized(streamCodec).build();
        Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE,
                ResourceLocation.fromNamespaceAndPath(MiningGadgets.MOD_ID, name), type);
        return new RegHolder<>(type);
    }

    private static <T> RegHolder<DataComponentType<T>> register(String name, Codec<T> codec) {
        return register(name, codec, null);
    }

    public static final RegHolder<DataComponentType<DireItemContainerContents>> ITEMSTACK_HANDLER =
            register("itemstack_handler", DireItemContainerContents.CODEC, DireItemContainerContents.STREAM_CODEC);


    public static final RegHolder<DataComponentType<List<CodecHelpers.UpgradeData>>> UPGRADE_DATA =
            register("upgrade_data",
                    CodecHelpers.UpgradeData.LIST_CODEC,
                    CodecHelpers.UpgradeData.STREAM_CODEC.apply(ByteBufCodecs.list()));

    public static final RegHolder<DataComponentType<CodecHelpers.LaserColor>> LASER_COLOR =
            register("laser_color", CodecHelpers.LaserColor.CODEC, CodecHelpers.LaserColor.STREAM_CODEC);

    public static final RegHolder<DataComponentType<Byte>> BREAK_TYPE =
            register("break_type", Codec.BYTE, ByteBufCodecs.BYTE);

    public static final RegHolder<DataComponentType<Integer>> SPEED =
            register("speed", Codec.INT, ByteBufCodecs.VAR_INT);

    public static final RegHolder<DataComponentType<Integer>> RANGE =
            register("range", Codec.INT, ByteBufCodecs.VAR_INT);

    public static final RegHolder<DataComponentType<Integer>> BEAM_RANGE =
            register("beam_range", Codec.INT, ByteBufCodecs.VAR_INT);

    public static final RegHolder<DataComponentType<Integer>> MAX_BEAM_RANGE =
            register("max_beam_range", Codec.INT, ByteBufCodecs.VAR_INT);

    public static final RegHolder<DataComponentType<Integer>> MAX_MINING_RANGE =
            register("max_mining_range", Codec.INT, ByteBufCodecs.VAR_INT);

    public static final RegHolder<DataComponentType<Boolean>> WHITELIST =
            register("whitelist", Codec.BOOL, ByteBufCodecs.BOOL);

    public static final RegHolder<DataComponentType<Boolean>> CAN_MINE =
            register("can_mine", Codec.BOOL, ByteBufCodecs.BOOL);

    public static final RegHolder<DataComponentType<Boolean>> PRECISION_MODE =
            register("precision_mode", Codec.BOOL, ByteBufCodecs.BOOL);

    public static final RegHolder<DataComponentType<Byte>> SIZE_MODE =
            register("size_mode", Codec.BYTE, ByteBufCodecs.BYTE);

    public static final RegHolder<DataComponentType<Float>> VOLUME =
            register("volume", Codec.FLOAT, ByteBufCodecs.FLOAT);

    public static final RegHolder<DataComponentType<Integer>> FREEZE_DELAY =
            register("freeze_delay", Codec.INT, ByteBufCodecs.VAR_INT);

    public static final RegHolder<DataComponentType<Integer>> BATTERY_TIER =
            register("battery_tier", Codec.INT, ByteBufCodecs.VAR_INT);

    /** Called to trigger static initialization via Registration.init() */
    public static void init() {
        // static fields are registered on class load
    }
}
