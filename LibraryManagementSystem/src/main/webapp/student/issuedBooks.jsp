<%@ page import="java.util.List" %>
<%@ page import="com.model.IssuedBook" %>

<jsp:include page="/common/header.jsp" />

 <h3 class="mb-4 text-center">My Issued Books</h3>

  <table class="table table-bordered table-hover text-center align-middle">

    <thead class="table-dark">
      <tr>
        <th>Book</th>
        <th>Issue Date</th>
        <th>Return Date</th>
        <th>Status</th>
        <th>Action</th>
      </tr>
    </thead>


<%
List<IssuedBook> list = (List<IssuedBook>) request.getAttribute("issuedList");

for (IssuedBook ib : list) {
%>
<tr>
    <td><%= ib.getBookTitle() %></td>
    <td><%= ib.getIssueDate() %></td>
    <td><%= ib.getReturnDate() == null ? "-" : ib.getReturnDate() %></td>
    <td><%= ib.getStatus() %></td>
    <td>
        <% if ("ISSUED".equals(ib.getStatus())) { %>
        <a href="<%= request.getContextPath() %>/ReturnBookServlet?issueId=<%= ib.getIssueId() %>&bookId=<%= ib.getBookId() %>">
            Return
        </a>
        <% } %>
    </td>
</tr>
<% } %>
</table>

<br>
<div class="text-start mt-3">
    <a href="<%= request.getContextPath() %>/student/studentDashboard.jsp"
       class="btn btn-outline-secondary">
       Back
    </a>
</div>
<jsp:include page="/common/footer.jsp" />

