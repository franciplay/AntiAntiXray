package me.constantindev.antiantixray.Mixins;

import me.constantindev.antiantixray.AntiAntiXray;
import me.constantindev.antiantixray.Etc.Config;
import me.constantindev.antiantixray.Etc.RefreshingJob;
import me.constantindev.antiantixray.GUI.ConfigScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Iterator;

@Mixin(LocalPlayer.class)
public class TickMixin {

    private int ticks;

    @Inject(method = "tick", at = @At("HEAD"))
    public void tick(CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;

        Iterator<RefreshingJob> it = AntiAntiXray.jobs.iterator();
        while (it.hasNext()) {
            RefreshingJob job = it.next();
            job.tick();
            if (job.progress.done) {
                it.remove();
            }
        }

        if (AntiAntiXray.openMenu.checkPressed()) {
            mc.gui.setScreen(new ConfigScreen());
        }

        if (AntiAntiXray.rvn.checkPressed()) {
            mc.player.sendOverlayMessage(Component.literal("Refreshing blocks (" + Config.scanMode.label + ")..."));
            AntiAntiXray.revealNewBlocks(Config.rad, false);
        }

        if (AntiAntiXray.removeBlockBeta.checkPressed() && mc.hitResult instanceof BlockHitResult blockHitResult) {
            BlockPos b2r = blockHitResult.getBlockPos();
            Block s = Block.byItem(mc.player.getMainHandItem().getItem());
            BlockState b = s != null ? s.defaultBlockState() : Blocks.AIR.defaultBlockState();
            for (int cx = -3; cx <= 3; cx++) {
                for (int cy = -3; cy <= 3; cy++) {
                    for (int cz = -3; cz <= 3; cz++) {
                        mc.level.setBlock(b2r.offset(cx, cy, cz), b, 3);
                    }
                }
            }
        }

        if (Config.auto) {
            ticks++;
            if (ticks >= Config.autoInterval * 20) {
                if (AntiAntiXray.jobs.isEmpty()) {
                    AntiAntiXray.revealNewBlocks(Config.rad, true);
                }
                ticks = 0;
            }
        } else {
            ticks = 0;
        }
    }
}
