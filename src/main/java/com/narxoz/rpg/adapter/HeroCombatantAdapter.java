package com.narxoz.rpg.adapter;

import edu.narxoz.galactic.RPG.characters.GameCharacter;
public class HeroCombatantAdapter implements Combatant {
    private final GameCharacter hero;
    public HeroCombatantAdapter(GameCharacter hero) {
        this.hero = hero;
    }
    @Override
    public String getName() {
        return hero.getName();
    }
    @Override
    public int getHp() {
        return hero.getHp();
    }
    @Override
    public int getAttackDamage() {
        return hero.getAttackDamage();
    }
    @Override
    public void takeDamage(int amount) {
        hero.takeDamage(amount);
    }
    @Override
    public boolean isAlive() {
        return hero.getHp() > 0;
    }
}