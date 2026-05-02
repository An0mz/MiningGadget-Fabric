package com.direwolf20.mininggadgets.setup;

import com.direwolf20.mininggadgets.api.RegHolder;
import com.direwolf20.mininggadgets.client.particles.ModParticles;
import com.direwolf20.mininggadgets.common.MiningGadgets;
import com.direwolf20.mininggadgets.common.blocks.MinersLight;
import com.direwolf20.mininggadgets.common.blocks.ModificationTable;
import com.direwolf20.mininggadgets.common.blocks.RenderBlock;
import com.direwolf20.mininggadgets.common.containers.FilterContainer;
import com.direwolf20.mininggadgets.common.containers.ModificationTableContainer;
import com.direwolf20.mininggadgets.common.items.MiningGadget;
import com.direwolf20.mininggadgets.common.items.UpgradeCard;
import com.direwolf20.mininggadgets.common.items.upgrade.Upgrade;
import com.direwolf20.mininggadgets.common.sounds.OurSounds;
import com.direwolf20.mininggadgets.common.tiles.ModificationTableTileEntity;
import com.direwolf20.mininggadgets.common.tiles.RenderBlockTileEntity;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class Registration {
    public static final Item.Properties ITEM_GROUP = new Item.Properties();

    // Track all items and upgrade items for creative tab
    public static final List<Supplier<Item>> ALL_ITEMS = new ArrayList<>();
    public static final List<Supplier<Item>> ALL_UPGRADE_ITEMS = new ArrayList<>();

    private static <T extends Block> RegHolder<T> registerBlock(String name, T block) {
        Registry.register(BuiltInRegistries.BLOCK, ResourceLocation.fromNamespaceAndPath(MiningGadgets.MOD_ID, name), block);
        return new RegHolder<>(block);
    }

    private static <T extends Item> RegHolder<T> registerItem(String name, T item, List<Supplier<Item>> list) {
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(MiningGadgets.MOD_ID, name), item);
        @SuppressWarnings("unchecked")
        Supplier<Item> supplier = () -> item;
        list.add(supplier);
        return new RegHolder<>(item);
    }

    private static <T extends Item> RegHolder<T> registerItem(String name, T item) {
        return registerItem(name, item, ALL_ITEMS);
    }

    private static <T extends Item> RegHolder<T> registerUpgrade(String name, T item) {
        return registerItem(name, item, ALL_UPGRADE_ITEMS);
    }

    // ---- Blocks ----
    public static final RegHolder<RenderBlock> RENDER_BLOCK = registerBlock("renderblock", new RenderBlock());
    public static final RegHolder<MinersLight> MINERS_LIGHT = registerBlock("minerslight", new MinersLight());
    public static final RegHolder<ModificationTable> MODIFICATION_TABLE = registerBlock("modificationtable", new ModificationTable());

    // ---- Block Entity Types ----
    public static final RegHolder<BlockEntityType<RenderBlockTileEntity>> RENDERBLOCK_TILE = new RegHolder<>(
            Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE,
                    ResourceLocation.fromNamespaceAndPath(MiningGadgets.MOD_ID, "renderblock"),
                    BlockEntityType.Builder.of(RenderBlockTileEntity::new, RENDER_BLOCK.get()).build(null))
    );
    public static final RegHolder<BlockEntityType<ModificationTableTileEntity>> MODIFICATIONTABLE_TILE = new RegHolder<>(
            Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE,
                    ResourceLocation.fromNamespaceAndPath(MiningGadgets.MOD_ID, "modificationtable"),
                    BlockEntityType.Builder.of(ModificationTableTileEntity::new, MODIFICATION_TABLE.get()).build(null))
    );

    // ---- Items ----
    public static final RegHolder<MiningGadget> MININGGADGET_SIMPLE = registerItem("mininggadget_simple", new MiningGadget());
    public static final RegHolder<MiningGadget> MININGGADGET_FANCY = registerItem("mininggadget_fancy", new MiningGadget());
    public static final RegHolder<MiningGadget> MININGGADGET = registerItem("mininggadget", new MiningGadget());

    // Block items
    public static final RegHolder<BlockItem> MODIFICATION_TABLE_ITEM = registerItem("modificationtable", new BlockItem(MODIFICATION_TABLE.get(), ITEM_GROUP));
    public static final RegHolder<BlockItem> MINERS_LIGHT_ITEM = registerItem("minerslight", new BlockItem(MINERS_LIGHT.get(), ITEM_GROUP.stacksTo(1)));

    // ---- Upgrade items ----
    public static final RegHolder<UpgradeCard> UPGRADE_EMPTY = registerUpgrade("upgrade_empty", new UpgradeCard(Upgrade.EMPTY, 64));
    public static final RegHolder<UpgradeCard> SILK = registerUpgrade("upgrade_silk", new UpgradeCard(Upgrade.SILK));
    public static final RegHolder<UpgradeCard> VOID_JUNK = registerUpgrade("upgrade_void_junk", new UpgradeCard(Upgrade.VOID_JUNK));
    public static final RegHolder<UpgradeCard> MAGNET = registerUpgrade("upgrade_magnet", new UpgradeCard(Upgrade.MAGNET));
    public static final RegHolder<UpgradeCard> SIZE_1 = registerUpgrade("upgrade_size_1", new UpgradeCard(Upgrade.SIZE_1));
    public static final RegHolder<UpgradeCard> SIZE_2 = registerUpgrade("upgrade_size_2", new UpgradeCard(Upgrade.SIZE_2));
    public static final RegHolder<UpgradeCard> SIZE_3 = registerUpgrade("upgrade_size_3", new UpgradeCard(Upgrade.SIZE_3));
    public static final RegHolder<UpgradeCard> LIGHT_PLACER = registerUpgrade("upgrade_light_placer", new UpgradeCard(Upgrade.LIGHT_PLACER));
    public static final RegHolder<UpgradeCard> FREEZING = registerUpgrade("upgrade_freezing", new UpgradeCard(Upgrade.FREEZING));
    public static final RegHolder<UpgradeCard> FORTUNE_1 = registerUpgrade("upgrade_fortune_1", new UpgradeCard(Upgrade.FORTUNE_1));
    public static final RegHolder<UpgradeCard> FORTUNE_2 = registerUpgrade("upgrade_fortune_2", new UpgradeCard(Upgrade.FORTUNE_2));
    public static final RegHolder<UpgradeCard> FORTUNE_3 = registerUpgrade("upgrade_fortune_3", new UpgradeCard(Upgrade.FORTUNE_3));
    public static final RegHolder<UpgradeCard> RANGE_1 = registerUpgrade("upgrade_range_1", new UpgradeCard(Upgrade.RANGE_1));
    public static final RegHolder<UpgradeCard> RANGE_2 = registerUpgrade("upgrade_range_2", new UpgradeCard(Upgrade.RANGE_2));
    public static final RegHolder<UpgradeCard> RANGE_3 = registerUpgrade("upgrade_range_3", new UpgradeCard(Upgrade.RANGE_3));
    public static final RegHolder<UpgradeCard> BATTERY_1 = registerUpgrade("upgrade_battery_1", new UpgradeCard(Upgrade.BATTERY_1));
    public static final RegHolder<UpgradeCard> BATTERY_2 = registerUpgrade("upgrade_battery_2", new UpgradeCard(Upgrade.BATTERY_2));
    public static final RegHolder<UpgradeCard> BATTERY_3 = registerUpgrade("upgrade_battery_3", new UpgradeCard(Upgrade.BATTERY_3));
    public static final RegHolder<UpgradeCard> BATTERY_CREATIVE = registerUpgrade("upgrade_battery_creative", new UpgradeCard(Upgrade.BATTERY_CREATIVE));
    public static final RegHolder<UpgradeCard> EFFICIENCY_1 = registerUpgrade("upgrade_efficiency_1", new UpgradeCard(Upgrade.EFFICIENCY_1));
    public static final RegHolder<UpgradeCard> EFFICIENCY_2 = registerUpgrade("upgrade_efficiency_2", new UpgradeCard(Upgrade.EFFICIENCY_2));
    public static final RegHolder<UpgradeCard> EFFICIENCY_3 = registerUpgrade("upgrade_efficiency_3", new UpgradeCard(Upgrade.EFFICIENCY_3));
    public static final RegHolder<UpgradeCard> EFFICIENCY_4 = registerUpgrade("upgrade_efficiency_4", new UpgradeCard(Upgrade.EFFICIENCY_4));
    public static final RegHolder<UpgradeCard> EFFICIENCY_5 = registerUpgrade("upgrade_efficiency_5", new UpgradeCard(Upgrade.EFFICIENCY_5));

    // ---- Screen Handler Types (Containers) ----
    public static final RegHolder<MenuType<ModificationTableContainer>> MODIFICATIONTABLE_CONTAINER = new RegHolder<>(
            Registry.register(BuiltInRegistries.MENU,
                    ResourceLocation.fromNamespaceAndPath(MiningGadgets.MOD_ID, "modificationtable"),
                    new ExtendedScreenHandlerType<>(ModificationTableContainer::new, ModificationTableContainer.EXTRA_DATA_CODEC))
    );
    public static final RegHolder<MenuType<FilterContainer>> FILTER_CONTAINER = new RegHolder<>(
            Registry.register(BuiltInRegistries.MENU,
                    ResourceLocation.fromNamespaceAndPath(MiningGadgets.MOD_ID, "filter_container"),
                    new ExtendedScreenHandlerType<>(FilterContainer::new, FilterContainer.EXTRA_DATA_CODEC))
    );

    /**
     * Called during mod init to trigger class loading and registration of all static fields.
     * Also triggers sounds, particles, and data components.
     */
    public static void init() {
        // Force class initialization of this class to register everything
        OurSounds.init();
        ModParticles.init();
        MGDataComponents.init();
    }
}
