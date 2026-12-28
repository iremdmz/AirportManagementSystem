public class Passenger {
    // Passenger information
    private int passengerId;
    private String name;
    private String flightNumber;
    private String ticketClass;
    private int boardingGroup;
// constructor initializes
    public Passenger(int passengerId, String name, String flightNumber, String ticketClass, int boardingGroup) {
        this.passengerId = passengerId;
        this.name = name;
        this.flightNumber = flightNumber;
        this.ticketClass = ticketClass;
        this.boardingGroup = boardingGroup;
    }
    // Gets passenger information
    //getter method
    public int getPassengerId() {
        return passengerId;
    }

    public String getName() {

        return name;
    }

    public String getFlightNumber() {

        return flightNumber;
    }

    public String getTicketClass() {

        return ticketClass;
    }

    public int getBoardingGroup() {

        return boardingGroup;
    }
    //Returns  passenger details
    @Override
    public String toString() {
        return "Passenger{" +
                "passengerId=" + passengerId +
                ", name='" + name + '\'' +
                ", flightNumber='" + flightNumber + '\'' +
                ", ticketClass='" + ticketClass + '\'' +
                ", boardingGroup=" + boardingGroup +
                '}';
    }
}
