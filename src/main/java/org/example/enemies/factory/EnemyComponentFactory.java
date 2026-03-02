package org.example.enemies.factory;

import org.example.enemies.core.*;
import java.util.List;
public interface EnemyComponentFactory {
    List<Ability> createAbilities();
    LootTable createLootTable();
    AIBehavior createAIBehavior();
    Element createElement();
}
