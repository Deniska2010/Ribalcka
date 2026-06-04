package com.ribalca;

import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Item;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class FishLootListener implements Listener {

    @EventHandler
    public void onPlayerFish(PlayerFishEvent event) {
        if (event.getState() == PlayerFishEvent.State.CAUGHT_FISH) {
            Location hookLoc = event.getHook().getLocation();
            
            // Get the puddle center (to know which one to decrement)
            Location puddleCenter = getPuddleCenterAt(hookLoc);

            if (puddleCenter != null) {
                PuddleType puddleType = ParticleCircleSpawner.activePuddles.get(puddleCenter);

                if (event.getCaught() instanceof Item) {
                    Item caughtEntity = (Item) event.getCaught();
                    
                    List<LootItem> generatedLoot = LootGenerator.generateLoot(puddleType);

                    if (generatedLoot != null && !generatedLoot.isEmpty()) {
                        LootItem rewardItem = generatedLoot.get(0);
                        Material mat = Material.matchMaterial(rewardItem.getName());
                        
                        if (mat != null) {
                            ItemStack rewardStack = new ItemStack(mat, rewardItem.getMinAmount());
                            
                            if (rewardItem.isEnchanted()) {
                                ItemMeta meta = rewardStack.getItemMeta();
                                if (meta != null) {
                                    meta.addEnchant(Enchantment.UNBREAKING, 1, true);
                                    meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
                                    rewardStack.setItemMeta(meta);
                                }
                            }
                            caughtEntity.setItemStack(rewardStack);
                            
                            // === Lives decrement logic ===
                            int lives = ParticleCircleSpawner.puddleLives.getOrDefault(puddleCenter, 0);
                            lives--; // Subtract one life

                            if (lives <= 0) {
                                // If lives == 0 - remove the puddle
                                ParticleCircleSpawner.activePuddles.remove(puddleCenter);
                                ParticleCircleSpawner.puddleLives.remove(puddleCenter);
                                
                                event.getPlayer().sendMessage("§cThe puddle has been exhausted and disappeared!");
                                event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.BLOCK_LAVA_EXTINGUISH, 1f, 1f);
                            } else {
                                // Update lives count
                                ParticleCircleSpawner.puddleLives.put(puddleCenter, lives);
                                event.getPlayer().sendMessage("§eRemaining uses: " + lives);
                            }
                            // ================================

                        } else {
                            Bukkit.getLogger().warning("Unknown item: " + rewardItem.getName());
                        }
                    }
                }
            }
        }
    }

    private Location getPuddleCenterAt(Location hookLoc) {
        for (Location center : ParticleCircleSpawner.activePuddles.keySet()) {
            if (center.getWorld().equals(hookLoc.getWorld()) && center.distance(hookLoc) <= 4.0) {
                return center;
            }
        }
        return null;
    }
}