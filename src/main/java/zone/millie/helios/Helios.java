package zone.millie.helios;

import org.bukkit.plugin.java.JavaPlugin;

public final class Helios extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        new EPlayerJoin(this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
