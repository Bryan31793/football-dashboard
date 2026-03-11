package com.app.dashboard.domain.model.teamStatistics;

import com.app.dashboard.domain.model.team.Team;
import com.app.dashboard.domain.model.teamStatistics.components.FixturesStats;
import com.app.dashboard.domain.model.teamStatistics.components.GoalsStats;

public class TeamStatisticsRoot {
    private final Team team;
    private final FixturesStats fixtures;
    private final GoalsStats goals;

    public TeamStatisticsRoot(Team team, FixturesStats fixtures, GoalsStats goals) {
        this.team = team;
        this.fixtures = fixtures;
        this.goals = goals;
    }

    public Team getTeam() {
        return team;
    }
    public FixturesStats getFixtures() {
        return fixtures;
    }
    public GoalsStats getGoals() {
        return goals;
    }

    
}
