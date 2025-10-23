package com.codegnan.Model;

public class FlightTicket {
    private int ticketId;
    private String passengerName;
    private String flightNumber;
    private String source;
    private String destination;
    private double price;

    public FlightTicket() {}

    public FlightTicket(int ticketId, String passengerName, String flightNumber, String source, String destination, double price) {
        this.ticketId = ticketId;
        this.passengerName = passengerName;
        this.flightNumber = flightNumber;
        this.source = source;
        this.destination = destination;
        this.price = price;
    }

    // Getters and Setters
    public int getTicketId() { return ticketId; }
    public void setTicketId(int ticketId) { this.ticketId = ticketId; }

    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }

    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return "FlightTicket [ticketId=" + ticketId + ", passengerName=" + passengerName +
               ", flightNumber=" + flightNumber + ", source=" + source +
               ", destination=" + destination + ", price=" + price + "]";
    }
}
