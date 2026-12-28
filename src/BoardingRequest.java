public class BoardingRequest {
//Boarding request information
    private int passengerId;
    private String flightNumber;
    private long requestTime;

    public BoardingRequest(int passengerId, String flightNumber, long requestTime) {
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }
//Gets request information
    public int getPassengerId() {
        return passengerId;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public long getRequestTime() {
        return requestTime;
    }
//Returns request details
    @Override
    public String toString() {
        return "Passenger ID: " + passengerId
                + " | Flight: " + flightNumber
                + " | Request Time: " + requestTime;
    }
}