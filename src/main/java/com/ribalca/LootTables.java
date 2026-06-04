package com.ribalca;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class LootTables {

    // === COMMON PUDDLE ===
    public static final List<LootItem> COMMON_PUDDLE = Arrays.asList(
        new LootItem("STICK", 1, 5, 15),              // Stick
        new LootItem("DIRT", 1, 4, 12),               // Dirt
        new LootItem("GRAVEL", 1, 4, 12),             // Gravel
        new LootItem("WHEAT_SEEDS", 1, 3, 8),         // Wheat seeds
        new LootItem("STRING", 1, 3, 8),              // String
        new LootItem("BONE", 1, 2, 6),                // Bone
        new LootItem("ROTTEN_FLESH", 1, 3, 8),        // Rotten flesh
        new LootItem("POTION", 1, 1, 5),              // Bottle (water)
        new LootItem("COD", 1, 2, 7),                 // Raw cod
        new LootItem("SALMON", 1, 2, 7),              // Raw salmon
        new LootItem("TROPICAL_FISH", 1, 1, 4),       // Tropical fish
        new LootItem("PUFFERFISH", 1, 1, 3),          // Pufferfish
        new LootItem("LILY_PAD", 1, 1, 3),            // Lily pad
        new LootItem("LEATHER_BOOTS", 1, 1, true, 2), // Leather boots
        new LootItem("LEATHER", 1, 1, 5),             // Leather
        new LootItem("TRIPWIRE_HOOK", 1, 2, 4),       // Tripwire hook
        new LootItem("BOWL", 1, 1, 3),                // Bowl
        new LootItem("CARROT_ON_A_STICK", 1, 1, 2)    // Carrot on a stick
    );

    // === RARE PUDDLE ===
    public static final List<LootItem> RARE_PUDDLE = Arrays.asList(
        new LootItem("IRON_NUGGET", 1, 3, 10),        // Iron nugget
        new LootItem("GOLD_NUGGET", 1, 2, 7),         // Gold nugget
        new LootItem("COAL", 1, 3, 8),                // Coal
        new LootItem("COPPER_INGOT", 1, 3, 7),        // Copper ingot
        new LootItem("SLIME_BALL", 1, 2, 5),          // Slime ball
        new LootItem("LEATHER", 1, 2, 5),             // Leather
        new LootItem("COCOA_BEANS", 1, 3, 5),         // Cocoa beans
        new LootItem("ENCHANTED_BOOK", 1, 1, true, 3),// Enchanted book
        new LootItem("FISHING_ROD", 1, 1, true, 3),   // Fishing rod
        new LootItem("BOW", 1, 1, true, 2),           // Bow
        new LootItem("SADDLE", 1, 1, 2),              // Saddle
        new LootItem("NAME_TAG", 1, 1, 2),            // Name tag
        new LootItem("NAUTILUS_SHELL", 1, 2, 2)       // Nautilus shell
    );

    // === SUPER_RARE PUDDLE ===
    public static final List<LootItem> SUPER_RARE_PUDDLE = Arrays.asList(
        new LootItem("GOLD_INGOT", 1, 2, 15),          // Gold ingot
        new LootItem("ENDER_PEARL", 1, 1, 6),         // Ender pearl
        new LootItem("PRISMARINE_CRYSTALS", 1, 2, 6), // Prismarine crystals
        new LootItem("HEART_OF_THE_SEA", 1, 1, 5),    // Heart of the sea
        new LootItem("POTION_luck", 1, 1, 4),              // Potion (water for now)
        new LootItem("ENCHANTED_BOOK", 1, 1, true, 3),// Enchanted book
        new LootItem("OAK_PLANKS", 1, 1, 2)           // Oak planks
    );

    // === EPIC PUDDLE ===
    public static final List<LootItem> EPIC_PUDDLE = Arrays.asList(
        new LootItem("DIAMOND", 1, 1, 7),             // Diamond
        new LootItem("TRIDENT", 1, 1, 5),             // Trident
        new LootItem("TOTEM_OF_UNDYING", 1, 1, 5),    // Totem of Undying
        new LootItem("ENCHANTED_GOLDEN_APPLE", 1, 1, 4), // Enchanted golden apple
        new LootItem("NETHERITE_SCRAP", 1, 1, 3),     // Netherite scrap
        new LootItem("ENCHANTED_BOOK", 1, 1, true, 2),// Enchanted book
        new LootItem("BIRCH_PLANKS", 1, 1, 2)         // Birch planks
    );

    public static List<LootItem> getLootByPuddleType(PuddleType type) {
        switch (type) {
            case COMMON:
                return COMMON_PUDDLE;
            case RARE:
                return RARE_PUDDLE;
            case SUPER_RARE:
                return SUPER_RARE_PUDDLE;
            case EPIC:
                return EPIC_PUDDLE;
            default:
                return Collections.emptyList();
        }
    }
}