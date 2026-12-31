package me.constantindev.antiantixray;

import me.constantindev.antiantixray.Etc.*;
import net.fabricmc.api.ClientModInitializer;

import java.util.ArrayList;
import java.util.List;

public class AntiAntiXray implements ClientModInitializer {
    public static KeyBind rvn = new KeyBind(Config.kcScan);
    public static KeyBind removeBlockBeta = new KeyBind(Config.kcRemove);
    public static KeyBind openMenu = new KeyBind(Config.kcMenu);
    public static List<RefreshingJob> jobs = new ArrayList<>();

    public static void revealNewBlocks(int rad, boolean useCache) {
        jobs.forEach(RefreshingJob::cancel);
        jobs.clear();
        Runner runner = new Runner(rad, useCache);
        if (!runner.getProgressBar().done) {
            jobs.add(new RefreshingJob(runner));
        }
    }

    @Override
    public void onInitializeClient() {
        Logger.info("Loading and initializing AAX 2.0...");
    }
}
