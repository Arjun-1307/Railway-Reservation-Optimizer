package com.klu.rro.io;

import java.io.*;
import java.util.*;
import java.time.LocalDate;

import com.klu.rro.model.Passenger;

public class PassengerReader {

    public List<Passenger> read(String path) throws IOException {
        List<Passenger> list = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(path));

        String line;
        br.readLine(); // skip header

        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");

            String id = parts[0];
            String name = parts[1];
            int age = Integer.parseInt(parts[2]);
            String pref = parts[3];

           
            LocalDate date = (parts.length >= 5)
                    ? LocalDate.parse(parts[4])
                    : LocalDate.now();

            Passenger p = new Passenger(id, name, age, pref, date);
            list.add(p);
        }

        br.close();
        return list;
    }
}