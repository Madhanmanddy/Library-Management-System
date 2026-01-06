<%
if (session.getAttribute("student") == null) {
    response.sendRedirect("studentLogin.jsp");
    return;
}
%>

<jsp:include page="/common/header.jsp" />

  <h2 class="mb-4">Welcome Student</h2>

  <div class="list-group">
    <a href="<%= request.getContextPath() %>/ViewBookServlet" class="list-group-item list-group-item-action">
      📚 View Books
    </a>

    <a href="<%= request.getContextPath() %>/StudentIssuedBooksServlet" class="list-group-item list-group-item-action">
      🔄 My Issued Books
    </a>

    <a href="<%= request.getContextPath() %>/LogoutServlet" class="list-group-item list-group-item-action text-danger">
      🚪 Logout
    </a>
  </div>

  
  <jsp:include page="/common/footer.jsp" />
  