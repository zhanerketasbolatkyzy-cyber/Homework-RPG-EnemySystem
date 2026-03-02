package edu.narxoz.galactic.RPG.characters;

public class GameCharacter {

    private String name;
    private int hp;
    private int attackDamage;
    public GameCharacter(String name, int hp, int attackDamage) {
        this.name = name;
        this.hp = hp;
        this.attackDamage = attackDamage;
    }
    public String getName() {
        return name;
    }
    public int getHp() {
        return hp;
    }
    public int getAttackDamage() {
        return attackDamage;
    }
    public void takeDamage(int dmg) {
        hp -= dmg;
        if (hp < 0) hp = 0;
    }
}