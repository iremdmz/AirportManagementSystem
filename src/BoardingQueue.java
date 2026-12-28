public class BoardingQueue {
//Node of the queue
    private static class Node {
        BoardingRequest request;
        Node next;

        Node(BoardingRequest request) {
            this.request = request;
            this.next = null;
        }
    }
//First node of the queue
    private Node front;
    private Node rear;
    private int count;
//Adds a request to the end
    public void enqueue(BoardingRequest request) {
        Node newNode = new Node(request);

        if (rear == null) {
            front = newNode;
        } else {
            rear.next = newNode;
        }

        rear = newNode;
        count++;
    }
    // removes the first queue
    public BoardingRequest dequeue() {
        if (front == null) {
            return null;
        }

        BoardingRequest removed = front.request;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        count--;
        return removed;
    }

    public int size() {
        return count;
    }

    public void printQueue() {
        Node current = front;

        while (current != null) {
            System.out.println(current.request);
            current = current.next;
        }
    }
//Removes the request with the hisghest priority
    public BoardingRequest dequeuePriority(PassengerList passengers) {
        if (front == null) {
            return null;
        }

        Node best = front;
        Node bestPrevious = null;
        Node current = front;
        Node previous = null;
        int bestPriority = Integer.MAX_VALUE;

        while (current != null) {
            Passenger passenger = passengers.findPassenger(
                    current.request.getPassengerId());

            if (passenger != null) {
                int priority = passenger.getBoardingGroup();

                if (priority < bestPriority) {
                    bestPriority = priority;
                    best = current;
                    bestPrevious = previous;
                }
            }

            previous = current;
            current = current.next;
        }

        if (bestPrevious == null) {
            front = best.next;
        } else {
            bestPrevious.next = best.next;
        }

        if (best == rear) {
            rear = bestPrevious;
        }

        count--;
        return best.request;
    }
}