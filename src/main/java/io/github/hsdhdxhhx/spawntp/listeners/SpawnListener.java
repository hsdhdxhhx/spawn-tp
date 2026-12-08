package io.github.hsdhdxhhx.spawntp.listeners;

import io.github.hsdhdxhhx.spawntp.SpawnTPPlugin;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerRespawnEvent;

public final class SpawnListener implements Listener {

    private final SpawnTPPlugin plugin;

    public SpawnListener(SpawnTPPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        boolean firstJoin = !player.hasPlayedBefore();

        boolean shouldTeleport = (firstJoin && plugin.getConfig().getBoolean("teleport-on-first-join", true))
                || plugin.getConfig().getBoolean("teleport-on-join", false);

        if (!shouldTeleport) {
            return;
        }

        Location spawn = plugin.getSpawnStorage().getSpawnLocation();
        if (spawn != null) {
            player.teleport(spawn);
        }
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onPlayerRespawn(PlayerRespawnEvent event) {
        if (!plugin.getConfig().getBoolean("teleport-on-respawn", true)) {
            return;
        }

        if (plugin.getConfig().getBoolean("respect-bed-spawn", true)
                && (event.isBedSpawn() || event.isAnchorSpawn())) {
            return;
        }

        Location spawn = plugin.getSpawnStorage().getSpawnLocation();
        if (spawn != null) {
            event.setRespawnLocation(spawn);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlayerMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        if (!plugin.getTeleportManager().hasActiveWarmup(player)) {
            return;
        }

        Location from = event.getFrom();
        Location to = event.getTo();
        if (to == null) {
            return;
        }

        if (from.getBlockX() != to.getBlockX()
                || from.getBlockY() != to.getBlockY()
                || from.getBlockZ() != to.getBlockZ()
                || !from.getWorld().equals(to.getWorld())) {
            plugin.getTeleportManager().cancelWarmup(player, "warmup-cancelled-move");
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onEntityDamage(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) {
            return;
        }

        if (event.getFinalDamage() <= 0) {
            return;
        }

        if (plugin.getTeleportManager().hasActiveWarmup(player)) {
            plugin.getTeleportManager().cancelWarmup(player, "warmup-cancelled-damage");
        }
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        plugin.getTeleportManager().cancelWarmup(event.getPlayer(), null);
    }
}
