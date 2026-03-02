package org.example.enemies.builder;

import org.example.enemies.core.*;
import java.util.List;

public abstract class EnemyBuilder {
    protected String name;
    protected int health;
    protected int damage;
    protected int defense;
    protected int speed;
    protected Element element;
    protected List<Ability> abilities;
    protected LootTable lootTable;
    protected AIBehavior aiBehavior;

    public EnemyBuilder setName(String name) {
        this.name = name;
        return this;
    }
    public EnemyBuilder setStats(int health, int damage, int defense, int speed) {
        this.health = health;
        this.damage = damage;
        this.defense = defense;
        this.speed = speed;
        return this;
    }
    public EnemyBuilder setElement(Element element) {
        this.element = element;
        return this;
    }
    public EnemyBuilder setAbilities(List<Ability> abilities) {
        this.abilities = abilities;
        return this;
    }
    public EnemyBuilder setLootTable(LootTable lootTable) {
        this.lootTable = lootTable;
        return this;
    }
    public EnemyBuilder setAI(AIBehavior aiBehavior) {
        this.aiBehavior = aiBehavior;
        return this;
    }

    protected abstract Enemy createEnemy();
    public Enemy build() {
        validate();
        return createEnemy();
    }
    protected void validate() {
        if (name == null || name.isBlank()) throw new IllegalStateException("Name is required");
        if (health <= 0) throw new IllegalStateException("Health must be > 0");
        if (abilities == null) throw new IllegalStateException("Abilities are required");
        if (lootTable == null) throw new IllegalStateException("LootTable is required");
        if (aiBehavior == null) throw new IllegalStateException("AIBehavior is required");
        if (element == null) element = Element.NONE;
    }
}
