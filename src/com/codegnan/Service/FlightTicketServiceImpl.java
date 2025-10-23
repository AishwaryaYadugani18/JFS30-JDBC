package com.codegnan.Service;



import com.codegnan.Dao.FlightTicketDAO;
import com.codegnan.Dao.FlightTicketDAOImpl;
import com.codegnan.Exception.TicketNotFoundException;
import com.codegnan.Model.FlightTicket;

import java.util.List;

public class FlightTicketServiceImpl {
    private FlightTicketDAO dao = new FlightTicketDAOImpl();

    public void createTicket(FlightTicket ticket) {
        dao.addTicket(ticket);
    }

    public FlightTicket getTicket(int id) throws TicketNotFoundException {
        FlightTicket ticket = dao.getTicketById(id);
        if (ticket == null) {
            throw new TicketNotFoundException("Ticket ID " + id + " not found!");
        }
        return ticket;
    }

    public List<FlightTicket> getAllTickets() {
        return dao.getAllTickets();
    }

    public void updateTicket(FlightTicket ticket) {
        dao.updateTicket(ticket);
    }

    public void deleteTicket(int id) throws TicketNotFoundException {
        if (dao.getTicketById(id) == null) {
            throw new TicketNotFoundException("Cannot delete. Ticket ID " + id + " not found!");
        }
        dao.deleteTicket(id);
    }
}
