

class ParkingSpot {

    String licensePlate;
    long entryTime;
    boolean occupied;

    public ParkingSpot() {
        occupied = false;
    }
}

public class ParkingLotSystem {

    ParkingSpot[] table;
    int size = 500;

    public ParkingLotSystem() {

        table = new ParkingSpot[size];

        for (int i = 0; i < size; i++) {
            table[i] = new ParkingSpot();
        }
    }

    // Hash function
    public int hash(String plate) {
        return Math.abs(plate.hashCode()) % size;
    }

    // Park vehicle
    public void parkVehicle(String plate) {

        int index = hash(plate);
        int probes = 0;

        while (table[index].occupied) {
            index = (index + 1) % size;
            probes++;
        }

        table[index].licensePlate = plate;
        table[index].entryTime = System.currentTimeMillis();
        table[index].occupied = true;

        System.out.println("Vehicle " + plate +
                " parked at spot #" + index +
                " (" + probes + " probes)");
    }

    // Exit vehicle
    public void exitVehicle(String plate) {

        int index = hash(plate);

        while (table[index].occupied) {

            if (plate.equals(table[index].licensePlate)) {

                long duration =
                        (System.currentTimeMillis() - table[index].entryTime) / 1000;

                double fee = duration * 0.05;

                table[index].occupied = false;

                System.out.println("Vehicle " + plate +
                        " exited from spot #" + index);

                System.out.println("Duration: " + duration +
                        " seconds | Fee: $" + fee);

                return;
            }

            index = (index + 1) % size;
        }

        System.out.println("Vehicle not found.");
    }

    // Statistics
    public void getStatistics() {

        int occupied = 0;

        for (ParkingSpot spot : table) {
            if (spot.occupied) occupied++;
        }

        double occupancy = (occupied * 100.0) / size;

        System.out.println("Total Spots: " + size);
        System.out.println("Occupied: " + occupied);
        System.out.println("Occupancy: " + occupancy + "%");
    }

    public static void main(String[] args) throws Exception {

        ParkingLotSystem parking = new ParkingLotSystem();

        parking.parkVehicle("ABC1234");
        parking.parkVehicle("ABC1235");
        parking.parkVehicle("XYZ9999");

        Thread.sleep(2000);

        parking.exitVehicle("ABC1234");

        parking.getStatistics();
    }
}