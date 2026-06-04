package com.ribalca;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class LootGenerator {
    private static final Random random = new Random();

    public static List<LootItem> generateLoot(PuddleType puddleType) {
        List<LootItem> table = LootTables.getLootByPuddleType(puddleType);
        
        if (table == null || table.isEmpty()) {
            return Collections.emptyList();
        }

        List<LootItem> result = new ArrayList<>();
        int minItems = 1; 
        int maxItems = (puddleType == PuddleType.EPIC || puddleType == PuddleType.SUPER_RARE) ? 1 : 3;

        List<LootItem> shuffledTable = new ArrayList<>(table);
        Collections.shuffle(shuffledTable);

        int itemsCountLimit = minItems + random.nextInt(maxItems - minItems + 1);
        int added = 0;

        // 1. Fair attempt (random)
        for (LootItem item : shuffledTable) {
            if (added >= itemsCountLimit) break;
            if (random.nextDouble() * 100 <= item.getChance()) {
                int amount = item.getMinAmount() + random.nextInt(item.getMaxAmount() - item.getMinAmount() + 1);
                result.add(new LootItem(item.getName(), amount, amount, item.isEnchanted(), item.getChance()));
                added++;
            }
        }

        // 2. Guaranteed loot (if nothing dropped)
        if (result.isEmpty()) {
            LootItem consolationPrize = shuffledTable.get(random.nextInt(shuffledTable.size()));
            int amount = consolationPrize.getMinAmount() + random.nextInt(consolationPrize.getMaxAmount() - consolationPrize.getMinAmount() + 1);
            result.add(new LootItem(consolationPrize.getName(), amount, amount, consolationPrize.isEnchanted(), consolationPrize.getChance()));
        }

        return result;
    }
}