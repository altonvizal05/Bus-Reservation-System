package busresv;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class BookingDAO {
	Connection con;

    public BookingDAO(Connection con) {
        this.con = con;
    }

    public boolean bookSeat(int busId, int passengerId, Date date) {
        try {
            PreparedStatement ps = con.prepareStatement("INSERT INTO booking (bus_id, passenger_id, travel_date) VALUES (?, ?, ?)");
            ps.setInt(1, busId);
            ps.setInt(2, passengerId);
            ps.setDate(3, date);
            ps.executeUpdate();
            return true;
        } catch (Exception e) { 
        	e.printStackTrace();
            return false;
         }
    }

    public boolean cancelBooking(int bookingId) {
        try {
            PreparedStatement ps = con.prepareStatement("DELETE FROM booking WHERE booking_id = ?");
            ps.setInt(1, bookingId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    public void showBookings() {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM booking");
            while (rs.next()) {
                System.out.println("Booking ID: " + rs.getInt("booking_id") + ", Bus ID: " + rs.getInt("bus_id") + 
                		", Passenger ID: " + rs.getInt("passenger_id") + ", Date: " + rs.getDate("travel_date"));
                
            }
        } catch (Exception e) {
        	e.printStackTrace();
        }
    }

}
