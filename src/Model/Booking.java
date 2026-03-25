package Model;

public class Booking {
    private int bookingId;
    private Passenger passenger;
    private String coachType;
    private int seatNo;
    private boolean waiting;

    public Booking(int bookingId, Passenger passenger, String coachType, int seatNo, boolean waiting) {
        this.bookingId = bookingId;
        this.passenger = passenger;
        this.coachType = coachType;
        this.seatNo = seatNo;
        this.waiting = waiting;
    }

    public int getBookingId() { 
        return bookingId; 
    }
    public Passenger getPassenger() { 
        return passenger; 
    }
    public String getCoachType() { 
        return coachType; 
    }
    public int getSeatNo() { 
        return seatNo; 
    }
    public boolean isWaiting() { 
        return waiting; 
    }
}