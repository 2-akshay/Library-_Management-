package com.lms.dao;

import com.lms.model.User;
import com.lms.util.JPAUtil;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class UserDAO {
    public void save(User user) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            if (user.getId() == null) em.persist(user);
            else em.merge(user);
            em.getTransaction().commit();
        } finally { em.close(); }
    }
    public User find(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try { return em.find(User.class, id); } finally { em.close(); }
    }
    public List<User> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<User> q = em.createQuery("SELECT u FROM User u", User.class);
            return q.getResultList();
        } finally { em.close(); }
    }
    public void delete(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            User u = em.find(User.class, id);
            if (u != null) em.remove(u);
            em.getTransaction().commit();
        } finally { em.close(); }
    }
}

