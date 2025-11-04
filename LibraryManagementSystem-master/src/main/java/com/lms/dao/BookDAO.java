package com.lms.dao;

import com.lms.model.Book;
import com.lms.util.JPAUtil;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class BookDAO {

    public void save(Book book) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            if (book.getId() == null) em.persist(book);
            else em.merge(book);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public Book find(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Book.class, id);
        } finally {
            em.close();
        }
    }

    public List<Book> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Book> q = em.createQuery("SELECT b FROM Book b", Book.class);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Book b = em.find(Book.class, id);
            if (b != null) em.remove(b);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}

