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
        Client client = clientCrudService.findClientById(ticket.getClient().getId());
        Planet fromPlanet = planetCrudService.findPlanetById(ticket.getFromPlanet().getId());
        Planet toPlanet = planetCrudService.findPlanetById(ticket.getToPlanet().getId());

        if (client == null) {
            throw new RuntimeException("Client should be an existing client from database");
        }
        if (fromPlanet == null) {
            throw new RuntimeException("Planet should be an existing planet from database");
        }
        if (toPlanet == null) {
            throw new RuntimeException("Planet should be an existing planet from database");
        }

        ticketDAO.save(ticket);
    }

    public Ticket findTicketById(Long id) {
        return ticketDAO.findById(id);
    }

    public void updateTicket(Ticket ticket) {
        Client client = clientCrudService.findClientById(ticket.getClient().getId());
        Planet fromPlanet = planetCrudService.findPlanetById(ticket.getFromPlanet().getId());
        Planet toPlanet = planetCrudService.findPlanetById(ticket.getToPlanet().getId());

        if (client == null) {
            throw new RuntimeException("Client should be an existing client from database");
        }
        if (fromPlanet == null) {
            throw new RuntimeException("Planet should be an existing planet from database");
        }
        if (toPlanet == null) {
            throw new RuntimeException("Planet should be an existing planet from database");
        }

        ticketDAO.update(ticket);
    }

    public void deleteTicket(Ticket ticket) {
        ticketDAO.delete(ticket);
    }
}
