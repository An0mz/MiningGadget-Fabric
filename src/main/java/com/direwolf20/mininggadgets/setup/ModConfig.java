package com.direwolf20.mininggadgets.setup;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;

import java.util.function.Supplier;

public class ModConfig {

    public static final String CATEGORY_GENERAL = "general";
    public static final String CATEGORY_POWER = "power";
    public static final String SUBCATEGORY_MININGGADGET = "mining_gadget";
    public static final String SUBCATEGORY_UPGRADES = "upgrades";

    /** Wrapper to provide NeoForge-style .get() API for config values */
    public static class IntValue {
        private final Supplier<Integer> supplier;

        public IntValue(Supplier<Integer> supplier) {
            this.supplier = supplier;
        }

        public int get() {
            return supplier.get();
        }
    }

    // Config value accessors - maintain NeoForge API compatibility
    public static IntValue MININGGADGET_MAXPOWER = new IntValue(() -> getConfig().maxPower);
    public static IntValue MININGGADGET_BASECOST = new IntValue(() -> getConfig().baseCost);
    public static IntValue UPGRADECOST_SILKTOUCH = new IntValue(() -> getConfig().upgradeSilkCost);
    public static IntValue UPGRADECOST_MAGNET = new IntValue(() -> getConfig().upgradeMagnet);
    public static IntValue UPGRADECOST_VOID = new IntValue(() -> getConfig().upgradeVoid);
    public static IntValue UPGRADECOST_FORTUNE1 = new IntValue(() -> getConfig().upgradeFortune1);
    public static IntValue UPGRADECOST_FORTUNE2 = new IntValue(() -> getConfig().upgradeFortune2);
    public static IntValue UPGRADECOST_FORTUNE3 = new IntValue(() -> getConfig().upgradeFortune3);
    public static IntValue UPGRADECOST_EFFICIENCY1 = new IntValue(() -> getConfig().upgradeEfficiency1);
    public static IntValue UPGRADECOST_EFFICIENCY2 = new IntValue(() -> getConfig().upgradeEfficiency2);
    public static IntValue UPGRADECOST_EFFICIENCY3 = new IntValue(() -> getConfig().upgradeEfficiency3);
    public static IntValue UPGRADECOST_EFFICIENCY4 = new IntValue(() -> getConfig().upgradeEfficiency4);
    public static IntValue UPGRADECOST_EFFICIENCY5 = new IntValue(() -> getConfig().upgradeEfficiency5);
    public static IntValue UPGRADECOST_LIGHT = new IntValue(() -> getConfig().upgradeLight);
    public static IntValue UPGRADECOST_FREEZE = new IntValue(() -> getConfig().upgradeFreeze);
    public static IntValue UPGRADECOST_BATTERY1 = new IntValue(() -> getConfig().battery1);
    public static IntValue UPGRADECOST_BATTERY2 = new IntValue(() -> getConfig().battery2);
    public static IntValue UPGRADECOST_BATTERY3 = new IntValue(() -> getConfig().battery3);

    private static MiningGadgetsConfig getConfig() {
        return AutoConfig.getConfigHolder(MiningGadgetsConfig.class).getConfig();
    }

    public static void register() {
        AutoConfig.register(MiningGadgetsConfig.class, GsonConfigSerializer::new);
    }

    @Config(name = "mininggadgets")
    public static class MiningGadgetsConfig implements ConfigData {
        @ConfigEntry.Gui.Tooltip
        public int maxPower = 1000000;

        @ConfigEntry.Gui.Tooltip
        public int baseCost = 200;

        @ConfigEntry.Gui.Tooltip
        public int upgradeSilkCost = 100;

        @ConfigEntry.Gui.Tooltip
        public int upgradeMagnet = 25;

        @ConfigEntry.Gui.Tooltip
        public int upgradeVoid = 10;

        @ConfigEntry.Gui.Tooltip
        public int upgradeFortune1 = 30;

        @ConfigEntry.Gui.Tooltip
        public int upgradeFortune2 = 60;

        @ConfigEntry.Gui.Tooltip
        public int upgradeFortune3 = 100;

        @ConfigEntry.Gui.Tooltip
        public int upgradeEfficiency1 = 10;

        @ConfigEntry.Gui.Tooltip
        public int upgradeEfficiency2 = 20;

        @ConfigEntry.Gui.Tooltip
        public int upgradeEfficiency3 = 30;

        @ConfigEntry.Gui.Tooltip
        public int upgradeEfficiency4 = 40;

        @ConfigEntry.Gui.Tooltip
        public int upgradeEfficiency5 = 50;

        @ConfigEntry.Gui.Tooltip
        public int upgradeLight = 100;

        @ConfigEntry.Gui.Tooltip
        public int upgradeFreeze = 100;

        @ConfigEntry.Gui.Tooltip
        public int battery1 = 2000000;

        @ConfigEntry.Gui.Tooltip
        public int battery2 = 5000000;

        @ConfigEntry.Gui.Tooltip
        public int battery3 = 10000000;
    }
}
