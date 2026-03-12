package me.gorkem.tpahere;

import org.bukkit.Bukkit;
import org.bukkit.command.*;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import net.md_5.bungee.api.chat.*;

import java.util.*;

public class TPAHere extends JavaPlugin {

    HashMap<UUID, UUID> requests = new HashMap<>();

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

        if(!(sender instanceof Player)) return true;
        Player p = (Player) sender;

        if(cmd.getName().equalsIgnoreCase("tpahere")){

            Player target = Bukkit.getPlayer(args[0]);

            if(target == null){
                p.sendMessage("Player offline.");
                return true;
            }

            requests.put(target.getUniqueId(), p.getUniqueId());

            TextComponent accept = new TextComponent("§a[ACCEPT]");
            accept.setClickEvent(new ClickEvent(
                    ClickEvent.Action.RUN_COMMAND,"/tpaccept"));

            TextComponent deny = new TextComponent(" §c[DENY]");
            deny.setClickEvent(new ClickEvent(
                    ClickEvent.Action.RUN_COMMAND,"/tpdeny"));

            accept.addExtra(deny);

            target.sendMessage(p.getName()+" wants you to teleport.");
            target.spigot().sendMessage(accept);
        }

        if(cmd.getName().equalsIgnoreCase("tpaccept")){

            if(!requests.containsKey(p.getUniqueId())) return true;

            Player requester = Bukkit.getPlayer(requests.get(p.getUniqueId()));
            requests.remove(p.getUniqueId());

            if(requester != null)
                p.teleport(requester.getLocation());
        }

        if(cmd.getName().equalsIgnoreCase("tpdeny")){
            requests.remove(p.getUniqueId());
            p.sendMessage("Request denied.");
        }

        return true;
    }
}
