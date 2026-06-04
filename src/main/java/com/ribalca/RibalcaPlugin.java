package com.ribalca;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class RibalcaPlugin extends JavaPlugin {
    private ParticleCircleSpawner spawner;

    @Override
    public void onEnable() {
        getLogger().info("Ribalca plugin enabled!");
        spawner = new ParticleCircleSpawner(this);
        spawner.startSpawning();
        getServer().getPluginManager().registerEvents(new FishLootListener(), this);
    }

    @Override
    public void onDisable() {
        getLogger().info("Ribalca plugin disabled!");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("fishR")) {
            if (!(sender instanceof Player)) {
                sender.sendMessage("§cPlayers only!");
                return true;
            }
            if (args.length != 4) {
                sender.sendMessage("§eUsage: /fishR <type> <x> <y> <z>");
                sender.sendMessage("§7Types: common, rare, super_rare, epic");
                return true;
            }
            String typeArg = args[0].toLowerCase();
            PuddleType type;
            switch (typeArg) {
                case "common": type = PuddleType.COMMON; break;
                case "rare": type = PuddleType.RARE; break;
                case "super_rare": type = PuddleType.SUPER_RARE; break;
                case "epic": type = PuddleType.EPIC; break;
                    default:
                        sender.sendMessage("§cUnknown puddle type! Use: common, rare, super_rare, epic");
                    return true;
            }
            try {
                double x = Double.parseDouble(args[1]);
                double y = Double.parseDouble(args[2]);
                double z = Double.parseDouble(args[3]);
                Player player = (Player) sender;
                World world = player.getWorld();
                Location loc = new Location(world, x, y, z);
                spawner.spawnPuddleCircle(loc, type);
                sender.sendMessage("§aPuddle of type " + typeArg + " spawned!");
            } catch (NumberFormatException e) {
                sender.sendMessage("§cCoordinates must be numbers!");
            }
            return true;
        }
        return false;
    }
}
