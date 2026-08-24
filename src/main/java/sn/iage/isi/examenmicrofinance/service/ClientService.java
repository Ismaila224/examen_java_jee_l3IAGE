package sn.iage.isi.examenmicrofinance.service;

import sn.iage.isi.examenmicrofinance.dao.ClientDAO;
import sn.iage.isi.examenmicrofinance.model.Client;
import java.util.List;

public class ClientService {

    private final ClientDAO clientDAO;
    public ClientService()
    {
        this.clientDAO = new ClientDAO();
    }

    public Client createClient(Client client)
    {
        validateClient(client);
        if (client.getDateCreation() == null)
        {
            throw new IllegalArgumentException("La date de création est obligatoire.");
        }

        if (client.getStatut() == null)
        {
            client.setStatut(Client.Statut.ACTIF);
        }
        return clientDAO.createClient(client);
    }

    public Client findById(Long id) {

        if (id == null)
        {
            throw new IllegalArgumentException("L'identifiant du client est obligatoire.");
        }

        return clientDAO.findClientById(id);
    }

    public List<Client> findAll() {
        return clientDAO.listAllClients();
    }

    public Client updateClient(Long id, Client client) {

        if (id == null)
        {
            throw new IllegalArgumentException("L'identifiant du client est obligatoire.");
        }
        validateClient(client);
        return clientDAO.updateClient(id, client);
    }

    public void deleteClient(Long id) {
        if (id == null)
        {
            throw new IllegalArgumentException("L'identifiant du client est obligatoire.");
        }
        clientDAO.deleteClient(id);
    }

    public List<Client> search(String keyword, int page)
    {
        return clientDAO.searchClients(keyword, page);
    }

    public long countSearch(String keyword)
    {
        return clientDAO.countSearchClients(keyword);
    }

    public int countAll() {
        return clientDAO.countAllClients();
    }

    public int getTotalPages(String keyword) {
        long total = countSearch(keyword);
        return (int) Math.ceil((double) total / 5);
    }

    private void validateClient(Client client) {

        if (client == null)
        {
            throw new IllegalArgumentException("Le client est obligatoire.");
        }

        if (client.getNom() == null || client.getNom().isBlank())
        {
            throw new IllegalArgumentException("Le nom est obligatoire.");
        }

        if (client.getPrenom() == null || client.getPrenom().isBlank())
        {
            throw new IllegalArgumentException("Le prénom est obligatoire.");
        }

        if (client.getDateNaissance() == null)
        {
            throw new IllegalArgumentException("La date de naissance est obligatoire.");
        }

        if (client.getTelephone() == null || client.getTelephone().isBlank())
        {
            throw new IllegalArgumentException("Le téléphone est obligatoire.");
        }

        if (client.getNumeroPiece() == null || client.getNumeroPiece().isBlank())
        {
            throw new IllegalArgumentException("Le numéro de pièce est obligatoire.");
        }
    }
}