package io.github.hsdhdxhhx.spawntp.commands;

import io.github.hsdhdxhhx.spawntp.MessageUtil;
import io.github.hsdhdxhhx.spawntp.SpawnTPPlugin;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import java.util.Collections;
import java.util.List;
import java.util.Locale;

public final class SpawnTPCommand implements CommandExecutor, TabCompleter {

    private final SpawnTPPlugin plugin;

    public SpawnTPCommand(SpawnTPPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("spawntp.admin")) {
            MessageUtil.send(plugin, sender, "no-permission");
            return true;
        }

        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            plugin.reloadPlugin();
            MessageUtil.send(plugin, sender, "reloaded");
            return true;
        }

        MessageUtil.send(plugin, sender, "usage-spawntp");
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1 && sender.hasPermission("spawntp.admin")) {
            if ("reload".startsWith(args[0].toLowerCase(Locale.ROOT))) {
                return List.of("reload");
            }
        }
        return Collections.emptyList();
    }
}
