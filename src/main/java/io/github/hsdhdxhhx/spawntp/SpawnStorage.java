package io.github.hsdhdxhhx.spawntp;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.logging.Level;

public final class SpawnStorage {

    private final SpawnTPPlugin plugin;
    private final File file;
    private Location spawnLocation;

    public SpawnStorage(SpawnTPPlugin plugin) {
        this.plugin = plugin;
        this.file = new File(plugin.getDataFolder(), "spawn.yml");
    }

    public void load() {
        spawnLocation = null;
        if (!file.exists()) {
            return;
        }

        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(file);
        String worldName = yaml.getString("world");
        if (worldName == null || worldName.isEmpty()) {
            return;
        }

        World world = Bukkit.getWorld(worldName);
        if (world == null) {
            plugin.getLogger().warning("Spawn world '" + worldName + "' is not loaded.");
            return;
        }

        double x = yaml.getDouble("x");
        double y = yaml.getDouble("y");
        double z = yaml.getDouble("z");
        float yaw = (float) yaml.getDouble("yaw");
        float pitch = (float) yaml.getDouble("pitch");

        spawnLocation = new Location(world, x, y, z, yaw, pitch);
    }

    public boolean save(Location location) {
        if (location == null || location.getWorld() == null) {
            return false;
        }

        if (!plugin.getDataFolder().exists() && !plugin.getDataFolder().mkdirs()) {
            plugin.getLogger().warning("Failed to create plugin data folder.");
            return false;
        }

        YamlConfiguration yaml = new YamlConfiguration();
        yaml.set("world", location.getWorld().getName());
        yaml.set("x", location.getX());
        yaml.set("y", location.getY());
        yaml.set("z", location.getZ());
        yaml.set("yaw", (double) location.getYaw());
        yaml.set("pitch", (double) location.getPitch());

        try {
            yaml.save(file);
            spawnLocation = location.clone();
            return true;
        } catch (IOException ex) {
            plugin.getLogger().log(Level.SEVERE, "Failed to save spawn.yml", ex);
            return false;
        }
    }

    public Location getSpawnLocation() {
        if (spawnLocation == null) {
            return null;
        }
        if (spawnLocation.getWorld() == null) {
            return null;
        }
        return spawnLocation.clone();
    }
}
