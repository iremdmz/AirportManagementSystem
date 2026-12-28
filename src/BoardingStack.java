public class BoardingStack {

    private static class Node {
        BoardingRecord record;
        Node next;

        Node(BoardingRecord record) {
            this.record = record;
            this.next = null;
        }
    }

    private Node top;
//Adds a record to the top
    public void push(BoardingRecord record) {
        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode;
    }
//Removes teh last added record
    public BoardingRecord pop() {
        if (top == null) {
            return null;
        }

        BoardingRecord removed = top.record;
        top = top.next;
        return removed;
    }
//Gets the top record without removing it
    public BoardingRecord peek() {
        if (top == null) {
            return null;
        }

        return top.record;
    }

    public void printStack() {
        Node current = top;

        while (current != null) {
            System.out.println(current.record);
            current = current.next;
        }
    }
}