package com.codegnan.Dao;

import com.codegnan.Model.FlightTicket;
import java.util.List;

public interface FlightTicketDAO {
    void addTicket(FlightTicket ticket);
    FlightTicket getTicketById(int id);
    List<FlightTicket> getAllTickets();
    void updateTicket(FlightTicket ticket);
    void deleteTicket(int id);
}
