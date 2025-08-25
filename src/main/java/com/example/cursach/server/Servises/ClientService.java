package com.example.cursach.server.Servises;

import com.example.cursach.server.DAO.ClientDAO;
import com.example.cursach.server.DTO.ClientDTO;
import com.example.cursach.server.Entities.Client;

import java.util.List;

public class ClientService implements GenericService<Client> {
    private final ClientDAO clientDAO = new ClientDAO();

    @Override
    public void save(Client client) {
        clientDAO.save(client);
    }

    @Override
    public void update(Client client) {
        clientDAO.update(client);
    }

    @Override
    public void delete(int id) {
        Client client = clientDAO.findById(id);
        if (client != null) {
            clientDAO.delete(client);
        }
    }

    @Override
    public Client findById(int id) {
        return clientDAO.findById(id);
    }

    @Override
    public List<Client> findAll() {
        return clientDAO.findAll();
    }

    public Client findByUserId(int id) {
        return clientDAO.findByUserId(id);
    }
    public void upgradeToVip(int clientId) {
        clientDAO.setVipStatus(clientId, true);
    }
    public List<ClientDTO> findAllClients(){
        return clientDAO.findAllClients();
    }
    public void saveClient(ClientDTO clientDTO){clientDAO.saveClient(clientDTO);}

    public void updateClient(ClientDTO clientDTO) {
        clientDAO.saveClient(clientDTO);
    }

    public void deleteClient(String clientDTO) {
        clientDAO.deleteClient(clientDTO);
    }
}

