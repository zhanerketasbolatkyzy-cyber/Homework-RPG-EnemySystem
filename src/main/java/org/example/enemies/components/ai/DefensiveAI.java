package org.example.enemies.components.ai;

import org.example.enemies.core.AIBehavior;
public class DefensiveAI implements AIBehavior {
    @Override
    public String getType() {
        return "DEFENSIVE";
    }
    @Override
    public String decideAction() {
        return "Guards and waits for an opening.";
    }
}