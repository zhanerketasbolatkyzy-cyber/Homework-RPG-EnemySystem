package org.example.enemies.components;

import org.example.enemies.core.Ability;

public class ShadowStrikeAbility implements Ability {
    @Override
    public String getName() {
        return "Shadow Strike";
    }
    @Override
    public void use() {
        System.out.println("🌑 Uses Shadow Strike!");
    }
}