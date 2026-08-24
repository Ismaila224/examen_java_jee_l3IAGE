package sn.iage.isi.examenmicrofinance.service;

import sn.iage.isi.examenmicrofinance.dao.OperationDAO;
import sn.iage.isi.examenmicrofinance.model.Operation;

import java.math.BigDecimal;
import java.util.List;

public class OperationService {

    private final OperationDAO operationDAO;

    public OperationService() {
        this.operationDAO = new OperationDAO();
    }

    public Operation deposit(
            Long accountId,
            Long userId,
            BigDecimal montant,
            String description
    ) {
        validateMontant(montant);

        if (accountId == null) {
            throw new IllegalArgumentException(
                    "Le compte est obligatoire."
            );
        }

        if (userId == null) {
            throw new IllegalArgumentException(
                    "L'utilisateur est obligatoire."
            );
        }

        return operationDAO.deposit(
                accountId,
                userId,
                montant,
                description
        );
    }

    public Operation withdraw(
            Long accountId,
            Long userId,
            BigDecimal montant,
            String description
    ) {
        validateMontant(montant);

        if (accountId == null) {
            throw new IllegalArgumentException(
                    "Le compte est obligatoire."
            );
        }

        if (userId == null) {
            throw new IllegalArgumentException(
                    "L'utilisateur est obligatoire."
            );
        }

        return operationDAO.withdraw(
                accountId,
                userId,
                montant,
                description
        );
    }

    public void transfer(
            Long sourceAccountId,
            Long destinationAccountId,
            Long userId,
            BigDecimal montant,
            String description
    ) {
        validateMontant(montant);

        if (sourceAccountId == null ||
                destinationAccountId == null) {
            throw new IllegalArgumentException(
                    "Les comptes source et destination sont obligatoires."
            );
        }

        if (userId == null) {
            throw new IllegalArgumentException(
                    "L'utilisateur est obligatoire."
            );
        }

        if (sourceAccountId.equals(destinationAccountId)) {
            throw new IllegalArgumentException(
                    "Les comptes source et destination doivent être différents."
            );
        }

        operationDAO.transfer(
                sourceAccountId,
                destinationAccountId,
                userId,
                montant,
                description
        );
    }

    public List<Operation> search(
            String keyword,
            Operation.Type type,
            Long accountId,
            int page
    ) {
        return operationDAO.searchOperations(
                keyword,
                type,
                accountId,
                page
        );
    }

    public long countSearch(
            String keyword,
            Operation.Type type,
            Long accountId
    ) {
        return operationDAO.countSearchOperations(
                keyword,
                type,
                accountId
        );
    }

    public int getTotalPages(
            String keyword,
            Operation.Type type,
            Long accountId
    ) {
        long total = countSearch(
                keyword,
                type,
                accountId
        );

        return (int) Math.ceil(
                (double) total / 5
        );
    }

    public List<Operation> getAllOperations() {
        return operationDAO.listAllOperations();
    }

    public List<Operation> getAllAccountOperations(
            Long accountId
    ) {
        if (accountId == null) {
            throw new IllegalArgumentException(
                    "Le compte est obligatoire."
            );
        }

        return operationDAO.listAllOperationsByAccount(
                accountId
        );
    }

    public long countAllOperations() {
        return operationDAO.countAllOperations();
    }

    public Operation findById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException(
                    "L'identifiant est obligatoire."
            );
        }

        return operationDAO.findById(id);
    }

    private void validateMontant(BigDecimal montant) {
        if (montant == null) {
            throw new IllegalArgumentException(
                    "Le montant est obligatoire."
            );
        }

        if (montant.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Le montant doit être supérieur à 0."
            );
        }
    }
}