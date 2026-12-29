import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ParkingLot parkingLot = new ParkingLot();

        // Create parking slots
        parkingLot.addSlot(new ParkingSlot(1, "Car"));
        parkingLot.addSlot(new ParkingSlot(2, "Car"));
        parkingLot.addSlot(new ParkingSlot(3, "Bike"));
        parkingLot.addSlot(new ParkingSlot(4, "Bike"));

        while (true) {

            System.out.println("\n===== PARKING SPACE ALLOCATION =====");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Vehicle Exit");
            System.out.println("3. View Parking Status");
            System.out.println("4. Search Vehicle");
            System.out.println("5. Exit Program");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter vehicle number: ");
                    String vehicleNumber = scanner.nextLine();

                    System.out.print("Enter vehicle type (Car/Bike): ");
                    String vehicleType = scanner.nextLine();

                    Vehicle vehicle =
                            new Vehicle(vehicleNumber, vehicleType);

                    parkingLot.parkVehicle(vehicle);
                    break;

                case 2:

                    System.out.print("Enter vehicle number: ");
                    String exitVehicle = scanner.nextLine();

                    parkingLot.removeVehicle(exitVehicle);
                    break;

                case 3:

                    parkingLot.displayStatus();
                    break;

                case 4:

                    System.out.print("Enter vehicle number to search: ");
                    String searchVehicle = scanner.nextLine();

                    parkingLot.searchVehicle(searchVehicle);
                    break;

                case 5:

                    System.out.println("Thank you!");
                    scanner.close();
                    return;

                default:

                    System.out.println("Invalid choice!");
            }
        }
    }
}