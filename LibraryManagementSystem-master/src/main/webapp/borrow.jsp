<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Borrow Books</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h1>Borrow / Return Books</h1>

    <form action="BorrowServlet" method="post" class="form-box">
        <input type="hidden" name="action" value="borrow">

        <label>Select User:</label>
        <select name="userId" required>
            <option value="">-- Choose User --</option>
            <c:forEach var="user" items="${userList}">
                <option value="${user.id}">${user.username}</option>
            </c:forEach>
        </select>

        <label>Select Book:</label>
        <select name="bookId" required>
            <option value="">-- Choose Book --</option>
            <c:forEach var="book" items="${bookList}">
                <option value="${book.id}">${book.title}</option>
            </c:forEach>
        </select>

        <button type="submit">Borrow Book</button>
    </form>

    <h2>Borrowed Books</h2>
    <table>
        <thead>
        <tr>
            <th>Borrow ID</th>
            <th>User</th>
            <th>Book</th>
            <th>Borrow Date</th>
            <th>Action</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="record" items="${borrowList}">
            <tr>
                <td>${record.id}</td>
                <td>${record.user.username}</td>
                <td>${record.book.title}</td>
                <td>${record.borrowDate}</td>
                <td>
                    <form action="BorrowServlet" method="post" class="inline-form">
                        <input type="hidden" name="action" value="return">
                        <input type="hidden" name="id" value="${record.id}">
                        <button type="submit" class="return-btn">Return</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <a href="index.jsp" class="back-link">← Back to Dashboard</a>
</div>
</body>
</html>
