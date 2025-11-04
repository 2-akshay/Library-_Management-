<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title><c:choose><c:when test="${not empty book}">Edit Book</c:when><c:otherwise>New Book</c:otherwise></c:choose></title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body class="container">
  <header class="header">
    <h1><c:choose><c:when test="${not empty book}">Edit Book</c:when><c:otherwise>New Book</c:otherwise></c:choose></h1>
    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/books">Back</a>
  </header>

  <main class="main">
    <form method="post" action="${pageContext.request.contextPath}/books">
      <input type="hidden" name="id" value="${book.id}"/>
      <div class="form-row">
        <label>Title</label>
        <input type="text" name="title" value="${book.title}" required/>
      </div>
      <div class="form-row">
        <label>Author</label>
        <input type="text" name="author" value="${book.author}"/>
      </div>
      <div class="form-row">
        <label>ISBN</label>
        <input type="text" name="isbn" value="${book.isbn}"/>
      </div>
      <div class="form-row">
        <label>Total Copies</label>
        <input type="number" name="totalCopies" value="${book.totalCopies != null ? book.totalCopies : 1}" min="1"/>
      </div>
      <div class="form-row">
        <button class="btn" type="submit">Save</button>
      </div>
    </form>
  </main>

  <footer class="footer"><small>Library</small></footer>
</body>
</html>
