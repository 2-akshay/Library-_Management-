package com.lms.servlet;

import com.lms.model.User;
import com.lms.util.JPAUtil;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/UserServlet")
public class UserServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            if ("add".equals(action)) {
                String name = request.getParameter("name");
                String email = request.getParameter("email");

                User user = new User();
                user.setName(name);
                user.setEmail(email);

                em.persist(user);

            } else if ("delete".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                User user = em.find(User.class, id);
                if (user != null) {
                    em.remove(user);
                }

            } else if ("update".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                String name = request.getParameter("name");
                String email = request.getParameter("email");

                User user = em.find(User.class, id);
                if (user != null) {
                    user.setName(name);
                    user.setEmail(email);
                    em.merge(user);
                }
            }

            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }

        response.sendRedirect("users.jsp");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        EntityManager em = JPAUtil.getEntityManager();
        List<User> users = em.createQuery("SELECT u FROM User u", User.class).getResultList();
        request.setAttribute("users", users);
        em.close();

        request.getRequestDispatcher("users.jsp").forward(request, response);
    }
}
