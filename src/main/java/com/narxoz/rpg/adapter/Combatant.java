package com.narxoz.rpg.adapter;

public interface Combatant {
    String getName();
    int getHp();
    int getAttackDamage();
    void takeDamage(int amount);
    boolean isAlive();

    default void attack(Combatant target) {
        target.takeDamage(getAttackDamage());
    }
}