import java.util.Scanner;
class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}
class Reservation {
    boolean[] seats = new boolean[6];

    void reserveSeat(int seatNo)
            throws SeatAlreadyBookedException {

        if (seatNo < 1 || seatNo > 5) {
            throw new IllegalArgumentException(
                "Invalid seat number! Choose between 1 and 5."
            );
        }

        if (seats[seatNo]) {
            throw new SeatAlreadyBookedException(
                "Seat " + seatNo + " is already booked!"
            );
        }

        seats[seatNo] = true;
        System.out.println(
            "Seat " + seatNo + " reserved successfully!"
        );
    }
}
public class RailwayReservation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        boolean running = true;

        while (running) {
            try {
                System.out.println("\nRAILWAY RESERVATION SYSTEM");
                System.out.println("1. Reserve Seat");
                System.out.println("2. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();

                if (choice == 1) {
                    System.out.print("Enter seat number (1-5): ");
                    int seatNo = sc.nextInt();

                    r.reserveSeat(seatNo);

                } else if (choice == 2) {
                    running = false;
                    System.out.println("Exiting system...");

                } else {
                    System.out.println("Invalid choice!");
                }

            }
            catch (SeatAlreadyBookedException e) {
                System.out.println("Booking Error: " + e.getMessage());
            }
            catch (IllegalArgumentException e) {
                System.out.println("Invalid Input: " + e.getMessage());
            }
            catch (java.util.InputMismatchException e) {
                System.out.println("Error: Please enter numbers only!");
                sc.nextLine();
            }
            finally {
                System.out.println("Transaction completed.");
            }
        }

        System.out.println("Thank you for using Railway Reservation System!");
        sc.close();
    }
}
