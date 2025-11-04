package com.lms.dao;

import com.lms.model.Book;
import com.lms.model.BorrowRecord;
import com.lms.model.User;
import com.lms.util.JPAUtil;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class BorrowDAO {
    public void borrow(User user, Book book, BorrowRecord record) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            // merge user/book to managed
            user = em.merge(user);
            book = em.merge(book);
            if (book.getAvailableCopies() <= 0) {
                throw new RuntimeException("No available copies");
            }
            book.setAvailableCopies(book.getAvailableCopies() - 1);
            em.persist(record);
            em.getTransaction().commit();
        } finally { em.close(); }
    }

    public void returnBook(BorrowRecord record) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            BorrowRecord managed = em.find(BorrowRecord.class, record.getId());
            if (managed != null && managed.getReturnDate() == null) {
                managed.setReturnDate(record.getReturnDate());
                Book book = managed.getBook();
                book = em.merge(book);
                book.setAvailableCopies(book.getAvailableCopies() + 1);
            }
            em.getTransaction().commit();
        } finally { em.close(); }
    }

    public List<BorrowRecord> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<BorrowRecord> q = em.createQuery("SELECT b FROM BorrowRecord b", BorrowRecord.class);
            return q.getResultList();
        } finally { em.close(); }
    }
}

