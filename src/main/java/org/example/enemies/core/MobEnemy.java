package org.example.enemies.core;

import java.util.ArrayList;
import java.util.List;
public class MobEnemy implements Enemy {
    private String name;
    private int health;
    private int damage;
    private int defense;
    private int speed;
    private Element element;
    private List<Ability> abilities;
    private LootTable lootTable;
    private AIBehavior aiBehavior;
    public MobEnemy(
            String name,
            int health,
            int damage,
            int defense,
            int speed,
            Element element,
            List<Ability> abilities,
            LootTable lootTable,
            AIBehavior aiBehavior
    ) {
        this.name = name;
        this.health = health;
        this.damage = damage;
        this.defense = defense;
        this.speed = speed;
        this.element = element;
        this.abilities = abilities == null ? new ArrayList<>() : new ArrayList<>(abilities);
        this.lootTable = lootTable;
        this.aiBehavior = aiBehavior;
    }

    @Override
    public String getName() {
        return name;
    }
    @Override
    public int getHealth() {
        return health;
    }
    @Override
    public int getHp() {
        return health;
    }
    @Override
    public int getAttackDamage() {
        return damage;
    }
    public int getDamage() {
        return damage;
    }
    @Override
    public int getDefense() {
        return defense;
    }
    @Override
    public int getSpeed() {
        return speed;
    }
    @Override
    public Element getElement() {
        return element;
    }
    @Override
    public List<Ability> getAbilities() {
        return abilities;
    }
    @Override
    public LootTable getLootTable() {
        return lootTable;
    }
    @Override
    public AIBehavior getAiBehavior() {
        return aiBehavior;
    }
    @Override
    public int  takeDamage() {
        health -= 10;
        if (health < 0) health = 0;
        return health;
    }
    @Override
    public MobEnemy clone() {
        return new MobEnemy(
                this.name,
                this.health,
                this.damage,
                this.defense,
                this.speed,
                this.element,
                new ArrayList<>(this.abilities),
                this.lootTable == null ? null : this.lootTable.copy(),
                this.aiBehavior
        );
    }
    @Override
    public String toString() {
        return "MobEnemy{" +
                "name='" + name + '\'' +
                ", health=" + health +
                ", damage=" + damage +
                ", defense=" + defense +
                ", speed=" + speed +
                ", element=" + element +
                '}';
    }
}