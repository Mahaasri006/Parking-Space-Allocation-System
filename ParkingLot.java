import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.HashMap;

public class ParkingLot {

    private ArrayList<ParkingSlot> slots;
    private Queue<Vehicle> waitingQueue;
    private HashMap<String, ParkingSlot> vehicleMap;

    public ParkingLot() {
        slots = new ArrayList<>();
        waitingQueue = new LinkedList<>();
        vehicleMap = new HashMap<>();
    }

    public void addSlot(ParkingSlot slot) {
        slots.add(slot);
    }

    public void parkVehicle(Vehicle vehicle) {

        if (!vehicle.getVehicleType().equalsIgnoreCase("Car")
                && !vehicle.getVehicleType().equalsIgnoreCase("Bike")) {

            System.out.println(
                "Invalid vehicle type. Only Car and Bike are allowed."
            );
            return;
        }

        if (vehicleMap.containsKey(vehicle.getVehicleNumber())) {

            System.out.println("Vehicle is already parked.");
            return;
        }

        for (ParkingSlot slot : slots) {

            if (!slot.isOccupied()
                    && slot.getSlotType()
                       .equalsIgnoreCase(vehicle.getVehicleType())) {

                slot.parkVehicle(vehicle);

                vehicleMap.put(
                    vehicle.getVehicleNumber(),
                    slot
                );

                System.out.println(
                    "Vehicle " + vehicle.getVehicleNumber()
                    + " allocated to Slot "
                    + slot.getSlotNumber()
                );

                System.out.println(
                    "Entry Time: "
                    + slot.getFormattedEntryTime()
                );

                return;
            }
        }

        waitingQueue.add(vehicle);

        System.out.println(
            "Parking full for " + vehicle.getVehicleType()
            + ". Vehicle added to waiting queue."
        );
    }

    public void removeVehicle(String vehicleNumber) {

        ParkingSlot slot = vehicleMap.get(vehicleNumber);

        if (slot == null) {
            System.out.println("Vehicle not found.");
            return;
        }

        // Get parking details before removing vehicle
        long parkingHours = slot.getParkingHours();

        double parkingFee = parkingHours * 20;

        LocalDateTime exitTime = LocalDateTime.now();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println("\n--- PARKING TICKET ---");

        System.out.println(
            "Vehicle Number: " + vehicleNumber
        );

        System.out.println(
            "Vehicle Type: " + slot.getVehicle().getVehicleType()
        );

        System.out.println(
            "Parking Slot: " + slot.getSlotNumber()
        );

        System.out.println(
            "Entry Time: " + slot.getFormattedEntryTime()
        );

        System.out.println(
            "Exit Time: " + exitTime.format(formatter)
        );

        System.out.println(
            "Parking Duration: " + parkingHours + " hour(s)"
        );

        System.out.println(
            "Parking Fee: Rs." + parkingFee
        );

        // Remove vehicle
        slot.removeVehicle();
        vehicleMap.remove(vehicleNumber);

        System.out.println(
            "Vehicle " + vehicleNumber
            + " removed successfully."
        );

        // Allocate slot to waiting vehicle
        allocateFromQueue();
    }

    private void allocateFromQueue() {

        if (waitingQueue.isEmpty()) {
            return;
        }

        Vehicle waitingVehicle = waitingQueue.peek();

        for (ParkingSlot slot : slots) {

            if (!slot.isOccupied()
                    && slot.getSlotType()
                       .equalsIgnoreCase(
                           waitingVehicle.getVehicleType())) {

                waitingQueue.poll();

                slot.parkVehicle(waitingVehicle);

                vehicleMap.put(
                    waitingVehicle.getVehicleNumber(),
                    slot
                );

                System.out.println(
                    "Waiting vehicle "
                    + waitingVehicle.getVehicleNumber()
                    + " allocated to Slot "
                    + slot.getSlotNumber()
                );

                System.out.println(
                    "Entry Time: "
                    + slot.getFormattedEntryTime()
                );

                return;
            }
        }
    }

    public void searchVehicle(String vehicleNumber) {

        ParkingSlot slot = vehicleMap.get(vehicleNumber);

        if (slot != null) {

            Vehicle vehicle = slot.getVehicle();

            System.out.println("\n--- Vehicle Found ---");

            System.out.println(
                "Vehicle Number: "
                + vehicle.getVehicleNumber()
            );

            System.out.println(
                "Vehicle Type: "
                + vehicle.getVehicleType()
            );

            System.out.println(
                "Parking Slot: "
                + slot.getSlotNumber()
            );

            System.out.println(
                "Entry Time: "
                + slot.getFormattedEntryTime()
            );

        } else {

            System.out.println("Vehicle not found in parking.");
        }
    }

    public void displayStatus() {

        System.out.println("\n--- Parking Status ---");

        for (ParkingSlot slot : slots) {

            if (slot.isOccupied()) {

                System.out.println(
                    "Slot " + slot.getSlotNumber()
                    + " : Occupied by "
                    + slot.getVehicle().getVehicleNumber()
                );

                System.out.println(
                    "Entry Time: "
                    + slot.getFormattedEntryTime()
                );

            } else {

                System.out.println(
                    "Slot " + slot.getSlotNumber()
                    + " : Available"
                );
            }
        }

        System.out.println(
            "Waiting Vehicles: "
            + waitingQueue.size()
        );
    }
}