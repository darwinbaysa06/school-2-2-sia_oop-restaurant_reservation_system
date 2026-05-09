import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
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
            switch(choice){
                case 'a':
                    // View reservations logic
                    viewReservations();
                    break;
                case 'b':
                    // Make reservation logic
                    makeReservation();
                    break;
                case 'c':
                    // Delete reservation logic
                    deleteReservation();
                    break;
                case 'd':
                    // Generate report logic
                    generateReport();
                    break;
                case 'e':
                    System.out.println("Thank you!");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    public static void viewReservations(){
        // Logic to view all reservations
    }
    public static void makeReservation(){
        // Logic to make a reservation
    }
    public static void deleteReservation(){
        // Logic to delete a reservation
    }
    public static void generateReport(){
        System.out.println("------------------------------------------------------------------------------------------------------------------------");
        System.out.println("\t\t\t\t\t\t\tREPORT  ");
        System.out.println("#\tName\t\tDate\t\tTime\t\tName\t\tAdults\tChildren\t\tSubtotal");
        System.out.println("\n....................................................nothing follows....................................................");
        System.out.println("-------------------------------------------------------------------------------------------------------------------------");
    }
}
