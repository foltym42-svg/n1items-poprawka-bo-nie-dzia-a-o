package pl.n1mc;

import org.bukkit.ChatColor;
import org.bukkit.command.*;
import org.bukkit.entity.Player;

public final class WithdrawCommand implements CommandExecutor {
    private final N1MCPlugin plugin; private final HeartManager hearts;
    public WithdrawCommand(N1MCPlugin p, HeartManager h){plugin=p;hearts=h;}

    public boolean onCommand(CommandSender s, Command c, String l, String[] a) {
        if(!(s instanceof Player p)){s.sendMessage("Tylko gracz.");return true;}
        if(a.length!=1){p.sendMessage(ChatColor.YELLOW+"/wyplacserce <ilość>");return true;}
        int amount;
        try { amount=Integer.parseInt(a[0]); } catch(Exception ex){p.sendMessage(ChatColor.RED+"Podaj liczbę.");return true;}
        if(amount<=0){p.sendMessage(ChatColor.RED+"Liczba musi być większa od 0.");return true;}

        hearts.initialize(p);
        int normal=hearts.normal(p), hell=hearts.hell(p);
        int max=normal-10+hell;
        if(amount>max){p.sendMessage(ChatColor.RED+"Musisz zachować co najmniej 10 zwykłych serc.");return true;}

        int h=Math.min(amount,hell), n=amount-h;
        hearts.setHell(p,hell-h); hearts.setNormal(p,normal-n);
        give(p,HeartItems.hell(),h); give(p,HeartItems.normal(),n);
        p.sendMessage(ChatColor.GREEN+"Wypłacono "+amount+" serc.");
        return true;
    }

    private void give(Player p, org.bukkit.inventory.ItemStack item, int count){
        if(count<=0)return;
        while(count>0){int x=Math.min(64,count); var i=item.clone();i.setAmount(x);p.getInventory().addItem(i);count-=x;}
    }
}
