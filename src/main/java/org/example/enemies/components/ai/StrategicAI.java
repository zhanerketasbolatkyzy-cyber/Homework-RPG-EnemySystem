package org.example.enemies.components.ai;

import org.example.enemies.core.AIBehavior;
public class StrategicAI implements AIBehavior {
    @Override
    public String getType() {
        return "STRATEGIC";
    }
    @Override
    public String decideAction() {
        return "Analyzes and uses the best ability.";
    }
}