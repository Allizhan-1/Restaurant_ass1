package restaurant;

public class Table {
    private static int totalTables = 0;

    private int tableNumber;
    private int seats;
    private boolean occupied;
    private String zone;

    public Table() {
        this.tableNumber = 0;
        this.seats = 2;
        this.occupied = false;
        this.zone = "main hall";
        totalTables++;
    }

    public Table(int tableNumber, int seats, boolean occupied, String zone) {
        this();
        this.setSeats(seats);
        this.tableNumber = tableNumber;
        this.occupied = occupied;
        this.zone = zone;
    }

    public int getTableNumber() {
        return this.tableNumber;
    }

    public void setTableNumber(int tableNumber) {
        this.tableNumber = tableNumber;
    }

    public int getSeats() {
        return this.seats;
    }

    public void setSeats(int seats) {
        if (seats < 1) {
            System.out.println("  [Validation] A table needs at least 1 seat. Old value kept: " + this.seats);
        } else {
            this.seats = seats;
        }
    }

    public boolean isOccupied() {
        return this.occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    public String getZone() {
        return this.zone;
    }

    public void setZone(String zone) {
        this.zone = zone;
    }

    public boolean canSeat(int guests) {
        return !this.occupied && guests > 0 && guests <= this.seats;
    }

    public boolean occupy(int guests) {
        if (!this.canSeat(guests)) {
            return false;
        }
        this.occupied = true;
        return true;
    }

    public void free() {
        this.occupied = false;
    }

    public String getInfo() {
        String status = this.occupied ? "occupied" : "free";
        return "Table " + this.tableNumber + " | seats: " + this.seats + " | zone: " + this.zone + " | " + status;
    }

    public static int getTotalTables() {
        return totalTables;
    }
}
