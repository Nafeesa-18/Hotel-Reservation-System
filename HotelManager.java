import java.io.*;
import java.util.*;

public class HotelManager {

    private final String ROOM_FILE = "rooms.txt";
    private final String BOOKING_FILE = "bookings.txt";

    // View Available Rooms
    public void viewRooms() {
        try (BufferedReader br = new BufferedReader(new FileReader(ROOM_FILE))) {

            String line;

            System.out.println("\nAvailable Rooms:");

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if (data[3].equalsIgnoreCase("true")) {

                    System.out.println(
                            "Room ID: " + data[0] +
                            " | Category: " + data[1] +
                            " | Price: ₹" + data[2]);
                }
            }

        } catch (Exception e) {
            System.out.println("Error reading rooms.");
        }
    }

    // Book Room
    public void bookRoom(String customerName, int roomId, String paymentMethod) {

        try {

            List<String> rooms = new ArrayList<>();
            BufferedReader br = new BufferedReader(new FileReader(ROOM_FILE));

            String line;
            boolean roomFound = false;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if (Integer.parseInt(data[0]) == roomId &&
                        data[3].equalsIgnoreCase("true")) {

                    data[3] = "false";
                    roomFound = true;

                    line = String.join(",", data);
                }

                rooms.add(line);
            }

            br.close();

            if (!roomFound) {
                System.out.println("Room not available.");
                return;
            }

            BufferedWriter bw = new BufferedWriter(new FileWriter(ROOM_FILE));

            for (String room : rooms) {
                bw.write(room);
                bw.newLine();
            }

            bw.close();

            int bookingId = (int) (Math.random() * 1000);

            BufferedWriter bookingWriter =
                    new BufferedWriter(new FileWriter(BOOKING_FILE, true));

            bookingWriter.write(
                    bookingId + "," +
                    customerName + "," +
                    roomId + "," +
                    paymentMethod);

            bookingWriter.newLine();
            bookingWriter.close();

            System.out.println("\nPayment Successful!");
            System.out.println("Booking Confirmed!");
            System.out.println("Booking ID: " + bookingId);

        } catch (Exception e) {
            System.out.println("Booking Failed.");
        }
    }

    // Cancel Booking
    public void cancelBooking(int bookingId) {

        try {

            List<String> bookings = new ArrayList<>();

            BufferedReader br =
                    new BufferedReader(new FileReader(BOOKING_FILE));

            String line;
            int roomId = -1;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if (Integer.parseInt(data[0]) == bookingId) {

                    roomId = Integer.parseInt(data[2]);

                } else {
                    bookings.add(line);
                }
            }

            br.close();

            BufferedWriter bw =
                    new BufferedWriter(new FileWriter(BOOKING_FILE));

            for (String booking : bookings) {
                bw.write(booking);
                bw.newLine();
            }

            bw.close();

            List<String> rooms = new ArrayList<>();

            br = new BufferedReader(new FileReader(ROOM_FILE));

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if (Integer.parseInt(data[0]) == roomId) {

                    data[3] = "true";
                    line = String.join(",", data);
                }

                rooms.add(line);
            }

            br.close();

            bw = new BufferedWriter(new FileWriter(ROOM_FILE));

            for (String room : rooms) {
                bw.write(room);
                bw.newLine();
            }

            bw.close();

            System.out.println("Booking Cancelled Successfully!");

        } catch (Exception e) {
            System.out.println("Cancellation Failed.");
        }
    }

    // View Bookings
    public void viewBookings() {

        try (BufferedReader br =
                     new BufferedReader(new FileReader(BOOKING_FILE))) {

            String line;

            System.out.println("\nBooking Details:");

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                System.out.println(
                        "Booking ID: " + data[0] +
                        " | Customer: " + data[1] +
                        " | Room ID: " + data[2] +
                        " | Payment: " + data[3]);
            }

        } catch (Exception e) {
            System.out.println("No bookings found.");
        }
    }
}