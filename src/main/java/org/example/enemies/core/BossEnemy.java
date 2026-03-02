package org.example.enemies.core;

import java.util.ArrayList;
import java.util.List;
public class BossEnemy implements Enemy {
    private String name;
    private int health;
    private int damage;
    private int defense;
    private int speed;
    private Element element;
    private List<Ability> abilities;
    private LootTable lootTable;
    private AIBehavior aiBehavior;
    private List<BossPhase> phases;
    private boolean enrage;
    private int enrageThresholdPercent;

    public BossEnemy(
            String name,
            int health,
            int damage,
            int defense,
            int speed,
            Element element,
            List<Ability> abilities,
            LootTable lootTable,
            AIBehavior aiBehavior,
            List<BossPhase> phases,
            boolean enrage,
            int enrageThresholdPercent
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
        this.phases = phases == null ? new ArrayList<>() : new ArrayList<>(phases);
        this.enrage = enrage;
        this.enrageThresholdPercent = enrageThresholdPercent;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStats(int health, int damage, int defense, int speed) {
        this.health = health;
        this.damage = damage;
        this.defense = defense;
        this.speed = speed;
    }

    public void setElement(Element element) {
        this.element = element;
    }

    public void setAbilities(List<Ability> abilities) {
        this.abilities = abilities == null ? new ArrayList<>() : new ArrayList<>(abilities);
    }

    public void setLootTable(LootTable lootTable) {
        this.lootTable = lootTable;
    }

    public void setAiBehavior(AIBehavior aiBehavior) {
        this.aiBehavior = aiBehavior;
    }

    public void setPhases(List<BossPhase> phases) {
        this.phases = phases == null ? new ArrayList<>() : new ArrayList<>(phases);
    }

    public void setEnrage(boolean enrage, int thresholdPercent) {
        this.enrage = enrage;
        this.enrageThresholdPercent = thresholdPercent;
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
    public int takeDamage() {
        health -= 10;
        if (health < 0) health = 0;
        return health;
    }
    public List<BossPhase> getPhases() {
        return phases;
    }
    public boolean isEnrage() {
        return enrage;
    }
    public int getEnrageThresholdPercent() {
        return enrageThresholdPercent;
    }
    @Override
    public BossEnemy clone() {
        return new BossEnemy(
                this.name,
                this.health,
                this.damage,
                this.defense,
                this.speed,
                this.element,
                new ArrayList<>(this.abilities),
                this.lootTable == null ? null : this.lootTable.copy(),
                this.aiBehavior,
                new ArrayList<>(this.phases),
                this.enrage,
                this.enrageThresholdPercent
        );
    }
    @Override
    public String toString() {
        return "BossEnemy{" +
                "name='" + name + '\'' +
                ", health=" + health +
                ", damage=" + damage +
                ", defense=" + defense +
                ", speed=" + speed +
                ", element=" + element +
                ", phases=" + phases +
                ", enrage=" + enrage +
                ", enrageThresholdPercent=" + enrageThresholdPercent +
                '}';
    }
}