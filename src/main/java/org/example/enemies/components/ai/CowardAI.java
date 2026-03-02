package org.example.enemies.components.ai;

import org.example.enemies.core.AIBehavior;
public class CowardAI implements AIBehavior {
    @Override
    public String getType() {
        return "COWARD";
    }
    @Override
    public String decideAction() {
        return "Tries to run away if health is low.";
    }
}
