public class BoardingRecord {
//Boarding record infromation
    private int passengerId;
    private String flightNumber;
    private long requestTime;

    public BoardingRecord(int passengerId, String flightNumber, long requestTime) {
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }
//Gets record information
    public int getPassengerId() {
        return passengerId;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public long getRequestTime() {
        return requestTime;
    }
//Returns record details
    @Override
    public String toString() {
        return "Passenger ID: " + passengerId
                + " | Flight: " + flightNumber
                + " | Request Time: " + requestTime;
    }
}
