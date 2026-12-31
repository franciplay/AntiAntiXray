package me.constantindev.antiantixray.Etc;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class ConfigHelper {

    private static File getConfigDir() {
        File dir = new File(Minecraft.getInstance().gameDirectory, ".aaxconfig");
        if (dir.exists() && !dir.isDirectory()) {
            dir.delete();
        }
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return dir;
    }

    private static String readOrCreate(String filename, String defaultValue) throws IOException {
        File file = new File(getConfigDir(), filename);
        if (!file.exists()) {
            Files.writeString(file.toPath(), defaultValue + "\n", StandardCharsets.UTF_8);
            return defaultValue;
        }
        return Files.readString(file.toPath(), StandardCharsets.UTF_8).trim();
    }

    private static void writeValue(String filename, String value) throws IOException {
        File file = new File(getConfigDir(), filename);
        Files.writeString(file.toPath(), value + "\n", StandardCharsets.UTF_8);
    }

    public static int getIntFromFile(String filename, int def) throws IOException {
        String raw = readOrCreate(filename, Integer.toString(def));
        try {
            return Integer.parseInt(raw);
        } catch (NumberFormatException e) {
            writeValue(filename, Integer.toString(def));
            return def;
        }
    }

    public static void setIntToFile(String filename, int val) throws IOException {
        writeValue(filename, Integer.toString(val));
    }

    public static long getLongFromFile(String filename, long def) throws IOException {
        String raw = readOrCreate(filename, Long.toString(def));
        try {
            return Long.parseLong(raw);
        } catch (NumberFormatException e) {
            writeValue(filename, Long.toString(def));
            return def;
        }
    }

    public static void setLongToFile(String filename, long val) throws IOException {
        writeValue(filename, Long.toString(val));
    }

    public static boolean getBooleanFromFile(String filename, boolean def) throws IOException {
        String raw = readOrCreate(filename, Boolean.toString(def));
        if (!"true".equalsIgnoreCase(raw) && !"false".equalsIgnoreCase(raw)) {
            writeValue(filename, Boolean.toString(def));
            return def;
        }
        return Boolean.parseBoolean(raw);
    }

    public static void setBooleanToFile(String filename, boolean val) throws IOException {
        writeValue(filename, Boolean.toString(val));
    }

    public static String getStringFromFile(String filename, String def) throws IOException {
        String raw = readOrCreate(filename, def);
        return raw.isEmpty() ? def : raw;
    }

    public static void setStringToFile(String filename, String val) throws IOException {
        writeValue(filename, val);
    }

    public static int getScanKBFromFile() throws IOException {
        return getIntFromFile("scankb.bin", InputConstants.KEY_G);
    }

    public static void setScanKBToFile(int kb) throws IOException {
        setIntToFile("scankb.bin", kb);
    }

    public static int getRemoveKBFromFile() throws IOException {
        return getIntFromFile("rmkb.bin", InputConstants.KEY_V);
    }

    public static void setRemoveKBToFile(int kb) throws IOException {
        setIntToFile("rmkb.bin", kb);
    }

    public static int getMenuKBFromFile() throws IOException {
        return getIntFromFile("menukb.bin", InputConstants.KEY_O);
    }

    public static void setMenuKBToFile(int kb) throws IOException {
        setIntToFile("menukb.bin", kb);
    }

    public static int getRadiusFromFile() throws IOException {
        return getIntFromFile("radius.bin", 5);
    }

    public static void setRadiusToFile(int rad) throws IOException {
        setIntToFile("radius.bin", rad);
    }

    public static long getDelayFromFile() throws IOException {
        return getLongFromFile("delay.bin", 10);
    }

    public static void setDelayToFile(long delay) throws IOException {
        setLongToFile("delay.bin", delay);
    }
}
