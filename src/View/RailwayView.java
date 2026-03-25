package View;

import Controller.RailwayReservation;
import Model.Passenger;
import Model.Booking;
import java.util.*;

public class RailwayView {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RailwayReservation rr = new RailwayReservation();

        while (true) {
            System.out.println("Enter 1 for Booking\n2 for Availability\n3 for Cancellation\n4 for Chart\n5 for Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Enter Passenger Age: ");
                int age = sc.nextInt();
                System.out.print("Enter Passenger Name: ");
                String name = sc.next();
                System.out.print("Enter Coach Type (AC/Non-AC/Seater): ");
                String coachType = sc.next();

                Passenger p = new Passenger(age, name);
                Booking b = rr.bookTicket(p, coachType);
                if (b != null) {
                    if (b.isWaiting()) System.out.println("Added to waiting list. Booking ID: " + b.getBookingId());
                    else System.out.println("Confirmed! Seat No: " + b.getSeatNo() + ", Booking ID: " + b.getBookingId());
                } else {
                    System.out.println("No seats or waiting available.");
                }

            } else if (ch == 2) {
                System.out.print("Enter Coach Type: ");
                String coachType = sc.next();
                rr.checkAvailability(coachType);

            } else if (ch == 3) {
                System.out.print("Enter Booking ID to cancel: ");
                int bid = sc.nextInt();
                if (rr.cancelTicket(bid)) System.out.println("Cancelled successfully.");
                else System.out.println("Booking ID not found.");

            } else if (ch == 4) {
                rr.prepareChart();

            } else {
                break;
            }
        }
        sc.close();
    }
}