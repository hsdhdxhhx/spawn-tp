package io.github.hsdhdxhhx.spawntp;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.bukkit.command.CommandSender;

public final class MessageUtil {

    private static final MiniMessage MINI_MESSAGE = MiniMessage.miniMessage();

    private MessageUtil() {
    }

    public static void send(SpawnTPPlugin plugin, CommandSender sender, String key, TagResolver... resolvers) {
        String raw = plugin.getConfig().getString("messages." + key);
        if (raw == null || raw.isEmpty()) {
            return;
        }
        Component component = MINI_MESSAGE.deserialize(raw, resolvers);
        sender.sendMessage(component);
    }
}
