package busresv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class BusDAO {
	Connection con;

    public BusDAO(Connection con) {
        this.con = con;
    }

    public List<Bus> getAllBuses() {
        List<Bus> list = new ArrayList<>();
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM bus");
            while (rs.next()) {
                list.add(new Bus(
                    rs.getInt("bus_id"),
                    rs.getString("bus_name"),
                    rs.getString("driver_name"),
                    rs.getString("source"),
                    rs.getString("destination"),
                    rs.getString("duration"),
                    rs.getInt("total_seats")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public void addBus(String name, String driver, String source, String destination, String duration, int seats) {
        try {
            PreparedStatement ps = con.prepareStatement("INSERT INTO bus (bus_name, driver_name, source, destination, duration, total_seats) VALUES (?, ?, ?, ?, ?, ?)");
            ps.setString(1, name);
            ps.setString(2, driver);
            ps.setString(3, source);
            ps.setString(4, destination);
            ps.setString(5, duration);
            ps.setInt(6, seats);
            ps.executeUpdate();
            System.out.println("New bus added!");
        } catch (Exception e) {
        	e.printStackTrace();
        }
    }

}
