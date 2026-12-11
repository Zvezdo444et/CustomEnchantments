package zvezdo4et.customenchantments.Commands;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zvezdo4et.customenchantments.Enchantments.*;
import zvezdo4et.customenchantments.ProcreatorEnchantments;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CustomEnchCommand implements CommandExecutor, TabCompleter {


    private static final Map<String, ProcreatorEnchantments> ENCHANT_MAP = new HashMap<>();

    static {

        ENCHANT_MAP.put("lightning", LightningEnchantment.INSTANCE);
        ENCHANT_MAP.put("archeology", ArchaeologyEnchantment.INSTANCE);
        ENCHANT_MAP.put("firespikes", FireSpikesEnchantment.INSTANCE);
        ENCHANT_MAP.put("withering", WitheringEnchantment.INSTANCE);
        ENCHANT_MAP.put("freezing", FreezingEnchantment.INSTANCE);
        ENCHANT_MAP.put("poisoning", PoisoningEnchantment.INSTANCE);
        ENCHANT_MAP.put("hasty", HastyEnchantment.INSTANCE);
        ENCHANT_MAP.put("lighttrail", LightTrailEnchantment.INSTANCE);
        ENCHANT_MAP.put("transfer", TransferEnchantment.INSTANCE);
        ENCHANT_MAP.put("curseifrit", CurseIfritEnchantment.INSTANCE);
        ENCHANT_MAP.put("premium", PremiumEnchantment.INSTANCE);
        ENCHANT_MAP.put("automelting", AutoMeltingEnchantment.INSTANCE);
        ENCHANT_MAP.put("bloodlust", BloodlustEnchantment.INSTANCE);
        ENCHANT_MAP.put("tilling", TillingEnchantment.INSTANCE);
        ENCHANT_MAP.put("gardening", GardeningEnchantment.INSTANCE);
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {

        if (!(sender instanceof Player player)) {
            return false;
        }

        if (args.length < 1) {
            player.sendMessage(LanguageManager.get("command.usage"));
            return false;
        }

        String enchantName = args[0].toLowerCase();
        ProcreatorEnchantments enchant = ENCHANT_MAP.get(enchantName);
        if (enchant == null) {
            player.sendMessage(LanguageManager.get("command.usage"));
            return false;
        }

        boolean levelRequired = enchant.getMaxLevel() > 1;
        int level = 1;
        if (args.length < 2 && levelRequired) {
            player.sendMessage(LanguageManager.get("command.usage"));
            return false;
        }
        if (args.length >= 2) {
            try {
                level = Integer.parseInt(args[1]);
            } catch (NumberFormatException e) {
                player.sendMessage(LanguageManager.get("command.bad-level"));
                return false;
            }
        }
        if (level > enchant.getMaxLevel() && levelRequired) {
            player.sendMessage(LanguageManager.get("command.max-level", "max", String.valueOf(enchant.getMaxLevel())));
            return false;
        }

        ItemStack item = player.getInventory().getItemInMainHand();
        if (item.getType() == Material.AIR) {
            player.sendMessage(LanguageManager.get("command.hold-item"));
            return false;
        }

        ItemMeta meta = item.getItemMeta();

        if (level == 0) {
            if (enchant instanceof PremiumEnchantment) {
                player.sendMessage(LanguageManager.get("command.cannot-remove"));
                return true;
            }
            removeEnch(meta, enchant, item, enchantName, player);
            return true;
        }
        if (!enchant.canEnchantItem(item)) {
            player.sendMessage(LanguageManager.get("command.cannot-enchant", "name", enchant.getCustomName()));
            return false;
        }

        int appliedLevel = levelRequired ? level : 1;
        meta.addEnchant(enchant, appliedLevel, true);
        updateItemLore(meta, enchant, appliedLevel, enchantName);
        item.setItemMeta(meta);

        String levelText = levelRequired ? " " + level : "";
        String key = enchant instanceof CurseIfritEnchantment ? "command.applied-curse" : "command.applied";
        player.sendMessage(LanguageManager.get(key, "name", enchant.getCustomName(), "level", levelText));
        return true;
    }

    private void removeEnch(ItemMeta meta, ProcreatorEnchantments enchantment, ItemStack item, String enchantName, Player player) {
        if (!meta.hasEnchant(enchantment)) {
            player.sendMessage(LanguageManager.get("command.nothing-to-remove"));
            return;
        }
        meta.removeEnchant(enchantment);
        updateItemLore(meta, enchantment, 0, enchantName);
        item.setItemMeta(meta);
        player.sendMessage(LanguageManager.get("command.removed", "name", enchantment.getCustomName()));
    }

    private void updateItemLore(ItemMeta meta, ProcreatorEnchantments enchantment, int level, String enchantName) {
        List<Component> lore = meta.lore();
        if (lore == null) {
            lore = new ArrayList<>();
        }



        lore.removeIf(component ->
                component.toString().contains(enchantment.getCustomName()) ||
                        component.toString().contains(enchantName)

        );
        if (level == 0) {
            meta.lore(lore.isEmpty() ? null : lore);
            return;
        }
        Component displayName = enchantment.displayName(level);
        lore.add(0, displayName);

        meta.lore(lore);
    }


    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {

        List<String> tab = new ArrayList<>();

        if (strings.length == 1) {
            if (commandSender instanceof Player player) {
                ItemStack itemInHand = player.getInventory().getItemInMainHand();

                String typeName = itemInHand.getType().toString();

                if (typeName.endsWith("_CHESTPLATE")) {
                    tab.add("firespikes");
                    tab.add("curseifrit");
                } else if (typeName.endsWith("_AXE")) {
                    tab.add("lightning");
                    tab.add("poisoning");
                    tab.add("hasty");
                    tab.add("lighttrail");
                    tab.add("automelting");
                    tab.add("bloodlust");
                    tab.add("transfer");
                } else if (typeName.endsWith("_SHOVEL")) {
                    tab.add("archeology");
                    tab.add("automelting");
                } else if (typeName.endsWith("_PICKAXE")) {
                    tab.add("archeology");
                    tab.add("hasty");
                    tab.add("premium");
                    tab.add("automelting");
                } else if (typeName.endsWith("_SWORD")) {
                    tab.add("freezing");
                    tab.add("withering");
                    tab.add("poisoning");
                    tab.add("lighttrail");
                    tab.add("premium");
                    tab.add("bloodlust");
                } else if (typeName.endsWith("_HOE")) {
                    tab.add("tilling");
                    tab.add("gardening");
                    tab.add("transfer");
                }

            }
        } else if (strings.length == 2) {
            String enchantName = strings[0].toLowerCase();
            switch (enchantName) {
                case "freezing", "poisoning", "hasty":
                    for (int i = 1; i <= 2; i++) {
                        tab.add(String.valueOf(i));
                    }
                    break;
                case "archeology", "premium", "tilling", "gardening":
                    for (int i = 1; i <= 3; i++) {
                        tab.add(String.valueOf(i));
                    }
                    break;
                case "firespikes", "withering", "bloodlust":
                    for (int i = 1; i <= 4; i++) {
                        tab.add(String.valueOf(i));
                    }
                    break;
                case "lightning":
                    for (int i = 1; i <= 5; i++) {
                        tab.add(String.valueOf(i));
                    }
                    break;
            }
        }

        return tab;
    }
}
