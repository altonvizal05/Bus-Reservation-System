package busresv;

import java.sql.*;

public class PassengerDAO {
    private Connection con;

    public PassengerDAO(Connection con) {
        this.con = con;
    }

    public void addPassenger(String name, int age, String gender) {
        try {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO passenger (name, age, gender) VALUES (?, ?, ?)",
                Statement.RETURN_GENERATED_KEYS
            );
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                System.out.println("Passenger added with ID: " + rs.getInt(1));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean passengerExists(int passengerId) {
        try {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM passenger WHERE passenger_id = ?");
            ps.setInt(1, passengerId);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public void showPassengers() {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM passenger");
            while (rs.next()) {
                System.out.println("Passenger ID: " + rs.getInt("passenger_id") +", Name: " + rs.getString("name") +
                                   ", Age: " + rs.getInt("age") + ", Gender: " + rs.getString("gender"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
