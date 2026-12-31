package me.constantindev.antiantixray.Commands;

import me.constantindev.antiantixray.Etc.Config;
import me.constantindev.antiantixray.Etc.ConfigHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public class SetDelay extends Base {
    public SetDelay() {
        super("SetDelay", new String[]{"setdelay", "sdelay", "delay", "d", "speed"}, "Sets packets sent per tick (1-64)");
    }

    @Override
    public void run(String[] args) {
        if (Minecraft.getInstance().player == null) return;
        if (args.length < 2) {
            Minecraft.getInstance().player.sendSystemMessage(Component.literal("[AAX] Please provide a number (packets/tick) as argument."));
            return;
        }
        int newSpeed;
        try {
            newSpeed = Math.max(1, Math.min(64, Integer.parseInt(args[1])));
        } catch (Exception ex) {
            Minecraft.getInstance().player.sendSystemMessage(Component.literal("[AAX] Please provide a VALID number as argument."));
            return;
        }
        Config.packetsPerTick = newSpeed;
        try {
            ConfigHelper.setIntToFile("packetsPerTick.bin", newSpeed);
        } catch (Exception e) {
            e.printStackTrace();
        }
        Minecraft.getInstance().player.sendSystemMessage(Component.literal("[AAX] Set speed to " + newSpeed + " packets/tick"));
        super.run(args);
    }
}
