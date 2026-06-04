package com.ribalca;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Particle.DustOptions;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

public class ParticleCircleSpawner {
    private final JavaPlugin plugin;
    private final Random random = new Random();
    
    public static Map<Location, PuddleType> activePuddles = new HashMap<>();
    public static Map<Location, Integer> puddleLives = new HashMap<>();

    public ParticleCircleSpawner(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public void startSpawning() {
        scheduleNextWave();
    }

    private void scheduleNextWave() {
        int minTicks = 8400;  // 7 min
        int maxTicks = 13200; // 11 min
        long delay = minTicks + random.nextInt(maxTicks - minTicks);

        plugin.getLogger().info("Next wave in " + (delay / 20 / 60) + " minutes.");

        new BukkitRunnable() {
            @Override
            public void run() {
                spawnPuddlesForEveryone();
                scheduleNextWave();
            }
        }.runTaskLater(plugin, delay);
    }

    private void spawnPuddlesForEveryone() {
        // One server-wide message (no spam about types)
        Bukkit.broadcastMessage("§b[Ribalca] §fSomething's biting! Look for circles on the water!");
        
        for (World world : Bukkit.getWorlds()) {
            for (org.bukkit.entity.Player player : world.getPlayers()) {
                Location loc = getNearbyWaterLocation(player);
                if (loc != null && !isPuddleNearby(loc)) {
                    PuddleType type = getRandomPuddleType();
                    spawnPuddleCircle(loc, type);
                }
            }
        }
    }

    private boolean isPuddleNearby(Location loc) {
        for (Location existing : activePuddles.keySet()) {
            if (existing.getWorld().equals(loc.getWorld()) && existing.distance(loc) < 10) {
                return true;
            }
        }
        return false;
    }

    private Location getNearbyWaterLocation(org.bukkit.entity.Player player) {
        Location base = player.getLocation();
        World world = base.getWorld();
        for (int i = 0; i < 15; i++) { 
            int rx = random.nextInt(20) - 10;
            int rz = random.nextInt(20) - 10;
            int x = base.getBlockX() + rx;
            int z = base.getBlockZ() + rz;
            for (int dy = 5; dy >= -5; dy--) {
                int y = base.getBlockY() + dy;
                Block block = world.getBlockAt(x, y, z);
                if (block.getType() == Material.WATER && block.getRelative(0, 1, 0).getType().isAir()) {
                     return block.getLocation().add(0.5, 0, 0.5);
                }
            }
        }
        return null;
    }

    private PuddleType getRandomPuddleType() {
        int roll = random.nextInt(100);
        if (roll < 60) return PuddleType.COMMON;
        if (roll < 85) return PuddleType.RARE;
        if (roll < 98) return PuddleType.SUPER_RARE;
        return PuddleType.EPIC;
    }

    public void spawnPuddleCircle(Location center, PuddleType type) {
        activePuddles.put(center, type);

        int lives;
        Sound spawnSound;
        String puddleName;
        String colorCode;
        DustOptions dust;

        switch (type) {
            case COMMON:
                lives = 3;
                spawnSound = Sound.ENTITY_FISHING_BOBBER_SPLASH;
                dust = new DustOptions(org.bukkit.Color.fromRGB(128, 255, 0), 1.5F);
                puddleName = "Common"; colorCode = "§a"; 
                break;

            case RARE:
                lives = 3;
                spawnSound = Sound.BLOCK_NOTE_BLOCK_PLING;
                dust = new DustOptions(org.bukkit.Color.fromRGB(0, 128, 255), 1.5F);
                puddleName = "Rare"; colorCode = "§b"; 
                break;

            case SUPER_RARE:
                lives = 2; 
                spawnSound = Sound.ENTITY_PLAYER_LEVELUP;
                dust = new DustOptions(org.bukkit.Color.fromRGB(255, 128, 0), 1.5F);
                puddleName = "Super Rare"; colorCode = "§6"; 
                break;

            case EPIC:
                lives = 1;
                spawnSound = Sound.UI_TOAST_CHALLENGE_COMPLETE;
                dust = new DustOptions(org.bukkit.Color.fromRGB(255, 0, 255), 1.5F);
                puddleName = "Epic"; colorCode = "§d"; 
                break;

            default:
                lives = 1;
                spawnSound = Sound.ENTITY_GENERIC_SPLASH;
                dust = new DustOptions(org.bukkit.Color.fromRGB(255, 255, 255), 1.5F);
                puddleName = "Magical"; colorCode = "§f";
        }
        
        puddleLives.put(center, lives);
        center.getWorld().playSound(center, spawnSound, 2.0F, 1.0F);

        // Only THIS message will be shown. No "(COMMON)" or "spawned" spam.
        for (org.bukkit.entity.Player p : center.getWorld().getPlayers()) {
            if (p.getLocation().distance(center) <= 30.0) {
                 p.sendMessage("§7A " + colorCode + puddleName + " §7puddle has appeared nearby!");
            }
        }

        new BukkitRunnable() {
            int timeLeft = 120 * 2; 
            
            @Override
            public void run() {
                if (timeLeft <= 0 || !activePuddles.containsKey(center)) {
                    activePuddles.remove(center);
                    puddleLives.remove(center);
                    this.cancel();
                    return;
                }

                for (int i = 0; i < 20; i++) {
                    double angle = 2 * Math.PI * i / 20;
                    double x = center.getX() + 1.5 * Math.cos(angle);
                    double z = center.getZ() + 1.5 * Math.sin(angle);
                    Location particleLoc = new Location(center.getWorld(), x, center.getY() + 1.1, z);
                    center.getWorld().spawnParticle(Particle.DUST, particleLoc, 1, 0, 0, 0, dust);
                }
                
                if (timeLeft % 15 == 0) {
                    Location centerEffect = center.clone().add(0, 1.2, 0);
                    center.getWorld().spawnParticle(Particle.HAPPY_VILLAGER, centerEffect, 1, 0, 0, 0, 0);
                }
                
                timeLeft--;
            }
        }.runTaskTimer(plugin, 0L, 10L);
    }
}