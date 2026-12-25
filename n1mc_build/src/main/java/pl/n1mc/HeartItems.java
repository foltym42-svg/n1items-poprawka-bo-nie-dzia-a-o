package pl.n1mc;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.List;

public final class HeartItems {
    private HeartItems() {}

    public static ItemStack normal() { return make(Material.RED_DYE, "&cZwykłe Serce"); }
    public static ItemStack hell() { return make(Material.BLACK_DYE, "&5Piekielne Serce"); }

    private static ItemStack make(Material m, String name) {
        ItemStack i = new ItemStack(m);
        ItemMeta meta = i.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', name));
        meta.setLore(List.of(ChatColor.GRAY + "Kliknij prawym przyciskiem, aby użyć."));
        i.setItemMeta(meta);
        return i;
    }

    public static boolean normal(ItemStack i) { return named(i, Material.RED_DYE, "&cZwykłe Serce"); }
    public static boolean hell(ItemStack i) { return named(i, Material.BLACK_DYE, "&5Piekielne Serce"); }

    private static boolean named(ItemStack i, Material m, String n) {
        return i != null && i.getType() == m && i.hasItemMeta() &&
                i.getItemMeta().hasDisplayName() &&
                i.getItemMeta().getDisplayName().equals(ChatColor.translateAlternateColorCodes('&', n));
    }
}
