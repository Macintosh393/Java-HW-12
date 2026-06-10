package io.github.Macintosh393.service;

import io.github.Macintosh393.entities.Client;
import io.github.Macintosh393.repository.ClientDAO;

public class ClientCrudService {
    private ClientDAO clientDAO = new ClientDAO();

    public void saveClient(Client client) {
        clientDAO.save(client);
    }

    public Client findClientById(Long id) {
        return clientDAO.findById(id);
    }

    public void updateClient(Client client) {
        clientDAO.update(client);
    }

    public void deleteClient(Client client) {
        clientDAO.delete(client);
    }
}
