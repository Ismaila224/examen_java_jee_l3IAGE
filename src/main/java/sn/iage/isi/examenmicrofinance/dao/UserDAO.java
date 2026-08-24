package sn.iage.isi.examenmicrofinance.dao;

import jakarta.persistence.EntityManager;
import sn.iage.isi.examenmicrofinance.model.User;
import sn.iage.isi.examenmicrofinance.util.JPAUtil;
import java.util.List;

public class UserDAO {

    public List<User> findAll()
    {
        EntityManager em = JPAUtil.getEntityManager();
        try
        {
            return em.createQuery("SELECT u FROM User u ORDER BY u.nom, u.prenom", User.class).getResultList();
        } finally {
            em.close();
        }
    }

    public User findById(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try
        {
            return em.find(User.class, id);
        } finally {
            em.close();
        }
    }

    public User findByLogin(String login) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<User> result = em.createQuery("SELECT u FROM User u WHERE u.login = :login", User.class)
                    .setParameter("login", login)
                    .getResultList();
            return result.isEmpty() ? null : result.get(0);
        } finally {
            em.close();
        }
    }

    public void save(User user) {
        EntityManager em = JPAUtil.getEntityManager();
        try
        {
            em.getTransaction().begin();
            em.persist(user);
            em.getTransaction().commit();

        } catch (Exception e)
        {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public void update(User user)
    {
        EntityManager em = JPAUtil.getEntityManager();
        try
        {
            em.getTransaction().begin();
            User managed = em.find(User.class, user.getId());

            if (managed != null)
            {
                managed.setNom(user.getNom());
                managed.setPrenom(user.getPrenom());
                managed.setLogin(user.getLogin());
                managed.setRole(user.getRole());
                managed.setActif(user.isActif());

                if (user.getMotDePasse() != null && !user.getMotDePasse().isBlank())
                {
                    managed.setMotDePasse(user.getMotDePasse());
                }
            }

            em.getTransaction().commit();

        } catch (Exception e)
        {
            if (em.getTransaction().isActive())
            {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try
        {
            em.getTransaction().begin();
            User user = em.find(User.class, id);
            if (user != null)
            {
                em.remove(user);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive())
            {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
}