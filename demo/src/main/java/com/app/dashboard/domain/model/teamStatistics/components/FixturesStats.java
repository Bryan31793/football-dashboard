package com.app.dashboard.domain.model.teamStatistics.components;

public class FixturesStats {
    private final StatBlock<Integer> played;    //games played
    private final StatBlock<Integer> wins;  
    private final StatBlock<Integer> draws;
    private final StatBlock<Integer> loses;

    public FixturesStats(StatBlock<Integer> played, StatBlock<Integer> wins, 
        StatBlock<Integer> draws, StatBlock<Integer> loses) {
        this.played = played;
        this.wins = wins;
        this.draws = draws;
        this.loses = loses;
    }

    public StatBlock<Integer> getPlayed() {
        return played;
    }

    public StatBlock<Integer> getWins() {
        return wins;
    }

    public StatBlock<Integer> getDraws() {
        return draws;
    }

    public StatBlock<Integer> getLoses() {
        return loses;
    }    
}
