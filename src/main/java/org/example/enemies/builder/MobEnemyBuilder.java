package org.example.enemies.builder;

import org.example.enemies.core.*;
public class MobEnemyBuilder extends EnemyBuilder {
    @Override
    protected Enemy createEnemy() {
        return new MobEnemy(
                name, health, damage, defense, speed,
                element, abilities, lootTable, aiBehavior
        );
    }
}
