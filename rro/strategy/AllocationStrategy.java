package com.klu.rro.strategy;

import com.klu.rro.model.Coach;
import com.klu.rro.model.Passenger;
import com.klu.rro.exception.NoSeatsAvailableException;

public interface AllocationStrategy {
    int allocate(Coach coach, Passenger p) throws NoSeatsAvailableException;
}