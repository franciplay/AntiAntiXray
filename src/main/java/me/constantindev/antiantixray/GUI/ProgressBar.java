package me.constantindev.antiantixray.GUI;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.network.chat.Component;

public class ProgressBar {

    public boolean done = false;
    public int progress = 0;
    public int todo;
    private String lastText = "";

    private static final SystemToast.SystemToastId TOAST_ID = new SystemToast.SystemToastId(10000L);

    public ProgressBar(int totalBlocks) {
        this.todo = Math.max(1, totalBlocks);
    }

    private static double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    public void updateDisplay() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.gui == null) return;
        if (done) {
            SystemToast.forceHide(mc.gui.toastManager(), TOAST_ID);
        } else {
            double pct = Math.min(100.0, round(((double) progress / todo) * 100.0));
            String text = pct + "% (" + progress + "/" + todo + ")";
            if (!text.equals(lastText)) {
                lastText = text;
                SystemToast.addOrUpdate(
                        mc.gui.toastManager(),
                        TOAST_ID,
                        Component.literal("Refreshing blocks..."),
                        Component.literal(text)
                );
            }
        }
    }
}
