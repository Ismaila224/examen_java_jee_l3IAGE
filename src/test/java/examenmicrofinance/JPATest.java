package examenmicrofinance;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import sn.iage.isi.examenmicrofinance.dao.UserDAO;
import sn.iage.isi.examenmicrofinance.model.User;
import sn.iage.isi.examenmicrofinance.util.JPAUtil;
import sn.iage.isi.examenmicrofinance.util.Tools;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class JPATest {

    @Test
    void testConnexionJPA() {

        EntityManager entityManager = JPAUtil.getEntityManager();

        assertNotNull(entityManager);
        System.out.println("=================================");
        System.out.println("Connexion JPA réussie !");
        System.out.println("EntityManager : " + entityManager);
        System.out.println("=================================");

        entityManager.close();
        JPAUtil.close();
    }

    @Test
    void testAdmin() {

        UserDAO userDAO = new UserDAO();

        User user = userDAO.findByLogin("admin");

        System.out.println("USER = " + user);

        if (user != null) {

            System.out.println(
                    "Login = " + user.getLogin()
            );

            System.out.println(
                    "Actif = " + user.isActif()
            );

            System.out.println(
                    "Mot de passe DB = " +
                            user.getMotDePasse()
            );

            System.out.println(
                    "Hash de 1234 = " +
                            Tools.hashPassword("1234")
            );
        }
    }

    @Test
    void createAdmin() {

        UserDAO userDAO = new UserDAO();

        User user = User.builder()
                .nom("DIALLO")
                .prenom("Ismail")
                .login("admin")
                .motDePasse(
                        Tools.hashPassword("1234")
                )
                .role(User.Role.ADMIN)
                .actif(true)
                .build();

        userDAO.save(user);

        System.out.println(
                "Utilisateur admin créé avec succès."
        );
    }
}