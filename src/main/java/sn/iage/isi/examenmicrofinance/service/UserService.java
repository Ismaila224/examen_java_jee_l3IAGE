package sn.iage.isi.examenmicrofinance.service;

import sn.iage.isi.examenmicrofinance.dao.UserDAO;
import sn.iage.isi.examenmicrofinance.model.User;

import java.util.List;

public class UserService {

    private final UserDAO userDAO;

    public UserService() {
        this.userDAO = new UserDAO();
    }

    public User authenticate(String login, String motDePasse) {

        if (login == null || login.isBlank()) {
            throw new IllegalArgumentException(
                    "Le login est obligatoire."
            );
        }

        if (motDePasse == null || motDePasse.isBlank()) {
            throw new IllegalArgumentException(
                    "Le mot de passe est obligatoire."
            );
        }

        User user = userDAO.findByLogin(login);

        if (user == null) {
            throw new IllegalArgumentException(
                    "Login ou mot de passe incorrect."
            );
        }

        if (!user.isActif()) {
            throw new IllegalStateException(
                    "Cet utilisateur est désactivé."
            );
        }

        if (!motDePasse.equals(user.getMotDePasse())) {
            throw new IllegalArgumentException(
                    "Login ou mot de passe incorrect."
            );
        }

        return user;
    }

    public User findById(Long id) {
        return userDAO.findById(id);
    }

    public User findByLogin(String login) {
        return userDAO.findByLogin(login);
    }

    public List<User> findAll() {
        return userDAO.findAll();
    }

    public void save(User user) {
        userDAO.save(user);
    }

    public void update(User user) {
        userDAO.update(user);
    }

    public void delete(Long id) {
        userDAO.delete(id);
    }
}