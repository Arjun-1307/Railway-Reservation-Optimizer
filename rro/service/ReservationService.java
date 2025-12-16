package com.klu.rro.service;

import com.klu.rro.model.*;
import com.klu.rro.strategy.*;
import com.klu.rro.observer.*;
import com.klu.rro.io.*;
import com.klu.rro.exception.*;

import java.io.IOException;
import java.util.*;

public class ReservationService {

    private Coach coach;
    private List<Passenger> allPassengers;
    private ChartService chartService;
    private AllocationStrategy strategy;

    public ReservationService() {
        this.coach = new Coach(10);
        this.allPassengers = new ArrayList<>();
        this.chartService = new ChartService();
        this.strategy = new DefaultAllocation();
    }

    public void loadPassengers(String file) throws IOException {
        PassengerReader rdr = new PassengerReader();
        List<Passenger> list = rdr.read(file);
        allPassengers.addAll(list);
    }

    public String book(Passenger p) {
        try {
            if (p.getAge() < 5) {
                throw new InvalidAgeException(
                    "Children below 5 years are no need to buy ticket"
                );
            }

            strategy.allocate(coach, p);
            allPassengers.add(p);
            chartService.notifyObservers(coach);
            return p.getStatus();

        } catch (InvalidAgeException e) {
            return e.getMessage();
        } catch (NoSeatsAvailableException e) {
            return "Booking failed: " + e.getMessage();
        }
    }

    public boolean cancel(String passengerId) {
        try {
            coach.cancel(passengerId);
            chartService.notifyObservers(coach);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void exportChart(String outFile) throws IOException {
        new ChartWriter().writeChart(coach, outFile);
        System.out.println("Chart exported.");
    }

    public void showStatistics() {
        long cnf = Arrays.stream(coach.getBerths())
                .filter(b -> b.getOccupant() != null).count();

        System.out.println("Confirmed: " + cnf);
        System.out.println("RAC: " + coach.getRacQueue().size());
        System.out.println("Waitlist: " + coach.getWaitList().size());
    }
    
}