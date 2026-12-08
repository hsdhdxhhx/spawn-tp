package io.github.hsdhdxhhx.spawntp;

import io.github.hsdhdxhhx.spawntp.commands.SetSpawnCommand;
import io.github.hsdhdxhhx.spawntp.commands.SpawnCommand;
import io.github.hsdhdxhhx.spawntp.commands.SpawnTPCommand;
import io.github.hsdhdxhhx.spawntp.listeners.SpawnListener;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class SpawnTPPlugin extends JavaPlugin {

    private SpawnStorage spawnStorage;
    private TeleportManager teleportManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        spawnStorage = new SpawnStorage(this);
        spawnStorage.load();

        teleportManager = new TeleportManager(this);

        registerCommands();
        getServer().getPluginManager().registerEvents(new SpawnListener(this), this);
    }

    @Override
    public void onDisable() {
        if (teleportManager != null) {
            teleportManager.cancelAll();
        }
    }

    public void reloadPlugin() {
        reloadConfig();
        spawnStorage.load();
    }

    public SpawnStorage getSpawnStorage() {
        return spawnStorage;
    }

    public TeleportManager getTeleportManager() {
        return teleportManager;
    }

    private void registerCommands() {
        PluginCommand setSpawn = getCommand("setspawn");
        if (setSpawn != null) {
            setSpawn.setExecutor(new SetSpawnCommand(this));
        }

        PluginCommand spawn = getCommand("spawn");
        if (spawn != null) {
            SpawnCommand spawnCommand = new SpawnCommand(this);
            spawn.setExecutor(spawnCommand);
            spawn.setTabCompleter(spawnCommand);
        }

        PluginCommand spawnTp = getCommand("spawntp");
        if (spawnTp != null) {
            SpawnTPCommand spawnTPCommand = new SpawnTPCommand(this);
            spawnTp.setExecutor(spawnTPCommand);
            spawnTp.setTabCompleter(spawnTPCommand);
        }
    }
}
