package org.example.enemies.core;

public class LootItem {
    private final String name;
    private final double dropChance;
    private final int minQty;
    private final int maxQty;
    public LootItem(String name, double dropChance, int minQty, int maxQty) {
        this.name = name;
        this.dropChance = dropChance;
        this.minQty = minQty;
        this.maxQty = maxQty;
    }
    public String getName() {
        return name;
    }
    public double getDropChance() {
        return dropChance;
    }
    public int getMinQty() {
        return minQty;
    }
    public int getMaxQty() {
        return maxQty;
    }
    @Override
    public String toString() {
        return "LootItem{" +
                "name='" + name + '\'' +
                ", dropChance=" + dropChance +
                ", minQty=" + minQty +
                ", maxQty=" + maxQty +
                '}';
    }
}
