import java.util.ArrayList;
import java.util.Scanner;

// Parent Class
class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

// Child Class
class Passenger extends Person {
    int pnr;
    String source;
    String destination;

    Passenger(String name, int age, int pnr,
              String source, String destination) {

        super(name, age);
        this.pnr = pnr;
        this.source = source;
        this.destination = destination;
    }

    void displayTicket() {
        System.out.println("\n----- PASSENGER TICKET -----");
        System.out.println("PNR Number: " + pnr);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Source: " + source);
        System.out.println("Destination: " + destination);
        System.out.println("Fare: Rs.250");
        System.out.println("----------------------------");
    }
}

// Main Class
public class RailwayReservation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Stores all passengers
        ArrayList<Passenger> passengers =
                new ArrayList<>();

        int nextPnr = 1001;
        int choice;

        do {
            System.out.println("\n===== RAILWAY RESERVATION =====");
            System.out.println("1. Add Passenger");
            System.out.println("2. View All Passengers");
            System.out.println("3. Search Passenger");
            System.out.println("4. Cancel Ticket");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // ADD PASSENGER
                case 1:

                    System.out.print("Enter Passenger Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Source: ");
                    String source = sc.nextLine();

                    System.out.print("Enter Destination: ");
                    String destination = sc.nextLine();

                    Passenger p = new Passenger(
                            name, age, nextPnr,
                            source, destination
                    );

                    // Add without deleting old passengers
                    passengers.add(p);

                    System.out.println("\nTicket Booked Successfully!");
                    System.out.println("Your PNR: " + nextPnr);

                    nextPnr++;

                    System.out.println("Total Passengers: "
                            + passengers.size());

                    break;

                // VIEW ALL PASSENGERS
                case 2:

                    if (passengers.isEmpty()) {
                        System.out.println("No Passengers Found!");
                    } else {

                        System.out.println("\nALL BOOKED PASSENGERS");

                        for (Passenger passenger : passengers) {
                            passenger.displayTicket();
                        }

                        System.out.println("Total Passengers: "
                                + passengers.size());
                    }

                    break;

                // SEARCH PASSENGER
                case 3:

                    System.out.print("Enter PNR Number: ");
                    int searchPnr = sc.nextInt();

                    boolean found = false;

                    for (Passenger passenger : passengers) {

                        if (passenger.pnr == searchPnr) {
                            passenger.displayTicket();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Passenger Not Found!");
                    }

                    break;

                // CANCEL PARTICULAR TICKET
                case 4:

                    System.out.print("Enter PNR to Cancel: ");
                    int cancelPnr = sc.nextInt();

                    boolean cancelled = false;

                    for (int i = 0; i < passengers.size(); i++) {

                        if (passengers.get(i).pnr == cancelPnr) {

                            passengers.remove(i);

                            System.out.println(
                                "Ticket Cancelled Successfully!"
                            );

                            cancelled = true;
                            break;
                        }
                    }

                    if (!cancelled) {
                        System.out.println("Ticket Not Found!");
                    }

                    break;

                // EXIT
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