package pl.n1mc;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.*;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import java.util.List;

public final class N1HeartsCommand implements TabExecutor {
    private final N1MCPlugin plugin; private final HeartManager hearts;
    public N1HeartsCommand(N1MCPlugin p, HeartManager h) { plugin=p; hearts=h; }

    public boolean onCommand(CommandSender s, Command c, String l, String[] a) {
        if (!s.hasPermission("n1mc.hearts")) { s.sendMessage(ChatColor.RED+"Brak uprawnień."); return true; }
        if (a.length != 3 || !a[0].equalsIgnoreCase("give")) {
            s.sendMessage(ChatColor.YELLOW+"/n1hearts give <serce|piekielne_serce> <nick>"); return true;
        }
        Player p=Bukkit.getPlayerExact(a[2]);
        if(p==null){s.sendMessage(ChatColor.RED+"Gracz nie jest online.");return true;}
        ItemStack item;
        if(a[1].equalsIgnoreCase("serce")) item=HeartItems.normal();
        else if(a[1].equalsIgnoreCase("piekielne_serce")) item=HeartItems.hell();
        else {s.sendMessage(ChatColor.RED+"Nieprawidłowe serce.");return true;}
        p.getInventory().addItem(item);
        s.sendMessage(ChatColor.GREEN+"Dano serce graczowi "+p.getName()+".");
        return true;
    }

    public List<String> onTabComplete(CommandSender s, Command c, String l, String[] a) {
        if(a.length==1) return List.of("give");
        if(a.length==2) return List.of("serce","piekielne_serce");
        if(a.length==3) return Bukkit.getOnlinePlayers().stream().map(Player::getName).toList();
        return List.of();
    }
}
