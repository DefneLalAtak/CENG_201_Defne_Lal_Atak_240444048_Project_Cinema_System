public class CinemaSystem {

    // Create the lists
    TicketList ticketList = new TicketList();
    SeatQueue seatQueue = new SeatQueue();
    CancellationStack cancellationStack = new CancellationStack();

    // Add a ticket
    public void addTicket(Ticket ticket) {
        ticketList.addTicket(ticket);
    }

    // Add a seat request
    public void addSeatRequest(SeatRequest request) {
        seatQueue.enqueue(request);
    }

    // Add a cancellation record
    public void addCancellationRecord(CancellationRecord record) {
        cancellationStack.push(record);
    }

    // Process one customer
    public void processWaitingCustomer() {
        SeatRequest request = seatQueue.dequeue();

        if (request == null) {
            System.out.println("No waiting customers.");
        } else {
            System.out.println("Processed customer: " + request);
        }
    }

    // Sort tickets by time
    public void sortTicketsByShowTime() {
        ticketList.sortByShowTime();
    }

    // Print the system
    public void printSystemState() {
        System.out.println("Tickets:");
        ticketList.printList();

        System.out.println("Waiting Queue:");
        seatQueue.printQueue();

        System.out.println("Cancelled Tickets:");
        cancellationStack.printStack();
    }
}

