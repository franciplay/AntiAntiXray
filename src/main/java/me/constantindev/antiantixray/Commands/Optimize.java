package me.constantindev.antiantixray.Commands;

import me.constantindev.antiantixray.Etc.Config;
import me.constantindev.antiantixray.Etc.ConfigHelper;
import me.constantindev.antiantixray.Etc.ScanMode;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.io.IOException;

public class Optimize extends Base {
    public Optimize() {
        super("optimize", new String[]{"optimize", "o"}, "Optimizes for diamond, redstone, stone (Mode 1), or all ores (Mode 2/3)");
    }

    @Override
    public void run(String[] args) {
        if (Minecraft.getInstance().player == null) return;
        if (args.length < 2) {
            Minecraft.getInstance().player.sendSystemMessage(Component.literal("[AAX] Usage: :o <diamond|redstone|stone|mode1|mode2|all>"));
            return;
        }
        String target = args[1].toLowerCase();
        switch (target) {
            case "diamond" -> {
                Config.scanMode = ScanMode.FAKE_ORES;
                Config.scanAll = false;
                Config.checkblocks = new Block[]{Blocks.DIAMOND_ORE, Blocks.DEEPSLATE_DIAMOND_ORE};
                Minecraft.getInstance().player.sendSystemMessage(Component.literal("[AAX] Set optimization to diamond ores"));
            }
            case "redstone" -> {
                Config.scanMode = ScanMode.FAKE_ORES;
                Config.scanAll = false;
                Config.checkblocks = new Block[]{Blocks.REDSTONE_ORE, Blocks.DEEPSLATE_REDSTONE_ORE};
                Minecraft.getInstance().player.sendSystemMessage(Component.literal("[AAX] Set optimization to redstone ores"));
            }
            case "stone", "mode1" -> {
                Config.scanMode = ScanMode.HIDDEN_ORES;
                Config.scanAll = false;
                Minecraft.getInstance().player.sendSystemMessage(Component.literal("[AAX] Set mode to Hidden Ores (Mode 1)"));
            }
            case "mode2", "mode3" -> {
                Config.scanMode = ScanMode.FAKE_ORES;
                Config.scanAll = false;
                Minecraft.getInstance().player.sendSystemMessage(Component.literal("[AAX] Set mode to Fake Ores (Mode 2/3)"));
            }
            default -> {
                Config.scanMode = ScanMode.FAKE_ORES;
                Config.scanAll = false;
                Config.checkblocks = new Block[]{
                        Blocks.OBSIDIAN, Blocks.CLAY, Blocks.MOSSY_COBBLESTONE,
                        Blocks.DIAMOND_ORE, Blocks.REDSTONE_ORE, Blocks.IRON_ORE, Blocks.COAL_ORE, Blocks.LAPIS_ORE,
                        Blocks.GOLD_ORE, Blocks.EMERALD_ORE, Blocks.COPPER_ORE,
                        Blocks.DEEPSLATE_DIAMOND_ORE, Blocks.DEEPSLATE_REDSTONE_ORE, Blocks.DEEPSLATE_IRON_ORE,
                        Blocks.DEEPSLATE_COAL_ORE, Blocks.DEEPSLATE_LAPIS_ORE, Blocks.DEEPSLATE_GOLD_ORE,
                        Blocks.DEEPSLATE_EMERALD_ORE, Blocks.DEEPSLATE_COPPER_ORE,
                        Blocks.NETHER_GOLD_ORE, Blocks.NETHER_QUARTZ_ORE, Blocks.ANCIENT_DEBRIS,
                        Blocks.RAW_IRON_BLOCK, Blocks.RAW_COPPER_BLOCK
                };
                Minecraft.getInstance().player.sendSystemMessage(Component.literal("[AAX] Reset optimization to all ores (Mode 2/3)"));
            }
        }
        try {
            ConfigHelper.setStringToFile("scanMode.bin", Config.scanMode.name());
            ConfigHelper.setBooleanToFile("scanall.bin", Config.scanAll);
        } catch (IOException e) {
            e.printStackTrace();
        }
        super.run(args);
    }
}
