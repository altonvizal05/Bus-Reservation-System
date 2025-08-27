package busresv;

import java.sql.Date;

public class Booking {
	private int bookingId;
    private int busId;
    private int passengerId;
    private Date travelDate;

    public Booking(int bookingId, int busId, int passengerId, Date travelDate) {
        this.bookingId = bookingId;
        this.busId = busId;
        this.passengerId = passengerId;
        this.travelDate = travelDate;
    }

    public int getBookingId() {
    	return bookingId; 
    }
    public int getBusId() {
    	return busId; 
    }
    public int getPassengerId() {
    	return passengerId;
    }
    public Date getTravelDate() {
    	return travelDate;
    }
	

}
