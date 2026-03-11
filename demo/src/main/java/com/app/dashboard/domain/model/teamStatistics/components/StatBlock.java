package com.app.dashboard.domain.model.teamStatistics.components;

public class StatBlock<T> {
    private final T home;
    private final T away;
    private final T total;

    public StatBlock(T home, T away, T total) {
        this.home = home;
        this.away = away;
        this.total = total;
    }

    public T getHome() {
        return home;
    }

    public T getAway() {
        return away;
    }

    public T getTotal() {
        return total;
    }

    
}
