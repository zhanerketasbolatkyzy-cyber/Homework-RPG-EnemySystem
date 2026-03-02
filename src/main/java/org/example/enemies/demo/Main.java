package org.example.enemies.demo;

import org.example.enemies.builder.BossEnemyBuilder;
import org.example.enemies.core.BossPhase;
import org.example.enemies.builder.MobEnemyBuilder;
import org.example.enemies.core.Enemy;
import org.example.enemies.factory.EnemyComponentFactory;
import org.example.enemies.factory.FireEnemyFactory;
import org.example.enemies.core.BossEnemy;
import org.example.enemies.factory.IceEnemyFactory;
import org.example.enemies.factory.ShadowEnemyFactory;
import org.example.enemies.prototype.PrototypeRegistry;
public class Main {
    public static void main(String[] args) {
        EnemyComponentFactory fireFactory = new FireEnemyFactory();
        Enemy fireGoblinTemplate = new MobEnemyBuilder()
                .setName("Fire Goblin")
                .setStats(120, 25, 10, 30)
                .setElement(fireFactory.createElement())
                .setAbilities(fireFactory.createAbilities())
                .setLootTable(fireFactory.createLootTable())
                .setAI(fireFactory.createAIBehavior())
                .build();
        Enemy fireDragonBoss = new BossEnemyBuilder()
                .setName("Fire Dragon Boss")
                .setStats(50000, 500, 200, 50)
                .setElement(fireFactory.createElement())
                .setAbilities(fireFactory.createAbilities())
                .setLootTable(fireFactory.createLootTable())
                .setAI(fireFactory.createAIBehavior())
                .addPhase(new BossPhase("Phase 1: Awaken", 70, 1.0, 1.0))
                .addPhase(new BossPhase("Phase 2: Fury", 40, 1.3, 1.1))
                .addPhase(new BossPhase("Phase 3: Desperation", 15, 1.6, 1.2))
                .setEnrage(true, 20)
                .build();

        PrototypeRegistry registry = new PrototypeRegistry();
        registry.register("GOBLIN_TEMPLATE", fireGoblinTemplate);
        Enemy fastGoblin = registry.create("GOBLIN_TEMPLATE");
        System.out.println("\n=== Clone Variant #1 ===");
        System.out.println("Name: " + fastGoblin.getName());
        System.out.println("Element: " + fastGoblin.getElement());
        EnemyComponentFactory shadowFactory = new ShadowEnemyFactory();
        Enemy shadowGoblin = registry.create("GOBLIN_TEMPLATE");

        System.out.println("\n=== Clone Variant #2 ===");
        System.out.println("Name: " + shadowGoblin.getName());
        System.out.println("Element(before change): " + shadowGoblin.getElement());
        System.out.println("Shadow ability example: " + shadowFactory.createAbilities().get(0).getName());
        System.out.println("\n✅ Prototype works: registry.create() returned clones.");
        System.out.println("✅ Created boss: " + fireDragonBoss.getName());
        System.out.println(fireDragonBoss);

        PrototypeRegistry bossRegistry = new PrototypeRegistry();
        bossRegistry.register("DRAGON_BOSS_TEMPLATE", fireDragonBoss);

        Enemy iceClone = bossRegistry.create("DRAGON_BOSS_TEMPLATE");
        BossEnemy iceDragon = (BossEnemy) iceClone;
        EnemyComponentFactory iceFactory = new IceEnemyFactory();
        iceDragon.setName("Ice Dragon Boss");
        iceDragon.setElement(iceFactory.createElement());
        iceDragon.setAbilities(iceFactory.createAbilities());
        iceDragon.setLootTable(iceFactory.createLootTable());
        iceDragon.setAiBehavior(iceFactory.createAIBehavior());
        iceDragon.setStats(48000, 470, 240, 45);
        System.out.println("\n=== Boss Variant: ICE ===");
        System.out.println(iceDragon.getName() + " | " + iceDragon.getElement() + " | AI=" + iceDragon.getAiBehavior().getType());
        Enemy shadowClone = bossRegistry.create("DRAGON_BOSS_TEMPLATE");
        BossEnemy shadowDragon = (BossEnemy) shadowClone;
        EnemyComponentFactory shadowFactory2 = new ShadowEnemyFactory();
        shadowDragon.setName("Shadow Dragon Boss");
        shadowDragon.setElement(shadowFactory2.createElement());
        shadowDragon.setAbilities(shadowFactory2.createAbilities());
        shadowDragon.setLootTable(shadowFactory2.createLootTable());
        shadowDragon.setAiBehavior(shadowFactory2.createAIBehavior());
        shadowDragon.setStats(45000, 520, 180, 60);
        System.out.println("\n=== Boss Variant: SHADOW ===");
        System.out.println(shadowDragon.getName() + " | " + shadowDragon.getElement() + " | AI=" + shadowDragon.getAiBehavior().getType());
    }
}
