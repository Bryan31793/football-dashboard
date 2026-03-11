package com.app.dashboard.infrastructure.api.dto;

import com.app.dashboard.infrastructure.api.dto.TeamStatisticsDTO.ResponseDto.FixturesDto.StatBlockDto;
import com.fasterxml.jackson.annotation.JsonProperty;


public class TeamStatisticsDTO {
    @JsonProperty("response")
    private ResponseDto response;

    public ResponseDto getResponse() { return response; }
    
    public static class ResponseDto {

        @JsonProperty("team")
        private TeamDto team;

        @JsonProperty("fixtures")
        private FixturesDto fixtures;

        @JsonProperty("goals")
        private GoalsDto goals;

        public TeamDto getTeam() { return team; }
        public FixturesDto getFixtures() { return fixtures; }
        public GoalsDto getGoals() {return goals; }

        public static class TeamDto {
            @JsonProperty("id")
            private int id;

            @JsonProperty("name")
            private String name;

            @JsonProperty("logo")
            private String logo;

            public int getId() { return id; }
            public String getName() { return name; }
            public String getLogo() {return logo; }
        }

        public static class FixturesDto {

            @JsonProperty("played")
            private StatBlockDto played;

            @JsonProperty("wins")
            private StatBlockDto wins;

            @JsonProperty("draws")
            private StatBlockDto draws;

            @JsonProperty("loses")
            private StatBlockDto loses;  

            public StatBlockDto getPlayed() { return played; }
            public StatBlockDto getWins() { return wins; }
            public StatBlockDto getDraws() { return draws; }
            public StatBlockDto getLoses() { return loses; }

            public static class StatBlockDto {
                @JsonProperty("home")
                private int home;

                @JsonProperty("away")
                private int away;

                @JsonProperty("total")
                private int total;

                public int getHome() { return home; }
                public int getAway() { return away; }
                public int getTotal() { return total; }
            }

        }

        public static class GoalsDto {

            @JsonProperty("for")
            private ForDto goalsFor;

            public ForDto getFor() { return goalsFor; }

            public static class ForDto {

                @JsonProperty("total")
                private StatBlockDto total;

                @JsonProperty("average")
                private StatBlockDoubleDto average;

                public StatBlockDto getTotal() { return total; }
                public StatBlockDoubleDto getAverage() {return average; }

                public static class StatBlockDoubleDto {
                    @JsonProperty("home")
                    private double home;

                    @JsonProperty("away")
                    private double away;

                    @JsonProperty("total")
                    private double total;

                    public double getHome() { return home; }
                    public double getAway() { return away; }
                    public double getTotal() { return total; }
                }
            }
        }
    }
}
