public class AirportSystem {
//linked list ,queue ve stack yapılarını airport sytemde oluşturyoruz
    private PassengerList passengers = new PassengerList();
    private BoardingQueue queue = new BoardingQueue();
    private BoardingStack history = new BoardingStack();
//yolcu yolcu listesine ekleniyor
    public void addPassenger(Passenger passenger) {
        passengers.addPassenger(passenger);
    }
//boarding request listenin sonuna eklenir
    public void addBoardingRequest(BoardingRequest request) {
        queue.enqueue(request);
    }
// tamamlanmış boarding kaydı Stacke eklenir
    public void addBoardingRecord(BoardingRecord record) {
        history.push(record);
    }
//kayıtlı yocuları ekrana yazdırır
    public void printPassengers() {
        passengers.printList();
    }

    public void printBoardingQueue() {
        queue.printQueue();
    }

    public void printBoardingHistory() {
        history.printStack();
    }

    public void processBoardingRequest() {
        BoardingRequest request = queue.dequeuePriority(passengers);

        if (request == null) {
            System.out.println("No pending boarding requests.");
            return;
        }

        BoardingRecord record = new BoardingRecord(
                request.getPassengerId(),
                request.getFlightNumber(),
                request.getRequestTime());
//tamamlanan yolcu bilgilerini stacke kaydeder
        history.push(record);
//biniş işleminin bittiğini yazdırır
        System.out.println("Boarding completed: " + request);
    }
//yolcuları bubble sort metoduyla sıraladık
    public void sortPassengers() {
        passengers.sortByTicketClass();
        passengers.printList();
    }
   // belirli uçuş numarasıyla yolcuları sıralar
    public void showFlightPassengers(String flightNumber) {
        System.out.println("Passengers for flight " + flightNumber);
        passengers.printPassengersByFlight(flightNumber);
    }
}