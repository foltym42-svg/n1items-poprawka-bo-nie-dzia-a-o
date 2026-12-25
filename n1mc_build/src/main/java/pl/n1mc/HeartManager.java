package pl.n1mc;

import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;

public final class HeartManager {
    private final N1MCPlugin plugin;
    private final NamespacedKey normal, hell;

    public HeartManager(N1MCPlugin plugin) {
        this.plugin = plugin;
        normal = new NamespacedKey(plugin, "normal_hearts");
        hell = new NamespacedKey(plugin, "hell_hearts");
    }

    public int normal(Player p) {
        return p.getPersistentDataContainer().getOrDefault(normal, PersistentDataType.INTEGER,
                plugin.getConfig().getInt("start-normal-hearts", 10));
    }

    public int hell(Player p) {
        return p.getPersistentDataContainer().getOrDefault(hell, PersistentDataType.INTEGER, 0);
    }

    public void setNormal(Player p, int value) {
        int max = plugin.getConfig().getInt("max-normal-hearts", 20);
        value = Math.max(1, Math.min(max, value));
        p.getPersistentDataContainer().set(normal, PersistentDataType.INTEGER, value);
        updateHealth(p);
    }

    public void setHell(Player p, int value) {
        int max = plugin.getConfig().getInt("max-hell-hearts", 10);
        value = Math.max(0, Math.min(max, value));
        p.getPersistentDataContainer().set(hell, PersistentDataType.INTEGER, value);
    }

    public void addNormal(Player p, int n) { setNormal(p, normal(p) + n); }
    public void addHell(Player p, int n) { setHell(p, hell(p) + n); }

    public void initialize(Player p) {
        if (!p.getPersistentDataContainer().has(normal, PersistentDataType.INTEGER))
            p.getPersistentDataContainer().set(normal, PersistentDataType.INTEGER,
                    plugin.getConfig().getInt("start-normal-hearts", 10));
        if (!p.getPersistentDataContainer().has(hell, PersistentDataType.INTEGER))
            p.getPersistentDataContainer().set(hell, PersistentDataType.INTEGER, 0);
        updateHealth(p);
    }

    private void updateHealth(Player p) {
        var a = p.getAttribute(Attribute.MAX_HEALTH);
        if (a != null) {
            double hp = normal(p) * 2.0;
            a.setBaseValue(hp);
            if (p.getHealth() > hp) p.setHealth(hp);
        }
    }
}
