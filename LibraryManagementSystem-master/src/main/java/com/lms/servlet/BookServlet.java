package com.lms.servlet;

import com.lms.dao.BookDAO;
import com.lms.model.Book;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/books")
public class BookServlet extends HttpServlet {
    private BookDAO bookDAO = new BookDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "new":
                req.getRequestDispatcher("/book-form.jsp").forward(req, resp);
                break;
            case "edit":
                Long id = Long.parseLong(req.getParameter("id"));
                Book book = bookDAO.find(id);
                req.setAttribute("book", book);
                req.getRequestDispatcher("/book-form.jsp").forward(req, resp);
                break;
            case "delete":
                Long delId = Long.parseLong(req.getParameter("id"));
                bookDAO.delete(delId);
                resp.sendRedirect(req.getContextPath() + "/books");
                break;
            default: // list
                List<Book> books = bookDAO.findAll();
                req.setAttribute("books", books);
                req.getRequestDispatcher("/books.jsp").forward(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getParameter("id");
        String title = req.getParameter("title");
        String author = req.getParameter("author");
        String isbn = req.getParameter("isbn");
        int copies = Integer.parseInt(req.getParameter("totalCopies"));

        Book book;
        if (idStr == null || idStr.isEmpty()) {
            book = new Book(title, author, isbn, copies);
        } else {
            Long id = Long.parseLong(idStr);
            book = bookDAO.find(id);
            book.setTitle(title);
            book.setAuthor(author);
            book.setIsbn(isbn);
            int prevTotal = book.getTotalCopies();
            // adjust available copies relative to total change
            book.setTotalCopies(copies);
            int diff = copies - prevTotal;
            book.setAvailableCopies(book.getAvailableCopies() + diff);
        }
        bookDAO.save(book);
        resp.sendRedirect(req.getContextPath() + "/books");
    }
}

