package org.example.enemies.core;

public class BossPhase {
    private final String name;
    private final int triggerHpPercent;
    private final double damageMultiplier;
    private final double defenseMultiplier;
    public BossPhase(String name, int triggerHpPercent, double damageMultiplier, double defenseMultiplier) {
        this.name = name;
        this.triggerHpPercent = triggerHpPercent;
        this.damageMultiplier = damageMultiplier;
        this.defenseMultiplier = defenseMultiplier;
    }
    public String getName() {
        return name;
    }
    public int getTriggerHpPercent() {
        return triggerHpPercent;
    }
    public double getDamageMultiplier() {
        return damageMultiplier;
    }
    public double getDefenseMultiplier() {
        return defenseMultiplier;
    }
    @Override
    public String toString() {
        return "BossPhase{" +
                "name='" + name + '\'' +
                ", triggerHpPercent=" + triggerHpPercent +
                ", damageMultiplier=" + damageMultiplier +
                ", defenseMultiplier=" + defenseMultiplier +
                '}';
    }
}
