package com.narxoz.rpg;

import com.narxoz.rpg.adapter.Combatant;
import com.narxoz.rpg.adapter.EnemyCombatantAdapter;
import com.narxoz.rpg.adapter.HeroCombatantAdapter;
import com.narxoz.rpg.battle.BattleEngine;
import edu.narxoz.galactic.RPG.characters.GameCharacter;
import edu.narxoz.galactic.RPG.characters.Warrior;
import org.example.enemies.core.Enemy;
import org.example.enemies.core.MobEnemy;
public class Main {
    public static void main(String[] args) {
        GameCharacter hero = createYourHeroHere();
        Enemy enemy = new MobEnemy("Goblin", 40, 9, 2, 5, null, null, null, null);
        Combatant heroC = new HeroCombatantAdapter(hero);
        Combatant enemyC = new EnemyCombatantAdapter(enemy);
        BattleEngine engine = BattleEngine.getInstance();
        engine.fight(heroC, enemyC);
    }
    private static GameCharacter createYourHeroHere() {
        return new Warrior("Arman");
    }
}