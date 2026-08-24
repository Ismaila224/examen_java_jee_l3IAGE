package sn.iage.isi.examenmicrofinance.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.EntityTransaction;
import sn.iage.isi.examenmicrofinance.model.Client;
import sn.iage.isi.examenmicrofinance.util.JPAUtil;
import java.util.List;

public class ClientDAO {

    private static final int PAGE_SIZE = 5;

    public Client createClient(Client client) {

        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try
        {
            tx.begin();
            em.persist(client);
            tx.commit();
            return client;
        } catch (Exception e) {

            if (tx.isActive()) {
                tx.rollback();
            }

            e.printStackTrace();
            throw e;

        } finally {
            em.close();
        }
    }

    public List<Client> listAllClients() {

        EntityManager em = JPAUtil.getEntityManager();

        try
        {
            return em.createQuery("SELECT c FROM Client c ORDER BY c.nom ASC", Client.class).getResultList();
        } finally {
            em.close();
        }
    }

    public Client findClientById(Long id) {

        EntityManager em = JPAUtil.getEntityManager();

        try {

            Client client = em.find(Client.class, id);

            if (client == null)
            {
                throw new EntityNotFoundException("Client introuvable : id=" + id);
            }

            return client;

        } finally {
            em.close();
        }
    }

    public Client updateClient(Long id, Client newClient) {

        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try
        {
            Client client = em.find(Client.class, id);

            if (client == null)
            {
                throw new EntityNotFoundException("Client introuvable : id=" + id);
            }

            client.setNom(newClient.getNom());
            client.setPrenom(newClient.getPrenom());
            client.setDateNaissance(newClient.getDateNaissance());
            client.setTelephone(newClient.getTelephone());
            client.setEmail(newClient.getEmail());
            client.setAdresse(newClient.getAdresse());
            client.setNumeroPiece(newClient.getNumeroPiece());
            client.setDateCreation(newClient.getDateCreation());
            client.setStatut(newClient.getStatut());

            tx.begin();

            em.merge(client);

            tx.commit();

            return client;

        } catch (Exception e) {

            if (tx.isActive()) {
                tx.rollback();
            }

            e.printStackTrace();
            throw e;

        } finally {
            em.close();
        }
    }

    public void deleteClient(Long id) {

        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try
        {
            Client client = em.find(Client.class, id);
            if (client == null) {
                throw new EntityNotFoundException("Client introuvable : id=" + id);
            }

            tx.begin();

            em.remove(client);

            tx.commit();

        } catch (Exception e) {

            if (tx.isActive()) {
                tx.rollback();
            }

            e.printStackTrace();
            throw e;

        } finally {
            em.close();
        }
    }

    public List<Client> searchClients(String keyword, int page)
    {

        EntityManager em = JPAUtil.getEntityManager();

        try
        {
            StringBuilder jpql = new StringBuilder("SELECT c FROM Client c WHERE 1=1");

            if (keyword != null && !keyword.isBlank())
            {
                jpql.append(" AND (" + "LOWER(c.nom) LIKE :keyword " + "OR LOWER(c.prenom) LIKE :keyword " + "OR LOWER(c.telephone) LIKE :keyword " + "OR LOWER(c.numeroPiece) LIKE :keyword" + ")");
            }

            jpql.append(" ORDER BY c.nom ASC");

            var query = em.createQuery(jpql.toString(), Client.class);

            if (keyword != null && !keyword.isBlank())
            {
                query.setParameter("keyword", "%" + keyword.toLowerCase() + "%");
            }

            int safePage = Math.max(page, 1);

            query.setFirstResult((safePage - 1) * PAGE_SIZE);

            query.setMaxResults(PAGE_SIZE);

            return query.getResultList();

        } finally {
            em.close();
        }
    }

    public long countSearchClients(String keyword) {

        EntityManager em = JPAUtil.getEntityManager();

        try {

            StringBuilder jpql = new StringBuilder("SELECT COUNT(c) FROM Client c WHERE 1=1");

            if (keyword != null && !keyword.isBlank())
            {
                jpql.append(
                        " AND (" + "LOWER(c.nom) LIKE :keyword " + "OR LOWER(c.prenom) LIKE :keyword " + "OR LOWER(c.telephone) LIKE :keyword " + "OR LOWER(c.numeroPiece) LIKE :keyword" + ")"
                );
            }

            var query = em.createQuery(jpql.toString(), Long.class);
            if (keyword != null && !keyword.isBlank())
            {
                query.setParameter("keyword", "%" + keyword.toLowerCase() + "%");
            }
            return query.getSingleResult();
        } finally {
            em.close();
        }
    }

    public int countAllClients() {
        EntityManager em = JPAUtil.getEntityManager();
        try
        {
            return em.createQuery("SELECT COUNT(c.id) FROM Client c", Long.class)
                    .getSingleResult()
                    .intValue();
        } finally {
            em.close();
        }
    }
}