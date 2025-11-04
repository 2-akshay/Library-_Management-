<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Books</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body class="container">
  <header class="header">
    <h1>Books</h1>
    <a class="btn" href="${pageContext.request.contextPath}/books?action=new">Add Book</a>
    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/">Home</a>
  </header>

  <main class="main">
    <table class="table">
      <thead>
      <tr><th>Title</th><th>Author</th><th>ISBN</th><th>Available</th><th>Actions</th></tr>
      </thead>
      <tbody>
      <c:forEach var="b" items="${books}">
        <tr>
          <td>${b.title}</td>
          <td>${b.author}</td>
          <td>${b.isbn}</td>
          <td>${b.availableCopies}/${b.totalCopies}</td>
          <td>
            <a class="link" href="${pageContext.request.contextPath}/books?action=edit&id=${b.id}">Edit</a> |
            <a class="link" href="${pageContext.request.contextPath}/books?action=delete&id=${b.id}" onclick="return confirm('Delete?');">Delete</a>
          </td>
        </tr>
      </c:forEach>
      </tbody>
    </table>
  </main>

  <footer class="footer"><small>Library</small></footer>
</body>
</html>
