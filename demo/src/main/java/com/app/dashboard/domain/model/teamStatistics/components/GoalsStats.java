package com.app.dashboard.domain.model.teamStatistics.components;

public class GoalsStats {
    private final StatBlock<Integer> goals;
    private final StatBlock<Double> avgGoals;

    public GoalsStats(StatBlock<Integer> goals, StatBlock<Double> avgGoals) {
        this.goals = goals;
        this.avgGoals = avgGoals;
    }

    public StatBlock<Integer> getGoals() {
        return goals;
    }

    public StatBlock<Double> getAvgGoals() {
        return avgGoals;
    }

}
