import java.util.Scanner;
import java.util.ArrayList;
public class App {
    public static void main(String[] args) throws Exception {
        int reservationIdCounter = 1;
        Scanner scanner = new Scanner(System.in);
        ArrayList<Reservation> reservations = new ArrayList<Reservation>();
        while(true){
            System.out.println("RESTAURANT RESERVATION SYSTEM\n");
            System.out.println("System menu");
            System.out.println("a. View all Reservations");
            System.out.println("b. Make reservation");
            System.out.println("c. Delete reservation");
            System.out.println("d. Generate report");
            System.out.println("e. Exit");
            System.out.print("Choose an option: ");
            char choice = scanner.next().charAt(0);
            scanner.nextLine(); // Clear the newline after reading the character
            switch(choice){
                case 'a':
                    viewReservations(reservations, scanner);
                    break;
                case 'b':
                    reservationIdCounter = makeReservation(reservations, reservationIdCounter, scanner);
                    break;
                case 'c':
                    deleteReservation(reservations, scanner);
                    break;
                case 'd':
                    generateReport(reservations, scanner);
                    break;
                case 'e':
                    System.out.println("Thank you!");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.\n");
            }
        }
    }
    public static void viewReservations(ArrayList<Reservation> reservations, Scanner scanner){
        System.out.println("\n------------------------------------------------------------------------------------------------------------------------");
        System.out.println("\t\t\t\t\t\t\tRESERVATIONS  ");
        System.out.println("#\tDate\t\tTime\t\tName\t\t\tAdults\tChildren");
        for(int i = 0; i < reservations.size(); i++){
            Reservation r = reservations.get(i);
            System.out.println(r.id + "\t" + r.date + "\t" + r.time + "\t\t" + r.name + "\t\t" + r.adults + "\t" + r.children);
        }
        System.out.println("-------------------------------------------------------------------------------------------------------------------------\n");
    }
    public static int makeReservation(ArrayList<Reservation> reservations, int reservationIdCounter, Scanner scanner){
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter date: ");
        String date = scanner.nextLine();
        System.out.print("Enter time: ");
        String time = scanner.nextLine();
        System.out.print("Enter number of adults: ");
        int adults = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter number of children: ");
        int children = Integer.parseInt(scanner.nextLine());

        if (adults + children == 0) {
            System.out.println("Number of adults and children cannot be negative or zero. Reservation not created.");
            return reservationIdCounter; 
        }
        reservations.add(new Reservation(reservationIdCounter, name, date, time, adults, children));
        System.out.println("Reservation created successfully.\n");
        return reservationIdCounter + 1;
    }
    public static void deleteReservation(ArrayList<Reservation> reservations, Scanner scanner){
        System.out.print("Enter reservation ID to delete: ");
        int reservationId = Integer.parseInt(scanner.nextLine());
        boolean found = false;
        for(int i = 0; i < reservations.size(); i++){
            if(reservations.get(i).id == reservationId){
                reservations.remove(i);
                System.out.println("Reservation deleted successfully.\n");
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("Reservation ID not found. Try again.\n");
        }
    }
    public static void generateReport(ArrayList<Reservation> reservations, Scanner scanner){
        System.out.println("\n------------------------------------------------------------------------------------------------------------------------");
        System.out.println("\t\t\t\t\t\t\tREPORT  ");
        System.out.println("#\tDate\t\tTime\t\tName\t\t\tAdults\tChildren\tSubtotal");
        for(int i = 0; i < reservations.size(); i++){
            Reservation r = reservations.get(i);
            System.out.println(r.id + "\t" + r.date + "\t" + r.time + "\t\t" + r.name + "\t\t" + r.adults + "\t" + r.children + "\t\t" + r.subtotal);
        }


        int totalAdults = 0;
        int totalChildren = 0;
        for(Reservation r : reservations){
            totalAdults += r.adults;
            totalChildren += r.children;
        }
        System.out.println("\nTotal Adults: " + totalAdults);
        System.out.println("Total Children: " + totalChildren);
        double totalRevenue = 0;
        for(Reservation r : reservations){
            totalRevenue += r.subtotal;
        }
        System.out.println("Total Revenue: $" + totalRevenue);

        System.out.println("\n....................................................nothing follows....................................................");
        System.out.println("-------------------------------------------------------------------------------------------------------------------------\n");
    }
}
