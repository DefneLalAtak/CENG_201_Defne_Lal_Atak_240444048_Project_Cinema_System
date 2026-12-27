public class SeatQueue {

    // Create a node
    class Node {
        SeatRequest data;
        Node next;

        Node(SeatRequest data) {
            this.data = data;
        }
    }

    // Queue information
    Node front = null;
    Node rear = null;
    int count = 0;

    // Add a request
    public void enqueue(SeatRequest request) {
        Node newNode = new Node(request);

        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        count++;
    }

    // Remove the first request
    public SeatRequest dequeue() {
        if (front == null) {
            return null;
        }

        SeatRequest temp = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        count--;
        return temp;
    }

    // Return queue size
    public int size() {
        return count;
    }

    // Print all requests
    public void printQueue() {
        Node temp = front;

        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}
