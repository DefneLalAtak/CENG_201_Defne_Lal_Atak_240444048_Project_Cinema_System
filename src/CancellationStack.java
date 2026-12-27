public class CancellationStack {

    // Create a node
    class Node {
        CancellationRecord data;
        Node next;

        Node(CancellationRecord data) {
            this.data = data;
        }
    }

    // Top of the stack
    Node top = null;

    // Add a record
    public void push(CancellationRecord record) {
        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode;
    }

    // Remove the last record
    public CancellationRecord pop() {
        if (top == null) {
            return null;
        }

        CancellationRecord temp = top.data;
        top = top.next;

        return temp;
    }

    // Show the last record
    public CancellationRecord peek() {
        if (top == null) {
            return null;
        }

        return top.data;
    }

    // Print all records
    public void printStack() {
        Node temp = top;

        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}