package sn.iage.isi.examenmicrofinance.service;

import sn.iage.isi.examenmicrofinance.dao.AccountDAO;
import sn.iage.isi.examenmicrofinance.model.Account;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Random;

public class AccountService {

    private final AccountDAO accountDAO;
    public AccountService() {
        this.accountDAO = new AccountDAO();
    }

    public Account createAccount(Long clientId, Account.Type type, BigDecimal depotInitial)
    {
        if (clientId == null)
        {
            throw new IllegalArgumentException("Le client est obligatoire.");
        }

        if (type == null)
        {
            throw new IllegalArgumentException("Le type de compte est obligatoire.");
        }

        if (depotInitial == null || depotInitial.compareTo(BigDecimal.ZERO) < 0)
        {
            throw new IllegalArgumentException("Le dépôt initial doit être positif ou nul.");
        }

        Account account = Account.builder()
                .numeroCompte(generateNumeroCompte())
                .type(type)
                .solde(depotInitial)
                .dateOuverture(LocalDate.now())
                .statut(Account.Statut.ACTIF)
                .build();

        return accountDAO.createAccount(account, clientId);
    }

    private String generateNumeroCompte()
    {
        Random random = new Random();
        String numero;
        do
        {
            numero = String.format("100%06d", random.nextInt(1_000_000));
        } while (
                numeroExiste(numero)
        );
        return numero;
    }

    private boolean numeroExiste(String numero) {

        try
        {
            accountDAO.findAccountByNumero(numero);
            return true;
        } catch (Exception e)
        {
            return false;
        }
    }

    public Account findById(Long id) {
        return accountDAO.findAccountById(id);
    }

    public Account findByNumero(String numero) {
        return accountDAO.findAccountByNumero(numero);
    }

    public List<Account> findAll() {
        return accountDAO.listAllAccounts();
    }

    public List<Account> findByClient(Long clientId) {
        return accountDAO.listAccountsByClient(clientId);
    }

    public Account updateAccount(Long id, Account account) {

        if (id == null) {
            throw new IllegalArgumentException("L'identifiant du compte est obligatoire.");
        }

        if (account.getType() == null) {
            throw new IllegalArgumentException("Le type du compte est obligatoire.");
        }

        if (account.getStatut() == null) {
            throw new IllegalArgumentException("Le statut du compte est obligatoire.");
        }

        return accountDAO.updateAccount(id, account);
    }

    public void deleteAccount(Long id) {

        if (id == null) {
            throw new IllegalArgumentException("L'identifiant du compte est obligatoire.");
        }
        accountDAO.deleteAccount(id);
    }

    public List<Account> search(String keyword, int page)
    {
        return accountDAO.searchAccounts(keyword, page);
    }

    public long countSearch(String keyword)
    {
        return accountDAO.countSearchAccounts(keyword);
    }

    public int countAll()
    {
        return accountDAO.countAllAccounts();
    }

    public int getTotalPages(String keyword)
    {
        long total = countSearch(keyword);
        return (int) Math.ceil((double) total / 5);
    }
}