package me.constantindev.antiantixray.Etc;

import me.constantindev.antiantixray.GUI.ProgressBar;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Tick-driven, main-thread block scanner for Paper/Spigot Anti-Xray (Engine Mode 1, 2, and 3).
 * Replaces the legacy background-thread scanner to stay thread-safe and anti-cheat friendly.
 */
public class Runner {
    private static final double MAX_REACH_SQR = 5.5 * 5.5;
    private static final long CACHE_TTL_MS = 15_000L;
    private static final Map<BlockPos, Long> RECENTLY_SCANNED = new ConcurrentHashMap<>();

    public boolean isRunning = true;
    private final Deque<BlockPos> queue = new ArrayDeque<>();
    private final ProgressBar pbar;

    public Runner(int rad, boolean useCache) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        ClientLevel level = mc.level;

        List<BlockPos> targets = new ArrayList<>();
        if (player != null && level != null) {
            long now = System.currentTimeMillis();
            if (!useCache) {
                RECENTLY_SCANNED.clear();
            } else {
                RECENTLY_SCANNED.entrySet().removeIf(e -> now - e.getValue() > CACHE_TTL_MS);
            }

            int effectiveRad = Config.smartReach ? Math.min(rad, 6) : rad;
            BlockPos center = player.blockPosition();
            Vec3 eyePos = player.getEyePosition();
            double maxDistSqr = Config.smartReach ? MAX_REACH_SQR : Double.MAX_VALUE;

            for (int cx = -effectiveRad; cx <= effectiveRad; cx++) {
                for (int cy = -effectiveRad; cy <= effectiveRad; cy++) {
                    for (int cz = -effectiveRad; cz <= effectiveRad; cz++) {
                        BlockPos pos = center.offset(cx, cy, cz);
                        double distSqr = eyePos.distanceToSqr(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5);
                        if (distSqr > maxDistSqr) continue;
                        if (useCache && RECENTLY_SCANNED.containsKey(pos)) continue;

                        BlockState state = level.getBlockState(pos);
                        if (state.isAir() || !state.getFluidState().isEmpty()) continue;

                        if (matchesMode(state.getBlock())) {
                            targets.add(pos);
                        }
                    }
                }
            }

            targets.sort(Comparator.comparingDouble(
                    pos -> eyePos.distanceToSqr(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5)
            ));
            queue.addAll(targets);
        }

        this.pbar = new ProgressBar(queue.size());
        if (queue.isEmpty()) {
            this.isRunning = false;
            this.pbar.done = true;
        }
        this.pbar.updateDisplay();
    }

    public ProgressBar getProgressBar() {
        return pbar;
    }

    private static boolean matchesMode(Block block) {
        if (Config.scanAll || Config.scanMode == ScanMode.ALL) {
            return true;
        }
        if (Config.scanMode == ScanMode.HIDDEN_ORES) {
            return Config.HIDDEN_ORE_HOSTS.contains(block);
        }
        for (Block check : Config.checkblocks) {
            if (block.equals(check)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Sends up to {@link Config#packetsPerTick} ABORT_DESTROY_BLOCK packets on the client thread.
     */
    public void tick() {
        if (!isRunning) {
            finish();
            return;
        }

        Minecraft mc = Minecraft.getInstance();
        ClientPacketListener conn = mc.getConnection();
        if (conn == null || mc.player == null || mc.level == null) {
            finish();
            return;
        }

        long now = System.currentTimeMillis();
        int sent = 0;
        int limit = Math.max(1, Config.packetsPerTick);

        while (sent < limit && !queue.isEmpty()) {
            BlockPos pos = queue.poll();
            if (pos == null) break;

            conn.send(new ServerboundPlayerActionPacket(
                    ServerboundPlayerActionPacket.Action.ABORT_DESTROY_BLOCK,
                    pos,
                    Direction.UP
            ));
            RECENTLY_SCANNED.put(pos, now);
            pbar.progress++;
            sent++;
        }

        if (queue.isEmpty()) {
            finish();
        } else {
            pbar.updateDisplay();
        }
    }

    public void finish() {
        isRunning = false;
        pbar.done = true;
        pbar.updateDisplay();
    }
}
