package org.example.enemies.core;

import java.util.List;

public interface Enemy extends Cloneable {
    String getName();
    int getHealth();
    int takeDamage();
    int getAttackDamage();
    int getHp();
    int getDefense();
    int getSpeed();
    Element getElement();
    List<Ability> getAbilities();
    LootTable getLootTable();
    AIBehavior getAiBehavior();
    Enemy clone();
}

