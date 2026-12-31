package me.constantindev.antiantixray.Etc;

public enum ScanMode {
    FAKE_ORES("Fake Ores (Mode 2/3)"),
    HIDDEN_ORES("Hidden Ores (Mode 1)"),
    ALL("All Blocks");

    public final String label;

    ScanMode(String label) {
        this.label = label;
    }

    public ScanMode next() {
        ScanMode[] vals = values();
        return vals[(this.ordinal() + 1) % vals.length];
    }

    public static ScanMode fromString(String value) {
        for (ScanMode mode : values()) {
            if (mode.name().equalsIgnoreCase(value)) {
                return mode;
            }
        }
        return FAKE_ORES;
    }
}
