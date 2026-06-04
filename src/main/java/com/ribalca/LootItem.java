package com.ribalca;

public class LootItem {
    private final String name;
    private final int minAmount;
    private final int maxAmount;
    private final boolean enchanted;
    private final double chance; // chance to drop in percent (0-100)

    public LootItem(String name, int minAmount, int maxAmount, double chance) {
        this(name, minAmount, maxAmount, false, chance);
    }

    public LootItem(String name, int minAmount, int maxAmount, boolean enchanted, double chance) {
        this.name = name;
        this.minAmount = minAmount;
        this.maxAmount = maxAmount;
        this.enchanted = enchanted;
        this.chance = chance;
    }

    public String getName() {
        return name;
    }

    public int getMinAmount() {
        return minAmount;
    }

    public int getMaxAmount() {
        return maxAmount;
    }

    public boolean isEnchanted() {
        return enchanted;
    }

    public double getChance() {
        return chance;
    }
}