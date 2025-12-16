package com.klu.rro.main;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import java.util.Scanner;
import com.klu.rro.service.*;
import com.klu.rro.model.Passenger;

public class MainApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ReservationService service = new ReservationService();

        while (true) {
            System.out.println("RAILWAY RESERVATION OPTIMIZER");
    System.out.println("1. Book Ticket");
    System.out.println("2. Cancel Ticket");
    System.out.println("3. Show Statistics");
    System.out.println("4. Export Chart");
    System.out.println("5. Exit");
    System.out.print("Enter option: ");

    int ch = sc.nextInt();
    sc.nextLine();
   

    switch (ch) {
    case 1:
        try {
            System.out.print("Enter ID: ");
            String id = sc.nextLine();

            System.out.print("Enter Name: ");
            String nm = sc.nextLine();

            System.out.print("Enter Age: ");   
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Preference (LB/UB/SL/SU): ");
            String pref = sc.nextLine();

            System.out.print("Enter Train Date (YYYY-MM-DD): ");
            LocalDate date = LocalDate.parse(sc.nextLine());

            Passenger p = new Passenger(id, nm, age, pref, date);
            System.out.println("Status: " + service.book(p));

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format!");
        }
        break;


        case 2:
            System.out.print("Enter Passenger ID to cancel: ");
            if (service.cancel(sc.nextLine()))
                System.out.println("Cancelled.");
            else
                System.out.println("Invalid passenger.");
            break;

        case 3:
            service.showStatistics();
            break;

        case 4:
            System.out.print("Enter output file: ");
            try {
                service.exportChart(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Export failed.");
            }
            break;

        case 6:
            System.out.println("Goodbye!");
                    sc.close();
                    return;
              
            }
        }
   }  
    
}