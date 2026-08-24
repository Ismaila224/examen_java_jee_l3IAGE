package sn.iage.isi.examenmicrofinance.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.EntityTransaction;
import sn.iage.isi.examenmicrofinance.model.Account;
import sn.iage.isi.examenmicrofinance.model.Operation;
import sn.iage.isi.examenmicrofinance.model.User;
import sn.iage.isi.examenmicrofinance.util.JPAUtil;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class OperationDAO {

    private static final int PAGE_SIZE = 5;

    public Operation deposit(
            Long accountId,
            Long userId,
            BigDecimal montant,
            String description
    ) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            Account account = em.find(Account.class, accountId);

            if (account == null) {
                throw new EntityNotFoundException("Compte introuvable.");
            }

            User user = em.find(User.class, userId);

            if (user == null) {
                throw new EntityNotFoundException("Utilisateur introuvable.");
            }

            if (account.getStatut() != Account.Statut.ACTIF) {
                throw new IllegalStateException("Le compte n'est pas actif.");
            }

            if (montant == null ||
                    montant.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException(
                        "Le montant doit être supérieur à zéro."
                );
            }

            EntityTransaction transaction = em.getTransaction();
            transaction.begin();

            account.setSolde(
                    account.getSolde().add(montant)
            );

            Operation operation = Operation.builder()
                    .reference(generateReference())
                    .type(Operation.Type.DEPOT)
                    .montant(montant)
                    .dateOperation(LocalDateTime.now())
                    .description(description)
                    .account(account)
                    .user(user)
                    .build();

            em.persist(operation);

            transaction.commit();

            return operation;

        } catch (Exception e) {
            EntityTransaction transaction = em.getTransaction();

            if (transaction.isActive()) {
                transaction.rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }

    public Operation withdraw(
            Long accountId,
            Long userId,
            BigDecimal montant,
            String description
    ) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            Account account = em.find(Account.class, accountId);

            if (account == null) {
                throw new EntityNotFoundException(
                        "Compte introuvable."
                );
            }

            User user = em.find(User.class, userId);

            if (user == null) {
                throw new EntityNotFoundException(
                        "Utilisateur introuvable."
                );
            }

            if (account.getStatut() != Account.Statut.ACTIF) {
                throw new IllegalStateException(
                        "Le compte n'est pas actif."
                );
            }

            if (montant == null ||
                    montant.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException(
                        "Le montant doit être supérieur à zéro."
                );
            }

            if (account.getSolde().compareTo(montant) < 0) {
                throw new IllegalStateException(
                        "Solde insuffisant."
                );
            }

            EntityTransaction transaction = em.getTransaction();
            transaction.begin();

            account.setSolde(
                    account.getSolde().subtract(montant)
            );

            Operation operation = Operation.builder()
                    .reference(generateReference())
                    .type(Operation.Type.RETRAIT)
                    .montant(montant)
                    .dateOperation(LocalDateTime.now())
                    .description(description)
                    .account(account)
                    .user(user)
                    .build();

            em.persist(operation);

            transaction.commit();

            return operation;

        } catch (Exception e) {
            EntityTransaction transaction = em.getTransaction();

            if (transaction.isActive()) {
                transaction.rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }

    public void transfer(
            Long sourceAccountId,
            Long destinationAccountId,
            Long userId,
            BigDecimal montant,
            String description
    ) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            if (sourceAccountId.equals(destinationAccountId)) {
                throw new IllegalArgumentException(
                        "Les comptes source et destination doivent être différents."
                );
            }

            Account source =
                    em.find(Account.class, sourceAccountId);

            if (source == null) {
                throw new EntityNotFoundException(
                        "Compte source introuvable."
                );
            }

            Account destination =
                    em.find(Account.class, destinationAccountId);

            if (destination == null) {
                throw new EntityNotFoundException(
                        "Compte destination introuvable."
                );
            }

            User user = em.find(User.class, userId);

            if (user == null) {
                throw new EntityNotFoundException(
                        "Utilisateur introuvable."
                );
            }

            if (source.getStatut() != Account.Statut.ACTIF) {
                throw new IllegalStateException(
                        "Le compte source n'est pas actif."
                );
            }

            if (destination.getStatut() != Account.Statut.ACTIF) {
                throw new IllegalStateException(
                        "Le compte destination n'est pas actif."
                );
            }

            if (montant == null ||
                    montant.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException(
                        "Le montant doit être supérieur à zéro."
                );
            }

            if (source.getSolde().compareTo(montant) < 0) {
                throw new IllegalStateException(
                        "Solde insuffisant."
                );
            }

            EntityTransaction transaction = em.getTransaction();
            transaction.begin();

            source.setSolde(
                    source.getSolde().subtract(montant)
            );

            destination.setSolde(
                    destination.getSolde().add(montant)
            );

            LocalDateTime date = LocalDateTime.now();

            Operation operationSource = Operation.builder()
                    .reference(generateReference())
                    .type(Operation.Type.VIREMENT)
                    .montant(montant)
                    .dateOperation(date)
                    .description(
                            description +
                                    " - Vers " +
                                    destination.getNumeroCompte()
                    )
                    .account(source)
                    .user(user)
                    .build();

            Operation operationDestination = Operation.builder()
                    .reference(generateReference())
                    .type(Operation.Type.VIREMENT)
                    .montant(montant)
                    .dateOperation(date)
                    .description(
                            description +
                                    " - Depuis " +
                                    source.getNumeroCompte()
                    )
                    .account(destination)
                    .user(user)
                    .build();

            em.persist(operationSource);
            em.persist(operationDestination);

            transaction.commit();

        } catch (Exception e) {
            EntityTransaction transaction = em.getTransaction();

            if (transaction.isActive()) {
                transaction.rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }

    public Operation findById(Long id) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                            "SELECT o FROM Operation o " +
                                    "JOIN FETCH o.account " +
                                    "JOIN FETCH o.user " +
                                    "WHERE o.id = :id",
                            Operation.class
                    )
                    .setParameter("id", id)
                    .getResultStream()
                    .findFirst()
                    .orElseThrow(() ->
                            new EntityNotFoundException(
                                    "Opération introuvable : id=" + id
                            )
                    );

        } finally {
            em.close();
        }
    }

    public List<Operation> searchOperations(
            String keyword,
            Operation.Type type,
            Long accountId,
            int page
    ) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            StringBuilder jpql = new StringBuilder(
                    "SELECT o FROM Operation o " +
                            "JOIN FETCH o.account " +
                            "JOIN FETCH o.user " +
                            "WHERE 1=1"
            );

            if (keyword != null && !keyword.isBlank()) {
                jpql.append(
                        " AND (" +
                                "LOWER(o.reference) LIKE :keyword " +
                                "OR LOWER(o.description) LIKE :keyword " +
                                "OR LOWER(o.account.numeroCompte) LIKE :keyword" +
                                ")"
                );
            }

            if (type != null) {
                jpql.append(
                        " AND o.type = :type"
                );
            }

            if (accountId != null) {
                jpql.append(
                        " AND o.account.id = :accountId"
                );
            }

            jpql.append(
                    " ORDER BY o.dateOperation DESC"
            );

            var query = em.createQuery(
                    jpql.toString(),
                    Operation.class
            );

            if (keyword != null && !keyword.isBlank()) {
                query.setParameter(
                        "keyword",
                        "%" + keyword.toLowerCase() + "%"
                );
            }

            if (type != null) {
                query.setParameter("type", type);
            }

            if (accountId != null) {
                query.setParameter("accountId", accountId);
            }

            int safePage = Math.max(page, 1);

            query.setFirstResult(
                    (safePage - 1) * PAGE_SIZE
            );

            query.setMaxResults(PAGE_SIZE);

            return query.getResultList();

        } finally {
            em.close();
        }
    }

    public long countSearchOperations(
            String keyword,
            Operation.Type type,
            Long accountId
    ) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            StringBuilder jpql = new StringBuilder(
                    "SELECT COUNT(o) " +
                            "FROM Operation o " +
                            "WHERE 1=1"
            );

            if (keyword != null && !keyword.isBlank()) {
                jpql.append(
                        " AND (" +
                                "LOWER(o.reference) LIKE :keyword " +
                                "OR LOWER(o.description) LIKE :keyword " +
                                "OR LOWER(o.account.numeroCompte) LIKE :keyword" +
                                ")"
                );
            }

            if (type != null) {
                jpql.append(
                        " AND o.type = :type"
                );
            }

            if (accountId != null) {
                jpql.append(
                        " AND o.account.id = :accountId"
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

            if (type != null) {
                query.setParameter("type", type);
            }

            if (accountId != null) {
                query.setParameter("accountId", accountId);
            }

            return query.getSingleResult();

        } finally {
            em.close();
        }
    }

    public List<Operation> listAllOperations() {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                    "SELECT o FROM Operation o " +
                            "JOIN FETCH o.account " +
                            "JOIN FETCH o.user " +
                            "ORDER BY o.dateOperation DESC",
                    Operation.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    public List<Operation> listAllOperationsByAccount(
            Long accountId
    ) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                            "SELECT o FROM Operation o " +
                                    "JOIN FETCH o.account " +
                                    "JOIN FETCH o.user " +
                                    "WHERE o.account.id = :accountId " +
                                    "ORDER BY o.dateOperation DESC",
                            Operation.class
                    )
                    .setParameter("accountId", accountId)
                    .getResultList();

        } finally {
            em.close();
        }
    }

    public long countAllOperations() {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                    "SELECT COUNT(o) FROM Operation o",
                    Long.class
            ).getSingleResult();

        } finally {
            em.close();
        }
    }

    private String generateReference() {
        return "OP-" +
                UUID.randomUUID()
                        .toString()
                        .substring(0, 8)
                        .toUpperCase();
    }
}