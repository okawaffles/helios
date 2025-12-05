package zone.millie.helios;

import com.lunarclient.apollo.Apollo;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class EPlayerJoin implements Listener {
    static Helios plugin;

    public EPlayerJoin(Helios plg) {
        plugin = plg;
        Bukkit.getPluginManager().registerEvents(this, plg);
    }

    @EventHandler
    public static void onPlayerJoin(PlayerJoinEvent e) {
        Bukkit.getLogger().info("Player joining, checking for Lunar...");

        // we must schedule this 2 seconds (40 ticks) later because of weirdness
        Bukkit.getScheduler().runTaskLater(plugin, () -> {
            boolean runningLunarClient = Apollo.getPlayerManager().hasSupport(e.getPlayer().getUniqueId());
            Bukkit.getLogger().info(runningLunarClient ? "Yes, they are using Lunar" : "No, they are not using Lunar");

            if (runningLunarClient)
                e.getPlayer().kickPlayer(ChatColor.DARK_RED + "Whoops!\nLooks like you're using Lunar Client.\n \n" +
                        "Play in this state is not permitted.\nPlease use a client that does not provide unfair advantages, such as Fabulously Optimized or similar.\n" +
                        ChatColor.DARK_AQUA + "Prism Launcher + Fabulously Optimized is recommended, see " + ChatColor.GREEN + "https://wiki.download.fo/install-instructions\n \n" +
                        ChatColor.AQUA + "You are not banned, only simply blocked by Helios");
        }, 40L);
    }
}
