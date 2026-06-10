import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HotelManager manager = new HotelManager();

        while (true) {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Booking Details");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    manager.viewRooms();
                    break;

                case 2:
                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Room ID: ");
                    int roomId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Payment Method (Cash/Card/UPI): ");
                    String payment = sc.nextLine();

                    manager.bookRoom(name, roomId, payment);
                    break;

                case 3:

                    System.out.print("Enter Booking ID: ");
                    int bookingId = sc.nextInt();

                    manager.cancelBooking(bookingId);
                    break;

                case 4:
                    manager.viewBookings();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}