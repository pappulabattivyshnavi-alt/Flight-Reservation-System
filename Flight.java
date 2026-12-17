
import java.util.Scanner;

public class FlightReservation {

    static String passengerName;
    static String flightName;
    static int seatNumber;
    static boolean booked = false;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== FLIGHT RESERVATION SYSTEM =====");
            System.out.println("1. View Flights");
            System.out.println("2. Book Flight");
            System.out.println("3. View Booking");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Flights:");
                    System.out.println("1. Air India");
                    System.out.println("2. IndiGo");
                    System.out.println("3. Vistara");
                    break;

                case 2:
                    if (!booked) {

                        System.out.print("Enter Passenger Name: ");
                        passengerName = sc.nextLine();

                        System.out.println("Select Flight:");
                        System.out.println("1. Air India");
                        System.out.println("2. IndiGo");
                        System.out.println("3. Vistara");

                        int flightChoice = sc.nextInt();

                        switch (flightChoice) {
                            case 1:
                                flightName = "Air India";
                                break;
                            case 2:
                                flightName = "IndiGo";
                                break;
                            case 3:
                                flightName = "Vistara";
                                break;
                            default:
                                flightName = null;
                                System.out.println("Invalid Flight!");
                        }

                        if (flightName != null) {
                            System.out.print("Enter Seat Number: ");
                            seatNumber = sc.nextInt();

                            if (seatNumber > 0 && seatNumber <= 50) {
                                booked = true;
                                System.out.println("Flight Booked Successfully!");
                            } else {
                                System.out.println("Invalid Seat Number!");
                            }
                        }

                    } else {
                        System.out.println("Booking Already Exists!");
                    }
                    break;

                case 3:
                    if (booked) {
                        System.out.println("\nPassenger: " + passengerName);
                        System.out.println("Flight: " + flightName);
                        System.out.println("Seat Number: " + seatNumber);
                    } else {
                        System.out.println("No Booking Found!");
                    }
                    break;

                case 4:
                    if (booked) {
                        booked = false;
                        System.out.println("Booking Cancelled Successfully!");
                    } else {
                        System.out.println("No Booking to Cancel!");
                    }
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
