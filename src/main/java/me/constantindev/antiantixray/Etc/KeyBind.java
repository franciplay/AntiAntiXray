package me.constantindev.antiantixray.Etc;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;

public class KeyBind {
    int kc;
    boolean flag3 = false;

    public KeyBind(int kc) {
        this.kc = kc;
    }

    public void setKeyCode(int kc) {
        this.kc = kc;
    }

    public boolean checkPressed() {
        if (Minecraft.getInstance().gui.screen() != null) return false;
        boolean flag2 = InputConstants.isKeyDown(kc);
        if (!flag2) {
            flag3 = false;
            return false;
        }
        if (flag3) {
            return false;
        }
        flag3 = true;
        return true;
    }
}
