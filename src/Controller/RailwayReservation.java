package Controller;

import Model.*;
import java.util.*;

public class RailwayReservation {
    private Map<String, Coach> coaches = new HashMap<>();
    private int bookingCounter = 1;

    public RailwayReservation() {
        coaches.put("AC", new Coach("AC"));
        coaches.put("Non-AC", new Coach("Non-AC"));
        coaches.put("Seater", new Coach("Seater"));
    }

    public Booking bookTicket(Passenger passenger, String coachType) {
        Coach coach = coaches.get(coachType);
        if (coach == null) return null;

        if (coach.hasAvailability()) {
            Booking b = new Booking(bookingCounter++, passenger, coachType, coach.getBookings().size() + 1, false);
            coach.getBookings().add(b);
            return b;
        } else if (coach.hasWaitingAvailability()) {
            Booking b = new Booking(bookingCounter++, passenger, coachType, -1, true);
            coach.getWaitingList().add(b);
            return b;
        }
        return null;
    }

    public boolean cancelTicket(int bookingId) {
        for (Coach coach : coaches.values()) {
            Iterator<Booking> it = coach.getBookings().iterator();
            while (it.hasNext()) {
                Booking b = it.next();
                if (b.getBookingId() == bookingId) {
                    it.remove();
                    // Move first waiting passenger to confirmed
                    if (!coach.getWaitingList().isEmpty()) {
                        Booking wait = coach.getWaitingList().remove(0);
                        Booking confirmed = new Booking(wait.getBookingId(), wait.getPassenger(), coach.getType(), coach.getBookings().size() + 1, false);
                        coach.getBookings().add(confirmed);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public void checkAvailability(String coachType) {
        Coach coach = coaches.get(coachType);
        if (coach != null) {
            System.out.println(coachType + " - Seats left: " + (60 - coach.getBookings().size()) +
                               ", Waiting left: " + (10 - coach.getWaitingList().size()));
        }
    }

    public void prepareChart() {
        for (Coach coach : coaches.values()) {
            System.out.println("Coach: " + coach.getType());
            for (Booking b : coach.getBookings()) {
                System.out.println("Booking " + b.getBookingId() + " | Passenger: " + b.getPassenger().getName() +
                                   " | Seat: " + b.getSeatNo());
            }
            for (Booking b : coach.getWaitingList()) {
                System.out.println("Booking " + b.getBookingId() + " | Passenger: " + b.getPassenger().getName() +
                                   " | Waiting");
            }
        }
    }

    public Map<String, Coach> getCoaches() {
        return coaches;
    }
}