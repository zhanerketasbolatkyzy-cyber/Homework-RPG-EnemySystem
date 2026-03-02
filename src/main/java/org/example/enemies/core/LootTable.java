package org.example.enemies.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class LootTable {
    private final List<LootItem> items = new ArrayList<>();
    public void addItem(LootItem item) {
        if (item == null) throw new IllegalArgumentException("LootItem cannot be null");
        items.add(item);
    }
    public List<LootItem> getItems() {
        return Collections.unmodifiableList(items);
    }
    public LootTable copy() {
        LootTable copy = new LootTable();
        for (LootItem item : this.items) {
            copy.addItem(item);
        }
        return copy;
    }
    @Override
    public String toString() {
        return "LootTable{" + "items=" + items + '}';
    }
}