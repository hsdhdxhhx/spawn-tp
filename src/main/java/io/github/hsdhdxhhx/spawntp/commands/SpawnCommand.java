package io.github.hsdhdxhhx.spawntp.commands;

import io.github.hsdhdxhhx.spawntp.MessageUtil;
import io.github.hsdhdxhhx.spawntp.SpawnTPPlugin;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public final class SpawnCommand implements CommandExecutor, TabCompleter {

    private final SpawnTPPlugin plugin;

    public SpawnCommand(SpawnTPPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            if (!(sender instanceof Player player)) {
                MessageUtil.send(plugin, sender, "player-only");
                return true;
            }
            if (!player.hasPermission("spawntp.spawn")) {
                MessageUtil.send(plugin, player, "no-permission");
                return true;
            }
            plugin.getTeleportManager().startTeleport(player);
            return true;
        }

        if (!sender.hasPermission("spawntp.spawn.others")) {
            MessageUtil.send(plugin, sender, "no-permission");
            return true;
        }

        Player target = Bukkit.getPlayerExact(args[0]);
        if (target == null) {
            target = Bukkit.getPlayer(args[0]);
        }

        if (target == null) {
            MessageUtil.send(
                    plugin,
                    sender,
                    "player-not-found",
                    Placeholder.unparsed("player", args[0])
            );
            return true;
        }

        Location spawn = plugin.getSpawnStorage().getSpawnLocation();
        if (spawn == null) {
            MessageUtil.send(plugin, sender, "spawn-not-set");
            return true;
        }

        plugin.getTeleportManager().teleportImmediately(target, spawn);
        MessageUtil.send(plugin, target, "teleported");

        if (!sender.equals(target)) {
            MessageUtil.send(
                    plugin,
                    sender,
                    "teleported-other",
                    Placeholder.unparsed("player", target.getName())
            );
        }

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1 && sender.hasPermission("spawntp.spawn.others")) {
            String prefix = args[0].toLowerCase(Locale.ROOT);
            List<String> matches = new ArrayList<>();
            for (Player online : Bukkit.getOnlinePlayers()) {
                if (online.getName().toLowerCase(Locale.ROOT).startsWith(prefix)) {
                    matches.add(online.getName());
                }
            }
            return matches;
        }
        return Collections.emptyList();
    }
}
