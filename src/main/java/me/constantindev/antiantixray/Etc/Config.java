package me.constantindev.antiantixray.Etc;

import me.constantindev.antiantixray.Commands.Manager;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.io.IOException;
import java.util.Set;

public class Config {
    public static int rad = 5;
    public static long delay = 10;
    public static int packetsPerTick = 4;
    public static boolean smartReach = true;
    public static ScanMode scanMode = ScanMode.FAKE_ORES;
    public static Manager cmdmanager = new Manager();
    public static boolean scanAll = false;
    public static boolean auto = false;
    public static int autoInterval = 4;
    public static int movethreshhold = 5;

    public static Block[] checkblocks = {
            Blocks.OBSIDIAN, Blocks.CLAY, Blocks.MOSSY_COBBLESTONE,
            Blocks.DIAMOND_ORE, Blocks.REDSTONE_ORE, Blocks.IRON_ORE, Blocks.COAL_ORE, Blocks.LAPIS_ORE,
            Blocks.GOLD_ORE, Blocks.EMERALD_ORE, Blocks.COPPER_ORE,
            Blocks.DEEPSLATE_DIAMOND_ORE, Blocks.DEEPSLATE_REDSTONE_ORE, Blocks.DEEPSLATE_IRON_ORE,
            Blocks.DEEPSLATE_COAL_ORE, Blocks.DEEPSLATE_LAPIS_ORE, Blocks.DEEPSLATE_GOLD_ORE,
            Blocks.DEEPSLATE_EMERALD_ORE, Blocks.DEEPSLATE_COPPER_ORE,
            Blocks.NETHER_GOLD_ORE, Blocks.NETHER_QUARTZ_ORE, Blocks.ANCIENT_DEBRIS,
            Blocks.RAW_IRON_BLOCK, Blocks.RAW_COPPER_BLOCK
    };

    public static final Set<Block> HIDDEN_ORE_HOSTS = Set.of(
            Blocks.STONE, Blocks.DEEPSLATE, Blocks.TUFF,
            Blocks.GRANITE, Blocks.DIORITE, Blocks.ANDESITE,
            Blocks.NETHERRACK, Blocks.BLACKSTONE, Blocks.BASALT,
            Blocks.END_STONE
    );

    public static int kcScan;
    public static int kcRemove;
    public static int kcMenu;

    static {
        try {
            kcScan = ConfigHelper.getScanKBFromFile();
            kcRemove = ConfigHelper.getRemoveKBFromFile();
            kcMenu = ConfigHelper.getMenuKBFromFile();
            rad = ConfigHelper.getRadiusFromFile();
            delay = ConfigHelper.getDelayFromFile();
            packetsPerTick = Math.max(1, ConfigHelper.getIntFromFile("packetsPerTick.bin", 4));
            smartReach = ConfigHelper.getBooleanFromFile("smartReach.bin", true);
            scanMode = ScanMode.fromString(ConfigHelper.getStringFromFile("scanMode.bin", ScanMode.FAKE_ORES.name()));
            auto = ConfigHelper.getBooleanFromFile("auto.bin", false);
            autoInterval = Math.max(1, ConfigHelper.getIntFromFile("autoInterval.bin", 4));
            scanAll = ConfigHelper.getBooleanFromFile("scanall.bin", false);
            if (scanAll && scanMode == ScanMode.FAKE_ORES) {
                scanMode = ScanMode.ALL;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
