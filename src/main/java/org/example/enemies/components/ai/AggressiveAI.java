package org.example.enemies.components.ai;

import org.example.enemies.core.AIBehavior;
public class AggressiveAI implements AIBehavior {
    @Override
    public String getType() {
        return "AGGRESSIVE";
    }
    @Override
    public String decideAction() {
        return "Charges forward and attacks!";
    }
}