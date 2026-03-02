package org.example.enemies.factory;

import org.example.enemies.components.abilities.ShadowStrikeAbility;
import org.example.enemies.components.ai.StrategicAI;
import org.example.enemies.core.*;
import java.util.ArrayList;
import java.util.List;

public class ShadowEnemyFactory implements EnemyComponentFactory {
    @Override
    public List<Ability> createAbilities() {
        List<Ability> abilities = new ArrayList<>();
        abilities.add(new ShadowStrikeAbility());
        return abilities;
    }
    @Override
    public LootTable createLootTable() {
        LootTable loot = new LootTable();
        loot.addItem(new LootItem("Shadow Essence", 0.30, 1, 1));
        loot.addItem(new LootItem("Dark Cloth", 0.60, 1, 3));
        loot.addItem(new LootItem("Gold", 0.90, 10, 50));
        return loot;
    }
    @Override
    public AIBehavior createAIBehavior() {
        return new StrategicAI();
    }
    @Override
    public Element createElement() {
        return Element.SHADOW;
    }
}
