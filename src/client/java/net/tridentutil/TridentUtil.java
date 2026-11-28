package net.tridentutil;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;

/** Trạng thái + cấu hình của Trident Util (tương đương TridentUtilModule của Anubis). */
public final class TridentUtil {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("tridentutil.json");

    private static final class Data {
        boolean enabled = true;
        boolean noWater = true;
        float chargeScale = 0.0F; // 0 = nạp tối thiểu (1 tick), 1 = như vanilla
    }

    private static Data data = new Data();

    private TridentUtil() {}

    public static boolean enabled() { return data.enabled; }
    public static boolean noWater() { return data.noWater; }
    public static float chargeScale() { return data.chargeScale; }

    public static void setEnabled(boolean v) { data.enabled = v; save(); }
    public static void setNoWater(boolean v) { data.noWater = v; save(); }
    public static void setChargeScale(float v) { data.chargeScale = Math.max(0.0F, Math.min(1.0F, v)); save(); }

    public static boolean allowOutOfWater() {
        return data.enabled && data.noWater;
    }

    public static int minChargeTicks(int vanilla) {
        return data.enabled ? Math.max(1, Math.round(vanilla * data.chargeScale)) : vanilla;
    }

    public static void load() {
        if (!Files.exists(FILE)) {
            save();
            return;
        }
        try (Reader r = Files.newBufferedReader(FILE)) {
            Data loaded = GSON.fromJson(r, Data.class);
            if (loaded != null) {
                data = loaded;
                data.chargeScale = Math.max(0.0F, Math.min(1.0F, data.chargeScale));
            }
        } catch (Exception ignored) {
            data = new Data();
        }
    }

    private static void save() {
        try (Writer w = Files.newBufferedWriter(FILE)) {
            GSON.toJson(data, w);
        } catch (IOException ignored) {
        }
    }
}
