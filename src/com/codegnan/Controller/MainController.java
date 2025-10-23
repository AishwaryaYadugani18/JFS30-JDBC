package com.codegnan.Controller;


import com.codegnan.Exception.TicketNotFoundException;
import com.codegnan.Model.FlightTicket;
import com.codegnan.Service.FlightTicketServiceImpl;

import java.util.List;
import java.util.Scanner;

public class MainController {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FlightTicketServiceImpl service = new FlightTicketServiceImpl();
        System.out.println("Loading sample data...");
        service.createTicket(new FlightTicket(0, "Aishwarya", "AI202", "Hyderabad", "Delhi", 5500));
        service.createTicket(new FlightTicket(0, "Ravi Kumar", "6E340", "Chennai", "Mumbai", 4800));
        service.createTicket(new FlightTicket(0, "Neha Sharma", "SG104", "Bangalore", "Goa", 4200));
        service.createTicket(new FlightTicket(0, "Amit Verma", "AI305", "Delhi", "Kolkata", 6100));
        service.createTicket(new FlightTicket(0, "Pooja Reddy", "UK120", "Pune", "Hyderabad", 3900));

        System.out.println("Sample tickets added!");

        while (true) {
            System.out.println("\n=== Flight Ticket Management ===");
            System.out.println("1. Add Ticket");
            System.out.println("2. View Ticket by ID");
            System.out.println("3. View All Tickets");
            System.out.println("4. Update Ticket");
            System.out.println("5. Delete Ticket");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    sc.nextLine();
                    System.out.print("Passenger Name: ");
                    String name = sc.nextLine();
                    System.out.print("Flight Number: ");
                    String fnum = sc.nextLine();
                    System.out.print("Source: ");
                    String src = sc.nextLine();
                    System.out.print("DestinSation: ");
                    String dest = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    service.createTicket(new FlightTicket(0, name, fnum, src, dest, price));
                    System.out.println("Ticket added successfully!");
                }
                case 2 -> {
                    System.out.print("Enter Ticket ID: ");
                    int id = sc.nextInt();
                    try {
                        System.out.println(service.getTicket(id));
                    } catch (TicketNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 3 -> {
                    List<FlightTicket> tickets = service.getAllTickets();
                    tickets.forEach(System.out::println);
                }
                case 4 -> {
                    System.out.print("Enter Ticket ID to Update: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    try {
                        FlightTicket ticket = service.getTicket(id);
                        System.out.print("New Passenger Name: ");
                        ticket.setPassengerName(sc.nextLine());
                        System.out.print("New Flight Number: ");
                        ticket.setFlightNumber(sc.nextLine());
                        System.out.print("New Source: ");
                        ticket.setSource(sc.nextLine());
                        System.out.print("New Destination: ");
                        ticket.setDestination(sc.nextLine());
                        System.out.print("New Price: ");
                        ticket.setPrice(sc.nextDouble());
                        service.updateTicket(ticket);
                        System.out.println("Ticket updated successfully!");
                    } catch (TicketNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 5 -> {
                    System.out.print("Enter Ticket ID to Delete: ");
                    int id = sc.nextInt();
                    try {
                        service.deleteTicket(id);
                        System.out.println("Ticket deleted successfully!");
                    } catch (TicketNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 6 -> {
                    System.out.println("Exiting system...");
                    sc.close();
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}

