public class Reservation {

    private int bookingId;
    private String customerName;
    private int roomId;
    private String paymentMethod;

    public Reservation(int bookingId, String customerName, int roomId, String paymentMethod) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.roomId = roomId;
        this.paymentMethod = paymentMethod;
    }

    public int getBookingId() {
        return bookingId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getRoomId() {
        return roomId;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }
}