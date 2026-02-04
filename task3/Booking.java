public class Booking {
    String customerName;
    int roomNumber;
    String category;
    double amountPaid;

    public Booking(String customerName, int roomNumber, String category, double amountPaid) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.category = category;
        this.amountPaid = amountPaid;
    }

    @Override
    public String toString() {
        return customerName + "," + roomNumber + "," + category + "," + amountPaid;
    }
}

