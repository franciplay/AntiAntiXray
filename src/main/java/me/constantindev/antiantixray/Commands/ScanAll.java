package me.constantindev.antiantixray.Commands;

import me.constantindev.antiantixray.Etc.Config;
import me.constantindev.antiantixray.Etc.ConfigHelper;
import me.constantindev.antiantixray.Etc.ScanMode;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import java.io.IOException;

public class ScanAll extends Base {
    public ScanAll() {
        super("ScanAll", new String[]{"sall", "scanall", "sa"}, "Toggles scanning all blocks vs ores");
    }

    @Override
    public void run(String[] args) {
        Config.scanAll = !Config.scanAll;
        Config.scanMode = Config.scanAll ? ScanMode.ALL : ScanMode.FAKE_ORES;
        try {
            ConfigHelper.setBooleanToFile("scanall.bin", Config.scanAll);
            ConfigHelper.setStringToFile("scanMode.bin", Config.scanMode.name());
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (Minecraft.getInstance().player != null) {
            Minecraft.getInstance().player.sendSystemMessage(Component.literal("[AAX] Mode set to: " + Config.scanMode.label));
        }
        super.run(args);
    }
}
