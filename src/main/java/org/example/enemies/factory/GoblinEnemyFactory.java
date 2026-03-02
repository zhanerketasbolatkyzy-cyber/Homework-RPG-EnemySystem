package org.example.enemies.factory;

import org.example.enemies.components.abilities.BasicSlashAbility;
import org.example.enemies.core.*;
import java.util.ArrayList;
import org.example.enemies.components.ai.CowardAI;
import java.util.List;

public class GoblinEnemyFactory implements EnemyComponentFactory {
    @Override
    public List<Ability> createAbilities() {
        List<Ability> abilities = new ArrayList<>();
        abilities.add(new BasicSlashAbility());
        return abilities;
    }
    @Override
    public LootTable createLootTable() {
        LootTable loot = new LootTable();
        loot.addItem(new LootItem("Goblin Ear", 0.50, 1, 2));
        loot.addItem(new LootItem("Rusty Dagger", 0.10, 1, 1));
        loot.addItem(new LootItem("Gold", 0.80, 1, 15));
        return loot;
    }
    @Override
    public AIBehavior createAIBehavior() {
        return new CowardAI();
    }
    @Override
    public Element createElement() {
        return Element.NONE;
    }
}
