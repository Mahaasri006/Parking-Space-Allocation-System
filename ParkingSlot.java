import java.time.LocalDateTime;
import java.time.Duration;
import java.time.format.DateTimeFormatter;

public class ParkingSlot {

    private int slotNumber;
    private String slotType;
    private boolean occupied;
    private Vehicle vehicle;
    private LocalDateTime entryTime;

    public ParkingSlot(int slotNumber, String slotType) {
        this.slotNumber = slotNumber;
        this.slotType = slotType;
        this.occupied = false;
        this.vehicle = null;
        this.entryTime = null;
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public String getSlotType() {
        return slotType;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public void parkVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.occupied = true;
        this.entryTime = LocalDateTime.now();
    }

    public void removeVehicle() {
        this.vehicle = null;
        this.occupied = false;
        this.entryTime = null;
    }

    public String getFormattedEntryTime() {

        if (entryTime == null) {
            return "N/A";
        }

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        return entryTime.format(formatter);
    }

    public long getParkingHours() {

        if (entryTime == null) {
            return 0;
        }

        LocalDateTime exitTime = LocalDateTime.now();

        long minutes = Duration.between(
                entryTime,
                exitTime
        ).toMinutes();

        return Math.max(1, (minutes + 59) / 60);
    }
}