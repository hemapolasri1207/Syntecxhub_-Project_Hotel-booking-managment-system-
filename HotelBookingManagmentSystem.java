import java.util.*;
public class HotelBookingManagmentSystem {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] rooms = {101, 102, 103, 104, 105};
        boolean[] booked = new boolean[5];
        String[] names = new String[5];

        int choice = 0;

        while (choice != 4) {

            System.out.println("\n---- Hotel Booking Menu ----");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            // input validation
            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                sc.next();
                continue;
            }

            choice = sc.nextInt();

            if (choice == 1) {
                // View rooms
                System.out.println("\nRoom Status:");
                for (int i = 0; i < rooms.length; i++) {
                    if (booked[i]) {
                        System.out.println("Room " + rooms[i] + " - Booked");
                    } else {
                        System.out.println("Room " + rooms[i] + " - Available");
                    }
                }
            }

            else if (choice == 2) {
                // Book room
                System.out.print("Enter room number: ");
                int r = sc.nextInt();

                int index = -1;

                for (int i = 0; i < rooms.length; i++) {
                    if (rooms[i] == r) {
                        index = i;
                        break;
                    }
                }

                if (index == -1) {
                    System.out.println("Invalid room number!");
                } else if (booked[index]) {
                    System.out.println("Room already booked!");
                } else {
                    sc.nextLine(); // clear buffer
                    System.out.print("Enter your name: ");
                    String name = sc.nextLine();

                    booked[index] = true;
                    names[index] = name;
  
                    
                    System.out.println("Room booked successfully.");

                }
            }

            else if (choice == 3) {
                // Cancel booking
                System.out.print("Enter room number: ");
                int r = sc.nextInt();

                int index = -1;

                for (int i = 0; i < rooms.length; i++) {
                    if (rooms[i] == r) {
                        index = i;
                        break;
                    }
                }

                if (index == -1) {
                    System.out.println("Invalid room number!");
                } else if (!booked[index]) {
                    System.out.println("Room is not booked!");
                } else {
                    System.out.println("Booking cancelled for " + names[index]);

                    booked[index] = false;
                    names[index] = null;
                }
            }

            else if (choice == 4) {
                System.out.println("Exiting... Thank you!");
            }

            else {
                System.out.println("Wrong choice!");
            }
        }

        sc.close();
}
}