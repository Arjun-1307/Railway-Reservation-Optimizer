package com.klu.rro.observer;

import com.klu.rro.model.Coach;

import java.util.ArrayList;
import java.util.List;

public class ChartService {
    private List<ChartObserver> observers = new ArrayList<>();

    public void addObserver(ChartObserver obs) {
        observers.add(obs);
    }

    public void notifyObservers(Coach coach) {
        for (ChartObserver obs : observers) {
            obs.update(coach);
        }
    }
}