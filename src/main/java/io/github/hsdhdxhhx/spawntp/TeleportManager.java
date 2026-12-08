package io.github.hsdhdxhhx.spawntp;

import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class TeleportManager {

    private final SpawnTPPlugin plugin;
    private final Map<UUID, BukkitTask> activeWarmups = new HashMap<>();
    private final Map<UUID, Long> cooldownExpiry = new HashMap<>();

    public TeleportManager(SpawnTPPlugin plugin) {
        this.plugin = plugin;
    }

    public void startTeleport(Player player) {
        Location spawn = plugin.getSpawnStorage().getSpawnLocation();
        if (spawn == null) {
            MessageUtil.send(plugin, player, "spawn-not-set");
            return;
        }

        UUID uuid = player.getUniqueId();

        int cooldownSeconds = Math.max(0, plugin.getConfig().getInt("cooldown-seconds", 10));
        if (cooldownSeconds > 0 && !player.hasPermission("spawntp.bypass.cooldown")) {
            Long expiresAt = cooldownExpiry.get(uuid);
            long now = System.currentTimeMillis();
            if (expiresAt != null && expiresAt > now) {
                long remaining = (long) Math.ceil((expiresAt - now) / 1000.0);
                MessageUtil.send(
                        plugin,
                        player,
                        "cooldown-active",
                        Placeholder.unparsed("seconds", String.valueOf(remaining))
                );
                return;
            }
        }

        if (activeWarmups.containsKey(uuid)) {
            MessageUtil.send(plugin, player, "warmup-already-active");
            return;
        }

        int warmupSeconds = Math.max(0, plugin.getConfig().getInt("warmup-seconds", 3));
        if (warmupSeconds > 0 && !player.hasPermission("spawntp.bypass.warmup")) {
            MessageUtil.send(
                    plugin,
                    player,
                    "warmup-start",
                    Placeholder.unparsed("seconds", String.valueOf(warmupSeconds))
            );

            BukkitTask task = Bukkit.getScheduler().runTaskLater(plugin, () -> {
                activeWarmups.remove(uuid);
                if (!player.isOnline()) {
                    return;
                }
                Location currentSpawn = plugin.getSpawnStorage().getSpawnLocation();
                if (currentSpawn == null) {
                    MessageUtil.send(plugin, player, "spawn-not-set");
                    return;
                }
                player.teleport(currentSpawn);
                applyCooldown(player);
                MessageUtil.send(plugin, player, "teleported");
            }, warmupSeconds * 20L);

            activeWarmups.put(uuid, task);
            return;
        }

        player.teleport(spawn);
        applyCooldown(player);
        MessageUtil.send(plugin, player, "teleported");
    }

    public void teleportImmediately(Player target, Location spawn) {
        cancelWarmup(target, null);
        target.teleport(spawn);
    }

    public boolean hasActiveWarmup(Player player) {
        return activeWarmups.containsKey(player.getUniqueId());
    }

    public void cancelWarmup(Player player, String messageKey) {
        BukkitTask task = activeWarmups.remove(player.getUniqueId());
        if (task != null) {
            task.cancel();
            if (messageKey != null) {
                MessageUtil.send(plugin, player, messageKey);
            }
        }
    }

    public void cancelAll() {
        for (BukkitTask task : activeWarmups.values()) {
            task.cancel();
        }
        activeWarmups.clear();
    }

    private void applyCooldown(Player player) {
        int cooldownSeconds = Math.max(0, plugin.getConfig().getInt("cooldown-seconds", 10));
        if (cooldownSeconds > 0 && !player.hasPermission("spawntp.bypass.cooldown")) {
            cooldownExpiry.put(player.getUniqueId(), System.currentTimeMillis() + (cooldownSeconds * 1000L));
        }
    }
}
