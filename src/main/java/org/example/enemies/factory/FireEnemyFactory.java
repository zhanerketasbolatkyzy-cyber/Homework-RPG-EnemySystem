package org.example.enemies.factory;

import org.example.enemies.components.abilities.FireballAbility;
import org.example.enemies.components.ai.AggressiveAI;
import org.example.enemies.core.*;
import java.util.ArrayList;
import java.util.List;

public class FireEnemyFactory implements EnemyComponentFactory {
    @Override
    public List<Ability> createAbilities() {
        List<Ability> abilities = new ArrayList<>();
        abilities.add(new FireballAbility());
        return abilities;
    }
    @Override
    public LootTable createLootTable() {
        LootTable loot = new LootTable();
        loot.addItem(new LootItem("Flame Core", 0.30, 1, 1));
        loot.addItem(new LootItem("Charred Scale", 0.60, 1, 3));
        loot.addItem(new LootItem("Gold", 0.90, 10, 50));
        return loot;
    }
    @Override
    public AIBehavior createAIBehavior() {
        return new AggressiveAI();
    }
    @Override
    public Element createElement() {
        return Element.FIRE;
    }
}
