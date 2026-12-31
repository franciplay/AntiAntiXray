package me.constantindev.antiantixray.GUI;

import me.constantindev.antiantixray.Etc.Config;
import me.constantindev.antiantixray.Etc.ConfigHelper;
import me.constantindev.antiantixray.Etc.ScanMode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.io.IOException;

public class ConfigScreen extends Screen {

    private Button radiusBtn;
    private Button modeBtn;
    private Button smartReachBtn;
    private Button speedBtn;
    private Button autoBtn;
    private Button autoIntervalBtn;

    public ConfigScreen() {
        super(Component.literal("AntiAntiXray Configuration"));
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int cy = this.height / 2;

        this.addRenderableWidget(Button.builder(Component.literal("Radius -"), b -> {
            if (Config.rad > 1) {
                Config.rad--;
                updateButtons();
                saveConfig();
            }
        }).bounds(cx - 105, cy - 95, 65, 20).build());

        this.radiusBtn = this.addRenderableWidget(Button.builder(Component.literal(""), b -> {})
                .bounds(cx - 35, cy - 95, 70, 20).build());
        this.radiusBtn.active = false;

        this.addRenderableWidget(Button.builder(Component.literal("Radius +"), b -> {
            if (Config.rad < 32) {
                Config.rad++;
                updateButtons();
                saveConfig();
            }
        }).bounds(cx + 40, cy - 95, 65, 20).build());

        this.modeBtn = this.addRenderableWidget(Button.builder(Component.literal(""), b -> {
            Config.scanMode = Config.scanMode.next();
            Config.scanAll = (Config.scanMode == ScanMode.ALL);
            updateButtons();
            saveConfig();
        }).bounds(cx - 105, cy - 68, 210, 20).build());

        this.smartReachBtn = this.addRenderableWidget(Button.builder(Component.literal(""), b -> {
            Config.smartReach = !Config.smartReach;
            updateButtons();
            saveConfig();
        }).bounds(cx - 105, cy - 41, 210, 20).build());

        this.speedBtn = this.addRenderableWidget(Button.builder(Component.literal(""), b -> {
            Config.packetsPerTick = switch (Config.packetsPerTick) {
                case 1 -> 2;
                case 2 -> 4;
                case 4 -> 8;
                case 8 -> 16;
                case 16 -> 32;
                default -> 1;
            };
            updateButtons();
            saveConfig();
        }).bounds(cx - 105, cy - 14, 210, 20).build());

        this.autoBtn = this.addRenderableWidget(Button.builder(Component.literal(""), b -> {
            Config.auto = !Config.auto;
            updateButtons();
            saveConfig();
        }).bounds(cx - 105, cy + 13, 210, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("Interval -"), b -> {
            if (Config.autoInterval > 1) {
                Config.autoInterval--;
                updateButtons();
                saveConfig();
            }
        }).bounds(cx - 105, cy + 40, 65, 20).build());

        this.autoIntervalBtn = this.addRenderableWidget(Button.builder(Component.literal(""), b -> {})
                .bounds(cx - 35, cy + 40, 70, 20).build());
        this.autoIntervalBtn.active = false;

        this.addRenderableWidget(Button.builder(Component.literal("Interval +"), b -> {
            if (Config.autoInterval < 300) {
                Config.autoInterval++;
                updateButtons();
                saveConfig();
            }
        }).bounds(cx + 40, cy + 40, 65, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("Close"), b ->
                Minecraft.getInstance().gui.setScreen(null)
        ).bounds(cx - 105, cy + 72, 210, 20).build());

        updateButtons();
    }

    private void updateButtons() {
        this.radiusBtn.setMessage(Component.literal("Rad: " + Config.rad));
        this.modeBtn.setMessage(Component.literal("Mode: " + Config.scanMode.label));
        this.smartReachBtn.setMessage(Component.literal("Smart Reach (<=5.5b): " + (Config.smartReach ? "ON" : "OFF")));
        this.speedBtn.setMessage(Component.literal("Speed: " + Config.packetsPerTick + " pkt/tick"));
        this.autoBtn.setMessage(Component.literal("Continuous Scan (Auto): " + (Config.auto ? "ON" : "OFF")));
        this.autoIntervalBtn.setMessage(Component.literal("Int: " + Config.autoInterval + "s"));
    }

    private void saveConfig() {
        try {
            ConfigHelper.setRadiusToFile(Config.rad);
            ConfigHelper.setStringToFile("scanMode.bin", Config.scanMode.name());
            ConfigHelper.setBooleanToFile("smartReach.bin", Config.smartReach);
            ConfigHelper.setIntToFile("packetsPerTick.bin", Config.packetsPerTick);
            ConfigHelper.setBooleanToFile("auto.bin", Config.auto);
            ConfigHelper.setIntToFile("autoInterval.bin", Config.autoInterval);
            ConfigHelper.setBooleanToFile("scanall.bin", Config.scanAll);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
