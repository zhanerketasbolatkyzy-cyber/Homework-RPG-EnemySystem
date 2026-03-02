package org.example.enemies.director;

import org.example.enemies.builder.BossEnemyBuilder;
import org.example.enemies.builder.MobEnemyBuilder;
import org.example.enemies.core.BossPhase;
import org.example.enemies.core.Enemy;
import org.example.enemies.factory.EnemyComponentFactory;

public class EnemyDirector {
    public Enemy buildDragonBoss(BossEnemyBuilder builder, EnemyComponentFactory factory) {
        return builder
                .setName("Dragon Boss")
                .setStats(50000, 500, 200, 50)
                .setElement(factory.createElement())
                .setAbilities(factory.createAbilities())
                .setLootTable(factory.createLootTable())
                .setAI(factory.createAIBehavior())
                .addPhase(new BossPhase("Phase 1", 70, 1.0, 1.0))
                .addPhase(new BossPhase("Phase 2", 40, 1.3, 1.1))
                .addPhase(new BossPhase("Phase 3", 15, 1.6, 1.2))
                .setEnrage(true, 20)
                .build();
    }
    public Enemy buildGoblin(MobEnemyBuilder builder, EnemyComponentFactory factory) {
        return builder
                .setName("Goblin")
                .setStats(120, 25, 10, 30)
                .setElement(factory.createElement())
                .setAbilities(factory.createAbilities())
                .setLootTable(factory.createLootTable())
                .setAI(factory.createAIBehavior())
                .build();
    }
}
