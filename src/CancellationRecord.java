public class CancellationRecord {

    // Cancellation information
    int ticketId;
    String customerName;
    long cancellationTime;

    // Create a cancellation record
    public CancellationRecord(int ticketId, String customerName,
                              long cancellationTime) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.cancellationTime = cancellationTime;
    }

    // Show cancellation information
    public String toString() {
        return ticketId + " " + customerName + " "
                + cancellationTime;
    }
}
