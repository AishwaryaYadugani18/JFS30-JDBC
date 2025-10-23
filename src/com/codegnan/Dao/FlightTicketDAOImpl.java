package com.codegnan.Dao;



import com.codegnan.Dao.FlightTicketDAO;
import com.codegnan.Model.FlightTicket;
import com.codegnan.Util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FlightTicketDAOImpl implements FlightTicketDAO {

    @Override
    public void addTicket(FlightTicket ticket) {
        String sql = "INSERT INTO flight_ticket (passenger_name, flight_number, source, destination, price) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, ticket.getPassengerName());
            ps.setString(2, ticket.getFlightNumber());
            ps.setString(3, ticket.getSource());
            ps.setString(4, ticket.getDestination());
            ps.setDouble(5, ticket.getPrice());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public FlightTicket getTicketById(int id) {
        String sql = "SELECT * FROM flight_ticket WHERE ticket_id = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new FlightTicket(
                        rs.getInt("ticket_id"),
                        rs.getString("passenger_name"),
                        rs.getString("flight_number"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getDouble("price")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<FlightTicket> getAllTickets() {
        List<FlightTicket> list = new ArrayList<>();
        String sql = "SELECT * FROM flight_ticket";
        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new FlightTicket(
                        rs.getInt("ticket_id"),
                        rs.getString("passenger_name"),
                        rs.getString("flight_number"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getDouble("price")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void updateTicket(FlightTicket ticket) {
        String sql = "UPDATE flight_ticket SET passenger_name=?, flight_number=?, source=?, destination=?, price=? WHERE ticket_id=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, ticket.getPassengerName());
            ps.setString(2, ticket.getFlightNumber());
            ps.setString(3, ticket.getSource());
            ps.setString(4, ticket.getDestination());
            ps.setDouble(5, ticket.getPrice());
            ps.setInt(6, ticket.getTicketId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteTicket(int id) {
        String sql = "DELETE FROM flight_ticket WHERE ticket_id=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
