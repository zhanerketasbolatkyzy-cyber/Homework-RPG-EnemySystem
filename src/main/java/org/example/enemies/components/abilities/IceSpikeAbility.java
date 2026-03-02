package org.example.enemies.components.abilities;

import org.example.enemies.core.Ability;

public class IceSpikeAbility implements Ability {
    @Override
    public String getName() {
        return "Ice Spike";
    }
    @Override
    public void use() {
        System.out.println("❄️ Launches Ice Spike!");
    }
}