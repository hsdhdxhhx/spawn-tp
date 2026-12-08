# SpawnTP

SpawnTP is a lightweight Paper plugin for setting a server spawn point and teleporting players to it with configurable warmup and cooldown timers.

## Features

- Saves exact spawn coordinates including world, x, y, z, yaw, and pitch to `spawn.yml`.
- Optional teleport on first join, every join, and respawn (with bed and respawn anchor respect).
- Configurable teleport warmup that cancels on block movement or taking damage.
- Configurable cooldown timer with bypass permissions for both warmup and cooldown.
- Customizable messages using MiniMessage formatting.

## Commands and Permissions

| Command | Description | Permission | Default |
| --- | --- | --- | --- |
| `/setspawn` | Save your current location as the server spawn. | `spawntp.setspawn` | op |
| `/spawn` | Teleport yourself to spawn. | `spawntp.spawn` | true |
| `/spawn <player>` | Teleport another online player to spawn. | `spawntp.spawn.others` | op |
| `/spawntp reload` | Reload `config.yml` and `spawn.yml`. | `spawntp.admin` | op |

Additional permissions:

| Permission | Description | Default |
| --- | --- | --- |
| `spawntp.bypass.warmup` | Skip the teleport warmup timer. | op |
| `spawntp.bypass.cooldown` | Skip the `/spawn` cooldown timer. | op |

## Default Configuration

```yaml
teleport-on-first-join: true
teleport-on-join: false
teleport-on-respawn: true
respect-bed-spawn: true

warmup-seconds: 3
cooldown-seconds: 10

messages:
  no-permission: "<red>You do not have permission to do that.</red>"
  player-only: "<red>This command can only be used by a player.</red>"
  spawn-not-set: "<red>Spawn has not been set yet.</red>"
  spawn-set: "<green>Spawn location saved at <white><world></white> (<x>, <y>, <z>).</green>"
  teleported: "<green>Teleported to spawn.</green>"
  teleported-other: "<green>Teleported <white><player></white> to spawn.</green>"
  player-not-found: "<red>Player <white><player></white> was not found.</red>"
  warmup-start: "<yellow>Teleporting to spawn in <white><seconds></white> seconds. Do not move or take damage.</yellow>"
  warmup-already-active: "<red>You already have a pending spawn teleport.</red>"
  warmup-cancelled-move: "<red>Teleport cancelled because you moved.</red>"
  warmup-cancelled-damage: "<red>Teleport cancelled because you took damage.</red>"
  cooldown-active: "<red>You must wait <white><seconds></white> more seconds before using /spawn again.</red>"
  reloaded: "<green>SpawnTP configuration and spawn location reloaded.</green>"
  usage-spawntp: "<yellow>Usage: /spawntp reload</yellow>"
```

## Requirements

- Paper or Purpur 1.21+
- Java 21+

## Support
If this plugin is useful to your server, you can donate via Bitcoin:
`bc1qs80pt6h38dfefuq058tmclzxmm9fmlzqqzmyqy`
