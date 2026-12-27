public class Main {

    public static void main(String[] args) {

        // TASK 1 - Ticket Reservation List

        System.out.println("TASK 1 - Ticket Reservation List");

        TicketList list = new TicketList();

        // Add 5 tickets
        list.addTicket(new Ticket(1, "Cemre", "Titanic", "A1", "10:00"));
        list.addTicket(new Ticket(2, "Tuana", "Joker", "A2", "12:00"));
        list.addTicket(new Ticket(3, "Selin", "Sherlock", "B1", "14:00"));
        list.addTicket(new Ticket(4, "Ege", "Jumanji", "B2", "16:00"));
        list.addTicket(new Ticket(5, "Defne", "Hugo", "C1", "18:00"));

        System.out.println("All tickets:");
        list.printList();

        // Remove ticket with ID 3
        list.removeTicket(3);

        System.out.println("After removing ticket 3:");
        list.printList();

        // Find ticket with ID 2
        System.out.println("Finding ticket 2:");
        Ticket foundTicket = list.findTicket(2);

        if (foundTicket != null) {
            System.out.println(foundTicket);
        } else {
            System.out.println("Ticket not found.");
        }


        // TASK 2 - Seat Waiting Queue

        System.out.println("\nTASK 2 - Seat Waiting Queue");

        SeatQueue queue = new SeatQueue();

        // Add 8 seat requests
        queue.enqueue(new SeatRequest(1, "Titanic", 1005L));
        queue.enqueue(new SeatRequest(2, "Joker", 1010L));
        queue.enqueue(new SeatRequest(3, "Sherlock", 1015L));
        queue.enqueue(new SeatRequest(4, "Jumanji", 1020L));
        queue.enqueue(new SeatRequest(5, "Hugo", 1025L));
        queue.enqueue(new SeatRequest(6, "Avatar", 1030L));
        queue.enqueue(new SeatRequest(7, "Matrix", 1035L));
        queue.enqueue(new SeatRequest(8, "Frozen", 1040L));

        System.out.println("All seat requests:");
        queue.printQueue();

        // Process 3 requests
        System.out.println("Processing 3 customers:");

        queue.dequeue();
        queue.dequeue();
        queue.dequeue();

        System.out.println("Remaining requests:");
        queue.printQueue();


        // TASK 3 - Cancelled Ticket Stack

        System.out.println("\nTASK 3 - Cancelled Ticket Stack");

        CancellationStack stack = new CancellationStack();

        // Add 5 cancellation records
        stack.push(new CancellationRecord(1, "Cemre", 1400L));
        stack.push(new CancellationRecord(2, "Tuana", 1405L));
        stack.push(new CancellationRecord(3, "Selin", 1410L));
        stack.push(new CancellationRecord(4, "Ege", 1415L));
        stack.push(new CancellationRecord(5, "Defne", 1420L));

        // Show the top record without removing it
        System.out.println("Top record:");
        System.out.println(stack.peek());

        // Remove 2 records
        System.out.println("Removing 2 records:");
        stack.pop();
        stack.pop();

        System.out.println("Remaining cancellation records:");
        stack.printStack();


        // TASK 4 - Integrated Cinema Management System

        System.out.println("\nTASK 4 - Integrated Cinema Management System");

        CinemaSystem cinema = new CinemaSystem();

        // Add 10 tickets
        cinema.addTicket(new Ticket(1, "Cemre", "Titanic", "A1", "10:00"));
        cinema.addTicket(new Ticket(2, "Tuana", "Joker", "A2", "12:00"));
        cinema.addTicket(new Ticket(3, "Selin", "Sherlock", "B1", "14:00"));
        cinema.addTicket(new Ticket(4, "Ege", "Jumanji", "B2", "16:00"));
        cinema.addTicket(new Ticket(5, "Defne", "Hugo", "C1", "18:00"));
        cinema.addTicket(new Ticket(6, "Cemre", "Hugo", "C2", "20:00"));
        cinema.addTicket(new Ticket(7, "Tuana", "Zodiac", "D1", "11:00"));
        cinema.addTicket(new Ticket(8, "Selin", "Matrix", "D2", "15:00"));
        cinema.addTicket(new Ticket(9, "Ege", "Titanic", "E1", "17:00"));
        cinema.addTicket(new Ticket(10, "Defne", "Joker", "E2", "13:00"));

        // Add 5 seat requests
        cinema.addSeatRequest(new SeatRequest(1, "Titanic", 1105L));
        cinema.addSeatRequest(new SeatRequest(2, "Joker", 1110L));
        cinema.addSeatRequest(new SeatRequest(3, "Sherlock", 1115L));
        cinema.addSeatRequest(new SeatRequest(4, "Jumanji", 1120L));
        cinema.addSeatRequest(new SeatRequest(5, "Matrix", 1125L));

        // Add 2 cancellation records
        cinema.addCancellationRecord(new CancellationRecord(6, "Cemre", 1430L));
        cinema.addCancellationRecord(new CancellationRecord(7, "Tuana", 1435L));

        // Process 4 waiting customers
        System.out.println("Processing 4 waiting customers:");

        cinema.processWaitingCustomer();
        cinema.processWaitingCustomer();
        cinema.processWaitingCustomer();
        cinema.processWaitingCustomer();

        // Sort tickets by show time
        cinema.sortTicketsByShowTime();

        // Print final system state
        System.out.println("Final system state:");
        cinema.printSystemState();

        System.out.println("Sorted tickets:");
        cinema.ticketList.printList();
    }
}