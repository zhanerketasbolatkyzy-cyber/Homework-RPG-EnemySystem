package org.example.enemies.factory;

import org.example.enemies.components.abilities.IceSpikeAbility;
import org.example.enemies.components.ai.DefensiveAI;
import org.example.enemies.core.*;
import java.util.ArrayList;
import java.util.List;

public class IceEnemyFactory implements EnemyComponentFactory {
    @Override
    public List<Ability> createAbilities() {
        List<Ability> abilities = new ArrayList<>();
        abilities.add(new IceSpikeAbility());
        return abilities;
    }
    @Override
    public LootTable createLootTable() {
        LootTable loot = new LootTable();
        loot.addItem(new LootItem("Frost Crystal", 0.30, 1, 1));
        loot.addItem(new LootItem("Ice Shard", 0.60, 1, 4));
        loot.addItem(new LootItem("Gold", 0.90, 10, 50));
        return loot;
    }
    @Override
    public AIBehavior createAIBehavior() {
        return new DefensiveAI();
    }
    @Override
    public Element createElement() {
        return Element.ICE;
    }
}
