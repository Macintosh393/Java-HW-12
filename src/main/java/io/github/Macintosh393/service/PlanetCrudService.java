package io.github.Macintosh393.service;

import io.github.Macintosh393.entities.Planet;
import io.github.Macintosh393.repository.PlanetDAO;

public class PlanetCrudService {
    private PlanetDAO planetDAO = new PlanetDAO();

    public void savePlanet(Planet planet) {
        planetDAO.save(planet);
    }

    public Planet findPlanetById(String id) {
        return planetDAO.findById(id);
    }

    public void updatePlanet(Planet planet) {
        planetDAO.update(planet);
    }

    public void deletePlanet(Planet planet) {
        planetDAO.delete(planet);
    }
}
