public class TicketList {

    // Create a node
    class Node {
        Ticket data;
        Node next;

        Node(Ticket data) {
            this.data = data;
            this.next = null;
        }
    }

    // List information
    Node head = null;

    // Add a ticket
    public void addTicket(Ticket ticket) {
        Node newNode = new Node(ticket);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }
    }

    // Remove a ticket
    public void removeTicket(int ticketId) {
        if (head == null) {
            return;
        }

        if (head.data.ticketId == ticketId) {
            head = head.next;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            if (temp.next.data.ticketId == ticketId) {
                temp.next = temp.next.next;
                return;
            }

            temp = temp.next;
        }
    }

    // Find a ticket
    public Ticket findTicket(int ticketId) {
        Node temp = head;

        while (temp != null) {
            if (temp.data.ticketId == ticketId) {
                return temp.data;
            }

            temp = temp.next;
        }

        return null;
    }

    // Print all tickets
    public void printList() {
        Node temp = head;

        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    // Sort tickets by time using Bubble Sort
    public void sortByShowTime() {
        boolean changed = true;

        while (changed) {
            changed = false;
            Node temp = head;

            while (temp != null && temp.next != null) {

                if (temp.data.showTime.compareTo(temp.next.data.showTime) > 0) {
                    Ticket x = temp.data;
                    temp.data = temp.next.data;
                    temp.next.data = x;

                    changed = true;
                }

                temp = temp.next;
            }
        }
    }
}