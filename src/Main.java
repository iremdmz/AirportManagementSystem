public class Main {
    public static void main(String[] args) {
// yeni passenger list oluşturma
        PassengerList passengers = new PassengerList();

        System.out.println("===== SMARTGATE AIRPORT =====");
        System.out.println("TASK 1 - PASSENGER LIST");

        passengers.addPassenger(
                new Passenger(101, " Nesrin Kaya", "TK210", "Economy", 3));

        passengers.addPassenger(
                new Passenger(102, "Merve Aydin", "TK210", "Business", 2));

        passengers.addPassenger(
                new Passenger(103, "Cansu Demir", "TK450", "First", 1));

        passengers.addPassenger(
                new Passenger(104, "İlke  Yilmaz", "TK450", "Economy", 3));

        passengers.addPassenger(
                new Passenger(105, "Ömür Celik", "TK210", "Business", 2));

        System.out.println("\nInitial passenger list:");
        passengers.printList();
// 102 numaralı yolcu silinerek test edildi
        System.out.println("\nRemoving passenger 102:");
        passengers.removePassenger(102);

        System.out.println("\nSearching for passenger 103:");
        Passenger found = passengers.findPassenger(103);

        if (found != null) {
            System.out.println(found);
        } else {
            System.out.println("Passenger not found.");
        }

        System.out.println("\nFinal passenger list:");
        passengers.printList();

        System.out.println("\n===== TASK 2 - BOARDING QUEUE =====");

        BoardingQueue queue = new BoardingQueue();

        for (int i = 1; i <= 8; i++) {
            queue.enqueue(new BoardingRequest(
                    200 + i, "TK210", System.currentTimeMillis()));
        }

        System.out.println("Initial queue:");
        queue.printQueue();
//ilk 3 yolcu alındı
        for (int i = 0; i < 3; i++) {
            System.out.println("Processed: " + queue.dequeue());
        }

        System.out.println("Remaining queue:");
        queue.printQueue();

        System.out.println("Queue size: " + queue.size());

        System.out.println("\n===== TASK 3 - BOARDING STACK =====");

        BoardingStack stack = new BoardingStack();
//5 yolcu for döngüsne alındı
        for (int i = 1; i <= 5; i++) {
            stack.push(new BoardingRecord(
                    300 + i, "TK450", System.currentTimeMillis()));
        }

        System.out.println("Initial stack:");
        stack.printStack();
//stackin en üstünü gösterir
        System.out.println("Latest record: " + stack.peek());
//stackin en sütnden çıkarır
        System.out.println("Removed: " + stack.pop());
        System.out.println("Removed: " + stack.pop());

        System.out.println("Remaining stack:");
        stack.printStack();
        System.out.println("\n===== TASK 4 - AIRPORT SYSTEM =====");
// nesne oluşturuldu
        AirportSystem airport = new AirportSystem();
//sistemem 10 yolcu eklendi ve bilgileri tanımlandı
        airport.addPassenger(new Passenger(401, "Ali Kaya", "TK210", "Economy", 3));
        airport.addPassenger(new Passenger(402, "Zeynep Demir", "TK210", "First", 1));
        airport.addPassenger(new Passenger(403, "Can Yilmaz", "TK210", "Business", 2));
        airport.addPassenger(new Passenger(404, "Elif Aydin", "TK210", "Economy", 3));
        airport.addPassenger(new Passenger(405, "Eren Celik", "TK210", "First", 1));
        airport.addPassenger(new Passenger(406, "Duru Aksoy", "TK450", "Business", 2));
        airport.addPassenger(new Passenger(407, "Mert Arslan", "TK450", "Economy", 3));
        airport.addPassenger(new Passenger(408, "Ece Sahin", "TK450", "First", 1));
        airport.addPassenger(new Passenger(409, "Deniz Kurt", "TK450", "Business", 2));
        airport.addPassenger(new Passenger(410, "Selin Acar", "TK450", "Economy", 3));
//401-405 numaralı yolcuların boarding isteklerini göstermek için for döngüsü kullanıldı
        for (int i = 401; i <= 405; i++) {
            airport.addBoardingRequest(
                    new BoardingRequest(i, "TK210", System.currentTimeMillis()));
        }

        airport.addBoardingRecord(
                new BoardingRecord(409, "TK450", System.currentTimeMillis()));

        airport.addBoardingRecord(
                new BoardingRecord(410, "TK450", System.currentTimeMillis()));

        System.out.println("\nProcessing boarding requests:");
//öncelik sırasına göre 4 boarding isteğini işler
        for (int i = 0; i < 4; i++) {
            airport.processBoardingRequest();
        }

        System.out.println("\nFinal passenger list:");
        airport.printPassengers();

        System.out.println("\nRemaining boarding queue:");
        airport.printBoardingQueue();

        System.out.println("\nBoarding history:");
        airport.printBoardingHistory();

        System.out.println("\nPassengers sorted by ticket class:");
        airport.sortPassengers();
        System.out.println("\n===== SMARTGATE FLIGHT SEARCH =====");
// show flight number
        airport.showFlightPassengers("TK210");
    }
}