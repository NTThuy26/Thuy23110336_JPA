package nt.thuy.dao.impl;

import jakarta.persistence.*;

import nt.thuy.configs.JPAConfig;
import nt.thuy.dao.UserDao;
import nt.thuy.entity.User;

public class UserDaoImpl implements UserDao{

	@Override
    public User findByUsername(String username) {
        EntityManager em = JPAConfig.getEntityManager();
        try {
            TypedQuery<User> query = em.createQuery(
                "SELECT u FROM User u WHERE u.username = :username", User.class);
            query.setParameter("username", username);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }
}
