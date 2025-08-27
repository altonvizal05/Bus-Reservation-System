package busresv;

import java.sql.*;
import java.sql.Date;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        try (Connection con = DbConnection.getConnection()) {
            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            Scanner sc = new Scanner(System.in);
            BusDAO busDAO = new BusDAO(con);
            BookingDAO bookingDAO = new BookingDAO(con);
            PassengerDAO passengerDAO = new PassengerDAO(con);

            while (true) {
                System.out.println("\n<<< Bus Reservation System >>> ");
                System.out.println("1. Show all buses");
                System.out.println("2. Add a new bus");
                System.out.println("3. Book a seat");
                System.out.println("4. Cancel a booking");
                System.out.println("5. Show all bookings");
                System.out.println("6. Show all passengers");
                System.out.println("7. Exit");
                System.out.print("Enter choice: ");

                int choice;
                try {
                    choice = sc.nextInt();
                } catch (Exception e) {
                    System.out.println("Invalid input! Please enter a number.");
                    sc.nextLine(); 
                    continue;
                }

                sc.nextLine(); 

                switch (choice) {
                    case 1:
                        for (Bus b : busDAO.getAllBuses())
                            System.out.println(b);
                        break;

                    case 2:
                        System.out.print("Bus Name: ");
                        String name = sc.nextLine();
                        System.out.print("Driver Name: ");
                        String driver = sc.nextLine();
                        System.out.print("Source: ");
                        String src = sc.nextLine();
                        System.out.print("Destination: ");
                        String dest = sc.nextLine();
                        System.out.print("Duration: ");
                        String dur = sc.nextLine();
                        System.out.print("Total Seats: ");
                        int seats = sc.nextInt();
                        sc.nextLine(); 
                        busDAO.addBus(name, driver, src, dest, dur, seats);
                        System.out.println("Bus added successfully!");
                        break;

                    case 3:
                        System.out.print("Enter Bus ID: ");
                        int busId = sc.nextInt();
                        System.out.print("Enter Passenger ID: ");
                        int pid = sc.nextInt();
                        sc.nextLine();

                        if (!passengerDAO.passengerExists(pid)) {
                            System.out.println("Passenger not found! Please enter details to register:");
                            System.out.print("Name: ");
                            String pname = sc.nextLine();
                            System.out.print("Age: ");
                            int age = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Gender (M/F): ");
                            String gender = sc.nextLine();
                            passengerDAO.addPassenger(pname, age, gender);
                            System.out.println("Now re-enter booking with new Passenger ID.");
                            break;
                        }

                        System.out.print("Enter Travel Date (yyyy-mm-dd): ");
                        String dateStr = sc.nextLine();
                        Date date = Date.valueOf(dateStr);

                        if (bookingDAO.bookSeat(busId, pid, date))
                            System.out.println("Booking successful!");
                        else
                            System.out.println("Booking failed!");
                        break;

                    case 4:
                        System.out.print("Enter Booking ID to cancel: ");
                        int bid = sc.nextInt();
                        sc.nextLine(); 
                        if (bookingDAO.cancelBooking(bid))
                            System.out.println("Booking cancelled successfully!");
                        else
                            System.out.println("Booking ID not found!");
                        break;

                    case 5:
                        bookingDAO.showBookings();
                        break;

                    case 6:
                        passengerDAO.showPassengers();
                        break;

                    case 7:
                        System.out.println("Exiting...");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
