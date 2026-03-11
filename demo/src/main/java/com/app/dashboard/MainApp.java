package com.app.dashboard;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("Welcome to the Football Dashboard!");
        // Call the API client to fetch data
        com.app.dashboard.infrastructure.api.client.FootballApiClient.call("teams/statistics?league=39&team=33&season=2024");
    }
}
