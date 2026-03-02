package org.example.enemies.components.abilities;

import org.example.enemies.core.Ability;
public class FireballAbility implements Ability {
    @Override
    public String getName() {
        return "Fireball";
    }
    @Override
    public void use() {
        System.out.println("🔥 Casts Fireball!");
    }
}