public class PassengerList {
//Node of the linked list
    private static class Node {
        Passenger passenger;
        Node next;

        Node(Passenger passenger) {
            this.passenger = passenger;
            this.next = null;
        }
    }
//First node of the list
    private Node head;
//Adds a passenger to the end
    public void addPassenger(Passenger p) {
        Node newNode = new Node(p);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;

        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }
//Removes a passenger by ID
    public void removePassenger(int id) {
        if (head == null) {
            return;
        }

        if (head.passenger.getPassengerId() == id) {
            head = head.next;
            return;
        }

        Node current = head;

        while (current.next != null) {
            if (current.next.passenger.getPassengerId() == id) {
                current.next = current.next.next;
                return;
            }
            current = current.next;
        }
    }
//Searches for a passenger by ID
    public Passenger findPassenger(int id) {
        Node current = head;

        while (current != null) {
            if (current.passenger.getPassengerId() == id) {
                return current.passenger;
            }
            current = current.next;
        }

        return null;
    }
//Prints all passengers
    public void printList() {
        Node current = head;

        while (current != null) {
            System.out.println(current.passenger);
            current = current.next;
        }
    }
// yolcuları gruplandırarak sıralar
    private int ticketPriority(String ticketClass) {
        if (ticketClass.equals("First")) {
            return 1;
        } else if (ticketClass.equals("Business")) {
            return 2;
        } else {
            return 3;
        }
    }
//bubble sort kullanımı
    public void sortByTicketClass() {
        if (head == null) {
            return;
        }

        boolean swapped;

        do {
            swapped = false;
            Node current = head;

            while (current.next != null) {
                if (ticketPriority(current.passenger.getTicketClass()) >
                        ticketPriority(current.next.passenger.getTicketClass())) {
//Swaps to passengers
                    Passenger temp = current.passenger;
                    current.passenger = current.next.passenger;
                    current.next.passenger = temp;

                    swapped = true;
                }

                current = current.next;
            }
        } while (swapped);
    }
//output the flight number
    public void printPassengersByFlight(String flightNumber) {
        Node current = head;
        boolean found = false;

        while (current != null) {
            if (current.passenger.getFlightNumber().equals(flightNumber)) {
                System.out.println(current.passenger);
                found = true;
            }

            current = current.next;
        }

        if (!found) {
            System.out.println("No passengers found for this flight.");
        }
    }
}