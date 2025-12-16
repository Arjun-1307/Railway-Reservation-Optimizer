package com.klu.rro.model;

import java.util.*;
import com.klu.rro.exception.*;

public class Coach {
    private Berth[] berths;
    private Queue<Passenger> racQueue;
    private Queue<Passenger> waitList;
    public static final int RAC_LIMIT = 5;
    public static final int WL_LIMIT = 5;

    public Coach(int berthCount) {
        berths = new Berth[berthCount];
        String[] types = {"LB", "UB", "SL", "SU"};

        for (int i = 0; i < berthCount; i++) {
            berths[i] = new Berth("B" + (i+1), types[i % types.length]);
        }

        racQueue = new LinkedList<>();
        waitList = new LinkedList<>();
    }

    public Berth[] getBerths() { return berths; }
    public Queue<Passenger> getRacQueue() { return racQueue; }
    public Queue<Passenger> getWaitList() { return waitList; }

  
    public int allocateBerth(Passenger p) throws NoSeatsAvailableException {
        for (int i = 0; i < berths.length; i++) {
            if (berths[i].isAvailable() &&
                berths[i].getType().equals(p.getBerthPreference())) {
                berths[i].assign(p);
                p.setStatus("CONFIRMED");
                return i;
            }
        }

        for (int i = 0; i < berths.length; i++) {
            if (berths[i].isAvailable()) {
                berths[i].assign(p);
                p.setStatus("CONFIRMED");
                return i;
            }
        }

        if (racQueue.size() < RAC_LIMIT) {
            racQueue.add(p);
            p.setStatus("RAC");
            return -1;
        }

        if (waitList.size() < WL_LIMIT) {
            waitList.add(p);
            p.setStatus("WAITING LIST");
            return -1;
        }

        throw new NoSeatsAvailableException("All seats, RAC, WAITING LIST full");
    }

    
    public void cancel(String passengerId)
            throws InvalidCancellationException {

        for (Berth b : berths) {
            if (b.getOccupant() != null &&
                b.getOccupant().getId().equals(passengerId)) {

                b.free();
                reassignFromQueues();
                return;
            }
        }
        throw new InvalidCancellationException("Passenger not found");
    }

    public void reassignFromQueues() {
        if (!racQueue.isEmpty()) {
            Passenger nextRac = racQueue.poll();

            for (Berth b : berths) {
                if (b.isAvailable()) {
                    b.assign(nextRac);
                    nextRac.setStatus("CONFIRMED");

                    if (!waitList.isEmpty()) {
                        Passenger wl = waitList.poll();
                        wl.setStatus("RAC");
                        racQueue.add(wl);
                    }
                    break;
                }
            }
        }
    }
}