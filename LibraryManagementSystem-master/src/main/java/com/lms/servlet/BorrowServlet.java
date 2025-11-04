package com.lms.servlet;

import com.lms.model.BorrowRecord;
import com.lms.model.Book;
import com.lms.model.User;
import com.lms.util.JPAUtil;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Date;
import java.util.List;

@WebServlet("/BorrowServlet")
public class BorrowServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            if ("borrow".equals(action)) {
                int userId = Integer.parseInt(request.getParameter("userId"));
                int bookId = Integer.parseInt(request.getParameter("bookId"));

                User user = em.find(User.class, userId);
                Book book = em.find(Book.class, bookId);

                if (user != null && book != null) {
                    BorrowRecord borrow = new BorrowRecord();
                    borrow.setUser(user);
                    borrow.setBook(book);
                    borrow.setBorrowDate(new Date());
                    borrow.setReturnDate(null);

                    em.persist(borrow);
                }

            } else if ("return".equals(action)) {
                int borrowId = Integer.parseInt(request.getParameter("borrowId"));
                BorrowRecord borrow = em.find(BorrowRecord.class, borrowId);
                if (borrow != null && borrow.getReturnDate() == null) {
                    borrow.setReturnDate(new Date());
                    em.merge(borrow);
                }
            }

            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }

        response.sendRedirect("borrow.jsp");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        EntityManager em = JPAUtil.getEntityManager();
        List<BorrowRecord> borrows = em.createQuery("SELECT b FROM Borrow b", BorrowRecord.class).getResultList();
        request.setAttribute("borrows", borrows);
        em.close();

        request.getRequestDispatcher("borrow.jsp").forward(request, response);
    }
}

