package ru.modhider.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.Set;

public final class ModHiderConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("modhider.json");
    private static Data data = new Data();

    private ModHiderConfig() {}

    public static void load() {
        try {
            if (Files.exists(FILE)) {
                Data loaded = GSON.fromJson(Files.readString(FILE), Data.class);
                if (loaded != null) data = loaded;
            }
        } catch (Exception e) {
            System.err.println("[ModHider] Could not load config: " + e.getMessage());
        }
        if (data.hiddenModIds == null) data.hiddenModIds = new LinkedHashSet<>();
    }

    public static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(data));
        } catch (IOException e) {
            System.err.println("[ModHider] Could not save config: " + e.getMessage());
        }
    }

    public static boolean isEnabled() { return data.enabled; }
    public static void setEnabled(boolean enabled) { data.enabled = enabled; save(); }
    public static Set<String> getHiddenModIds() { return data.hiddenModIds; }
    public static boolean isHidden(String id) {
        return data.enabled && (data.hiddenModIds.contains(id) || id.equals("modhider"));
    }
    public static void toggleMod(String id) {
        if (!data.hiddenModIds.add(id)) data.hiddenModIds.remove(id);
    }

    private static final class Data {
        boolean enabled = false;
        Set<String> hiddenModIds = new LinkedHashSet<>();
    }
}
