package pl.n1mc;

import org.bukkit.plugin.java.JavaPlugin;

public final class N1MCPlugin extends JavaPlugin {
    private HeartManager hearts;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        hearts = new HeartManager(this);
        getServer().getPluginManager().registerEvents(new HeartListener(this, hearts), this);

        N1HeartsCommand cmd = new N1HeartsCommand(this, hearts);
        getCommand("n1hearts").setExecutor(cmd);
        getCommand("n1hearts").setTabCompleter(cmd);
        getCommand("wyplacserce").setExecutor(new WithdrawCommand(this, hearts));

        getLogger().info("n1mc.pl - system serc wlaczony.");
    }
}
