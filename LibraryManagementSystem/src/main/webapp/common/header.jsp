<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" session="true" %>

<!DOCTYPE html>
<html>
<head>
    <title>Library Management System</title>
    <meta charset="UTF-8">

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">

    <!-- Sticky footer layout -->
    <style>
        html, body {
            height: 100%;
            margin: 0;
        }

        body {
            display: flex;
            flex-direction: column;
        }

        .page-content {
            flex: 1;
        }
    </style>
</head>

<body>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
  <div class="container-fluid">
    <a class="navbar-brand" href="<%= request.getContextPath() %>/index.jsp">
        <i class="bi bi-book"></i> LMS
    </a>

    <div class="collapse navbar-collapse">
      <ul class="navbar-nav ms-auto">

        <% if (session.getAttribute("admin") != null) { %>
            <li class="nav-item">
              <a class="nav-link" href="<%= request.getContextPath() %>/admin/adminDashboard.jsp">Admin Dashboard</a>
            </li>
            <li class="nav-item">
              <a class="nav-link" href="<%= request.getContextPath() %>/AdminIssuedBooksServlet">Issued History</a>
            </li>
        <% } %>

        <% if (session.getAttribute("student") != null) { %>
            <li class="nav-item">
              <a class="nav-link" href="<%= request.getContextPath() %>/student/studentDashboard.jsp">Dashboard</a>
            </li>
            <li class="nav-item">
              <a class="nav-link" href="<%= request.getContextPath() %>/StudentIssuedBooksServlet">My Books</a>
            </li>
        <% } %>

        <% if (session.getAttribute("admin") != null || session.getAttribute("student") != null) { %>
            <li class="nav-item">
              <a class="nav-link text-danger" href="<%= request.getContextPath() %>/LogoutServlet">Logout</a>
            </li>
        <% } %>

      </ul>
    </div>
  </div>
</nav>

<!-- PAGE CONTENT START -->
<div class="container page-content mt-4">
