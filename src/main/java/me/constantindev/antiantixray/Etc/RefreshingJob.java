package me.constantindev.antiantixray.Etc;

import me.constantindev.antiantixray.GUI.ProgressBar;

public class RefreshingJob {
    public final ProgressBar progress;
    public final Runner refresher;

    public RefreshingJob(Runner refresher) {
        this.refresher = refresher;
        this.progress = refresher.getProgressBar();
    }

    public void tick() {
        refresher.tick();
    }

    public void cancel() {
        refresher.finish();
    }
}
