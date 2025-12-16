package com.klu.rro.strategy;

import com.klu.rro.model.*;
import com.klu.rro.exception.*;

public class DefaultAllocation implements AllocationStrategy {
    @Override
    public int allocate(Coach coach, Passenger p) throws NoSeatsAvailableException {
        return coach.allocateBerth(p);
    }
}