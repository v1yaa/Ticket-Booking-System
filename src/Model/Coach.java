package Model;

import java.util.ArrayList;
import java.util.List;

public class Coach {
    private String type; // AC, Non-AC, Seater
    private int maxSeats = 60;
    private int waitingLimit = 10;
    private List<Booking> bookings = new ArrayList<>();
    private List<Booking> waitingList = new ArrayList<>();

    public Coach(String type) {
        this.type = type;
    }

    public String getType() { 
        return type; 
    }
    public List<Booking> getBookings() { 
        return bookings; 
    }
    public List<Booking> getWaitingList() { 
        return waitingList; 
    }

    public boolean hasAvailability() {
        return bookings.size() < maxSeats;
    }

    public boolean hasWaitingAvailability() {
        return waitingList.size() < waitingLimit;
    }
}