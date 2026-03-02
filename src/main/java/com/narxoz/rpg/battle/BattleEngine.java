package com.narxoz.rpg.battle;

import com.narxoz.rpg.adapter.Combatant;
public class BattleEngine {
    private static final BattleEngine INSTANCE = new BattleEngine();
    private BattleEngine() {}
    public static BattleEngine getInstance() {
        return INSTANCE;
    }
    public Combatant fight(Combatant a, Combatant b) {
        System.out.println("=== BATTLE START ===");
        System.out.println(a.getName() + " vs " + b.getName());
        int round = 1;
        while (a.isAlive() && b.isAlive()) {
            System.out.println("\n-- Round " + round + " --");
            int dmgA = a.getAttackDamage();
            b.takeDamage(dmgA);
            System.out.println(a.getName() + " hits for " + dmgA + " | " + b.getName() + " HP=" + b.getHp());
            if (!b.isAlive()) break;
            int dmgB = b.getAttackDamage();
            a.takeDamage(dmgB);
            System.out.println(b.getName() + " hits for " + dmgB + " | " + a.getName() + " HP=" + a.getHp());
            round++;
        }
        Combatant winner = a.isAlive() ? a : b;
        System.out.println("\n=== WINNER: " + winner.getName() + " ===");
        return winner;
    }
}