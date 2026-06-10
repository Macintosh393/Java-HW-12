package io.github.Macintosh393;

import io.github.Macintosh393.entities.Client;
import io.github.Macintosh393.entities.Planet;
import io.github.Macintosh393.service.ClientCrudService;
import io.github.Macintosh393.service.PlanetCrudService;
import org.flywaydb.core.Flyway;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Main {
    public static void main(String[] args) {
        runMigrations();

        ClientCrudService clientCrudService = new ClientCrudService();
        PlanetCrudService planetCrudService = new PlanetCrudService();

        Client client = clientCrudService.findClientById(2L);
        Planet planet = planetCrudService.findPlanetById("EAR");

        System.out.println("Found client: " + client.getName());
        System.out.println("Found planet:" + planet.getName());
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
