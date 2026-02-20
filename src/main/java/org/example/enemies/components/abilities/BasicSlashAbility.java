package org.example.enemies.components;

import org.example.enemies.core.Ability;
public class BasicSlashAbility implements Ability {
    @Override
    public String getName() {
        return "Basic Slash";
    }
    @Override
    public void use() {
        System.out.println("🗡️ Performs Basic Slash!");
    }
}