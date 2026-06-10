package io.github.Macintosh393;

import io.github.Macintosh393.entities.Client;
import io.github.Macintosh393.entities.Planet;
import io.github.Macintosh393.entities.Ticket;
import io.github.Macintosh393.service.ClientCrudService;
import io.github.Macintosh393.service.PlanetCrudService;
import io.github.Macintosh393.service.TicketCrudService;
import org.flywaydb.core.Flyway;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Main {
    public static void main(String[] args) {
        runMigrations();

        ClientCrudService clientCrudService = new ClientCrudService();
        PlanetCrudService planetCrudService = new PlanetCrudService();
        TicketCrudService ticketCrudService = new TicketCrudService();

        System.out.println("========================Test=======================");

        //        Clients Operations Test
        System.out.println("=======================Clients======================");

        Client newClient = new Client();
        newClient.setName("Kimi Antonelli");

        clientCrudService.saveClient(newClient);

        System.out.println("Successfully created a new client: " + newClient.getName());

        Client foundClient = clientCrudService.findClientById(newClient.getId());

        System.out.println("Found created client: " + foundClient.getName());

        foundClient.setName("Kimi Raikkonen");
        clientCrudService.updateClient(foundClient);

        System.out.println("Successfully updated the client: " + foundClient.getName());


        //        Planets Operations Test
        System.out.println("=======================Planets=====================");

        Planet newPlanet = new Planet();
        newPlanet.setId("SAT");
        newPlanet.setName("Saturn");

        planetCrudService.savePlanet(newPlanet);

        System.out.println("Successfully saved a new planet: " + newPlanet.getName());

        Planet foundPlanet = planetCrudService.findPlanetById(newPlanet.getId());

        System.out.println("Found saved planet: " + foundPlanet.getName());

        foundPlanet.setName("Saturnus");
        planetCrudService.updatePlanet(foundPlanet);

        System.out.println("Successfully updated the planet: " + foundPlanet.getName());


        //        Tickets Operation Test
        System.out.println("======================Tickets======================");

        Ticket newTicket = new Ticket();
        newTicket.setClient(foundClient);
        newTicket.setFromPlanet(foundPlanet);
        Planet earth = planetCrudService.findPlanetById("EAR");
        newTicket.setToPlanet(earth);

        ticketCrudService.saveTicket(newTicket);

        newTicket = ticketCrudService.findTicketById(newTicket.getId());

        System.out.printf("Successfully created a new ticket. Client name: %s, Departs from: %s, Headed to: %s\n",
                newTicket.getClient().getName(),
                newTicket.getFromPlanet(),
                newTicket.getToPlanet());


        System.out.println("======================Test=End=====================");

        HibernateUtil.getInstance().close();
    }

    private static void runMigrations() {
        Properties props = new Properties();

        try (InputStream input = Main.class.getClassLoader().getResourceAsStream("hibernate.properties")) {
            if (input == null) {
                throw new RuntimeException("Unable to find hibernate.properties");
            }
            props.load(input);
        } catch (IOException ex) {
            throw new RuntimeException("Error reading hibernate.properties", ex);
        }

        String url = props.getProperty("hibernate.connection.url");
        String user = props.getProperty("hibernate.connection.username", "sa");
        String passwd = props.getProperty("hibernate.connection.password", "");

        Flyway flyway = Flyway.configure()
                .dataSource(url, user, passwd)
                .load();

        flyway.migrate();
    }
}
