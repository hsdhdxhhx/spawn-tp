package io.github.hsdhdxhhx.spawntp.commands;

import io.github.hsdhdxhhx.spawntp.MessageUtil;
import io.github.hsdhdxhhx.spawntp.SpawnTPPlugin;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Locale;

public final class SetSpawnCommand implements CommandExecutor {

    private final SpawnTPPlugin plugin;

    public SetSpawnCommand(SpawnTPPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("spawntp.setspawn")) {
            MessageUtil.send(plugin, sender, "no-permission");
            return true;
        }

        if (!(sender instanceof Player player)) {
            MessageUtil.send(plugin, sender, "player-only");
            return true;
        }

        Location location = player.getLocation();
        if (plugin.getSpawnStorage().save(location)) {
            MessageUtil.send(
                    plugin,
                    player,
                    "spawn-set",
                    Placeholder.unparsed("world", location.getWorld().getName()),
                    Placeholder.unparsed("x", String.format(Locale.ROOT, "%.2f", location.getX())),
                    Placeholder.unparsed("y", String.format(Locale.ROOT, "%.2f", location.getY())),
                    Placeholder.unparsed("z", String.format(Locale.ROOT, "%.2f", location.getZ()))
            );
        }

        return true;
    }
}
