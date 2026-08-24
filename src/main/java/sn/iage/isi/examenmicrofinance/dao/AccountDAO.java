package sn.iage.isi.examenmicrofinance.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.EntityTransaction;
import sn.iage.isi.examenmicrofinance.model.Account;
import sn.iage.isi.examenmicrofinance.model.Client;
import sn.iage.isi.examenmicrofinance.util.JPAUtil;
import java.util.List;

public class AccountDAO {

    private static final int PAGE_SIZE = 5;

    public Account createAccount(Account account, Long clientId) {

        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {

            Client client = em.find(Client.class, clientId);

            if (client == null)
            {
                throw new EntityNotFoundException("Client introuvable : id=" + clientId);
            }

            account.setClient(client);

            tx.begin();

            em.persist(account);

            tx.commit();

            return account;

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

    public List<Account> listAllAccounts() {

        EntityManager em = JPAUtil.getEntityManager();

        try
        {
            return em.createQuery("SELECT a FROM Account a " + "JOIN FETCH a.client " + "ORDER BY a.numeroCompte ASC", Account.class).getResultList();
        } finally {
            em.close();
        }
    }

    public Account findAccountById(Long id) {

        EntityManager em = JPAUtil.getEntityManager();

        try {

            Account account = em.createQuery("SELECT a FROM Account a " + "JOIN FETCH a.client " + "WHERE a.id = :id", Account.class)
                    .setParameter("id", id)
                    .getResultStream()
                    .findFirst()
                    .orElseThrow(() -> new EntityNotFoundException("Compte introuvable : id=" + id));

            return account;

        } finally {
            em.close();
        }
    }

    public Account findAccountByNumero(String numeroCompte) {

        EntityManager em = JPAUtil.getEntityManager();

        try {

            return em.createQuery("SELECT a FROM Account a " + "WHERE a.numeroCompte = :numero", Account.class)
                    .setParameter("numero", numeroCompte)
                    .getResultStream()
                    .findFirst()
                    .orElseThrow(() -> new EntityNotFoundException("Compte introuvable : numero=" + numeroCompte)
                    );
        } finally {
            em.close();
        }
    }

    public Account updateAccount(Long id, Account newAccount) {

        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {

            Account account = em.find(Account.class, id);

            if (account == null) {
                throw new EntityNotFoundException("Compte introuvable : id=" + id);
            }

            account.setType(newAccount.getType());
            account.setStatut(newAccount.getStatut());

            tx.begin();

            em.merge(account);

            tx.commit();

            return account;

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

    public void deleteAccount(Long id) {

        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {

            Account account = em.find(Account.class, id);

            if (account == null)
            {
                throw new EntityNotFoundException("Compte introuvable : id=" + id);
            }

            tx.begin();

            em.remove(account);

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

    public List<Account> listAccountsByClient(Long clientId) {
        EntityManager em = JPAUtil.getEntityManager();
        try
        {
            return em.createQuery("SELECT a FROM Account a " + "WHERE a.client.id = :clientId " + "ORDER BY a.numeroCompte ASC", Account.class)
                    .setParameter("clientId", clientId)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public List<Account> searchAccounts(String keyword, int page)
    {
        EntityManager em = JPAUtil.getEntityManager();

        try
        {
            StringBuilder jpql = new StringBuilder("SELECT a FROM Account a " + "JOIN FETCH a.client " + "WHERE 1=1");

            if (keyword != null && !keyword.isBlank())
            {
                jpql.append(" AND (" + "LOWER(a.numeroCompte) LIKE :keyword " + "OR LOWER(a.client.nom) LIKE :keyword " + "OR LOWER(a.client.prenom) LIKE :keyword" + ")");
            }

            jpql.append(" ORDER BY a.numeroCompte ASC");

            var query = em.createQuery(jpql.toString(), Account.class);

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

    /**
     * Compter les comptes correspondant à la recherche.
     */
    public long countSearchAccounts(String keyword) {

        EntityManager em = JPAUtil.getEntityManager();

        try {

            StringBuilder jpql = new StringBuilder(
                    "SELECT COUNT(a) FROM Account a WHERE 1=1"
            );

            if (keyword != null && !keyword.isBlank()) {

                jpql.append(
                        " AND (" +
                                "LOWER(a.numeroCompte) LIKE :keyword " +
                                "OR LOWER(a.client.nom) LIKE :keyword " +
                                "OR LOWER(a.client.prenom) LIKE :keyword" +
                                ")"
                );
            }

            var query = em.createQuery(
                    jpql.toString(),
                    Long.class
            );

            if (keyword != null && !keyword.isBlank()) {

                query.setParameter(
                        "keyword",
                        "%" + keyword.toLowerCase() + "%"
                );
            }

            return query.getSingleResult();

        } finally {
            em.close();
        }
    }

    /**
     * Compter tous les comptes.
     */
    public int countAllAccounts() {

        EntityManager em = JPAUtil.getEntityManager();

        try {

            return em.createQuery(
                            "SELECT COUNT(a.id) FROM Account a",
                            Long.class
                    )
                    .getSingleResult()
                    .intValue();

        } finally {
            em.close();
        }
    }
}