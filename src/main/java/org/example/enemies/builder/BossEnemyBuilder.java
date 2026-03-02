package org.example.enemies.builder;

import org.example.enemies.core.*;
import java.util.ArrayList;
import java.util.List;

public class BossEnemyBuilder extends EnemyBuilder {
    private final List<BossPhase> phases = new ArrayList<>();
    private boolean enrage = false;
    private int enrageThresholdPercent = 20;

    @Override
    public BossEnemyBuilder setName(String name) {
        super.setName(name);
        return this;
    }
    @Override
    public BossEnemyBuilder setStats(int health, int damage, int defense, int speed) {
        super.setStats(health, damage, defense, speed);
        return this;
    }
    @Override
    public BossEnemyBuilder setElement(Element element) {
        super.setElement(element);
        return this;
    }
    @Override
    public BossEnemyBuilder setAbilities(List<Ability> abilities) {
        super.setAbilities(abilities);
        return this;
    }
    @Override
    public BossEnemyBuilder setLootTable(LootTable lootTable) {
        super.setLootTable(lootTable);
        return this;
    }
    @Override
    public BossEnemyBuilder setAI(AIBehavior aiBehavior) {
        super.setAI(aiBehavior);
        return this;
    }

    public BossEnemyBuilder addPhase(BossPhase phase) {
        phases.add(phase);
        return this;
    }
    public BossEnemyBuilder setEnrage(boolean enrage, int thresholdPercent) {
        this.enrage = enrage;
        this.enrageThresholdPercent = thresholdPercent;
        return this;
    }
    @Override
    protected Enemy createEnemy() {
        return new BossEnemy(
                name, health, damage, defense, speed,
                element, abilities, lootTable, aiBehavior,
                phases, enrage, enrageThresholdPercent
        );
    }
}
