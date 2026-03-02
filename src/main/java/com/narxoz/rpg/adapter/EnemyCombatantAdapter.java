package com.narxoz.rpg.adapter;

import org.example.enemies.core.Enemy;
public class EnemyCombatantAdapter implements Combatant {
    private final Enemy enemy;
    public EnemyCombatantAdapter(Enemy enemy) {
        this.enemy = enemy;
    }
    @Override
    public String getName() {
        return enemy.getName();
    }
    @Override
    public int getHp() {
        return enemy.getHealth();
    }
    @Override
    public int getAttackDamage() {
        return enemy.getAttackDamage();
    }
    @Override
    public void takeDamage(int amount) {
        enemy.takeDamage();
    }
    @Override
    public boolean isAlive() {
        return enemy.getHealth() > 0;
    }
}