package pl.n1mc;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerInteractEvent;

public final class HeartListener implements Listener {
    private final N1MCPlugin plugin;
    private final HeartManager hearts;

    public HeartListener(N1MCPlugin plugin, HeartManager hearts) {
        this.plugin = plugin; this.hearts = hearts;
    }

    @EventHandler
    public void join(org.bukkit.event.player.PlayerJoinEvent e) {
        hearts.initialize(e.getPlayer());
    }

    @EventHandler
    public void interact(PlayerInteractEvent e) {
        if (!e.getAction().isRightClick()) return;
        Player p = e.getPlayer();
        var item = e.getItem();
        hearts.initialize(p);

        if (HeartItems.normal(item)) {
            if (hearts.normal(p) >= plugin.getConfig().getInt("max-normal-hearts",20)) {
                p.sendMessage(ChatColor.RED + "Masz już 20 zwykłych serc.");
                return;
            }
            hearts.addNormal(p, 1); item.setAmount(item.getAmount()-1); e.setCancelled(true);
            p.sendMessage(ChatColor.GREEN + "Otrzymałeś +1 zwykłe serce.");
        } else if (HeartItems.hell(item)) {
            if (hearts.hell(p) >= plugin.getConfig().getInt("max-hell-hearts",10)) {
                p.sendMessage(ChatColor.RED + "Masz już 10 piekielnych serc.");
                return;
            }
            hearts.addHell(p, 1); item.setAmount(item.getAmount()-1); e.setCancelled(true);
            p.sendMessage(ChatColor.GREEN + "Otrzymałeś +1 piekielne serce.");
        }
    }

    @EventHandler
    public void death(PlayerDeathEvent e) {
        Player victim = e.getEntity();
        hearts.initialize(victim);

        if (hearts.hell(victim) > 0) hearts.setHell(victim, hearts.hell(victim)-1);
        else if (hearts.normal(victim) > 1) hearts.setNormal(victim, hearts.normal(victim)-1);

        Player killer = victim.getKiller();
        if (killer != null && killer != victim) {
            hearts.initialize(killer);
            hearts.addNormal(killer, 1);
        }
    }
}
