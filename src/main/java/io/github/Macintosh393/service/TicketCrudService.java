package io.github.Macintosh393.service;

import io.github.Macintosh393.entities.Client;
import io.github.Macintosh393.entities.Planet;
import io.github.Macintosh393.entities.Ticket;
import io.github.Macintosh393.repository.TicketDAO;

public class TicketCrudService {
    private TicketDAO ticketDAO = new TicketDAO();
    private ClientCrudService clientCrudService = new ClientCrudService();
    private PlanetCrudService planetCrudService = new PlanetCrudService();

    public void saveTicket(Ticket ticket) {
        if (ticket.getClient() == null) {
            throw new IllegalArgumentException("Ticket must have a client.");
        }
        Client client = clientCrudService.findClientById(ticket.getClient().getId());
        if (client == null) {
            throw new IllegalArgumentException("Client must exist in the database.");
        }

        if (ticket.getFromPlanet() == null || ticket.getFromPlanet().getId() == null) {
            throw new IllegalArgumentException("Ticket must have a departure planet.");
        }
        Planet fromPlanet = planetCrudService.findPlanetById(ticket.getFromPlanet().getId());
        if (fromPlanet == null) {
            throw new IllegalArgumentException("Departure planet must exist in the database.");
        }

        if (ticket.getToPlanet() == null || ticket.getToPlanet().getId() == null) {
            throw new IllegalArgumentException("Ticket must have a destination planet.");
        }
        Planet toPlanet = planetCrudService.findPlanetById(ticket.getToPlanet().getId());
        if (toPlanet == null) {
            throw new IllegalArgumentException("Destination planet must exist in the database.");
        }

        ticketDAO.save(ticket);
    }

    public Ticket findTicketById(Long id) {
        return ticketDAO.findById(id);
    }

    public void updateTicket(Ticket ticket) {
        if (ticket.getClient() == null) {
            throw new IllegalArgumentException("Ticket must have a client.");
        }
        Client client = clientCrudService.findClientById(ticket.getClient().getId());
        if (client == null) {
            throw new IllegalArgumentException("Client must exist in the database.");
        }

        if (ticket.getFromPlanet() == null || ticket.getFromPlanet().getId() == null) {
            throw new IllegalArgumentException("Ticket must have a departure planet.");
        }
        Planet fromPlanet = planetCrudService.findPlanetById(ticket.getFromPlanet().getId());
        if (fromPlanet == null) {
            throw new IllegalArgumentException("Departure planet must exist in the database.");
        }

        if (ticket.getToPlanet() == null || ticket.getToPlanet().getId() == null) {
            throw new IllegalArgumentException("Ticket must have a destination planet.");
        }
        Planet toPlanet = planetCrudService.findPlanetById(ticket.getToPlanet().getId());
        if (toPlanet == null) {
            throw new IllegalArgumentException("Destination planet must exist in the database.");
        }

        ticketDAO.update(ticket);
    }

    public void deleteTicket(Ticket ticket) {
        ticketDAO.delete(ticket);
    }
}
