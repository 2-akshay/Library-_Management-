<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Library Management</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body class="container">
  <header class="header">
    <h1>Library Management System</h1>
  </header>

  <main class="main">
    <nav class="nav-cards">
      <a class="card" href="${pageContext.request.contextPath}/books">Books</a>
      <a class="card" href="${pageContext.request.contextPath}/users">Users</a>
      <a class="card" href="${pageContext.request.contextPath}/borrow">Borrow/Return</a>
    </nav>
  </main>

  <footer class="footer">
    <small>&copy; 2025 Library</small>
  </footer>
</body>
</html>
