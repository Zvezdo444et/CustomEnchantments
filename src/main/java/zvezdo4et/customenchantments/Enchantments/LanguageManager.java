package zvezdo4et.customenchantments.Enchantments;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Загрузка языков интерфейса из конфигов: язык выбирается ключом {@code language}
 * в config.yml, строки лежат в {@code lang/<язык>.yml} (en — запасной вариант).
 * Значения в файлах могут содержать §-коды цветов и плейсхолдеры вида {@code {name}}.
 */
public final class LanguageManager {
    private static JavaPlugin plugin;
    private static FileConfiguration messages;
    private static List<String> enchantNames;

    private LanguageManager() {
    }

    public static void init(JavaPlugin plugin) {
        LanguageManager.plugin = plugin;
        plugin.saveDefaultConfig();
        String lang = plugin.getConfig().getString("language", "en");
        String fileName = "lang/" + lang + ".yml";
        File file = new File(plugin.getDataFolder(), fileName);
        if (!file.exists()) {
            try {
                plugin.saveResource(fileName, false);
            } catch (IllegalArgumentException ex) {
                plugin.getLogger().warning("Language file not found: " + fileName + ", falling back to en");
            }
        }
        File enFile = new File(plugin.getDataFolder(), "lang/en.yml");
        messages = YamlConfiguration.loadConfiguration(file.exists() ? file : enFile);
        FileConfiguration bundledEn = loadBundled("en");
        if (bundledEn != null) {
            messages.setDefaults(bundledEn);
        }
        enchantNames = null;
    }

    private static FileConfiguration loadBundled(String lang) {
        if (plugin == null) return null;
        try (InputStream in = plugin.getResource("lang/" + lang + ".yml")) {
            if (in == null) return null;
            return YamlConfiguration.loadConfiguration(new InputStreamReader(in, StandardCharsets.UTF_8));
        } catch (IOException e) {
            return null;
        }
    }

    public static String get(String key) {
        return get(key, (String) null);
    }

    public static String get(String key, String fallback) {
        if (messages != null) {
            String value = messages.getString(key);
            if (value != null) return value;
        }
        return fallback != null ? fallback : key;
    }

    public static String get(String key, String... replacements) {
        String text = get(key, (String) null);
        if (replacements != null) {
            for (int i = 0; i + 1 < replacements.length; i += 2) {
                text = text.replace("{" + replacements[i] + "}", replacements[i + 1]);
            }
        }
        return text;
    }

    /**
     * Имена всех зачарований в нижнем регистре сразу на обоих языках —
     * для распознавания строк лора на предметах любого языка.
     */
    public static List<String> enchantNames() {
        if (enchantNames == null) {
            Set<String> names = new LinkedHashSet<>();
            for (FileConfiguration cfg : new FileConfiguration[]{messages, loadBundled("en"), loadBundled("ru")}) {
                if (cfg == null) continue;
                var section = cfg.getConfigurationSection("enchant");
                if (section == null) continue;
                for (String id : section.getKeys(false)) {
                    String name = section.getString(id + ".name");
                    if (name != null && !name.isEmpty()) {
                        names.add(name.toLowerCase());
                    }
                }
            }
            enchantNames = List.copyOf(names);
        }
        return enchantNames;
    }
}
