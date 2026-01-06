<%@ page import="java.util.List" %>
<%@ page import="com.model.IssuedBook" %>

<jsp:include page="/common/header.jsp" />


<h2 class="mb-4 text-center">Issued Books History</h2>

<table class="table table-bordered table-hover text-center align-middle">

<tr>
    <th>Student</th>
    <th>Book</th>
    <th>Issue Date</th>
    <th>Return Date</th>
    <th>Status</th>
</tr>

<%
List<IssuedBook> list = (List<IssuedBook>) request.getAttribute("issuedList");
for (IssuedBook ib : list) {
%>
<tr>
    <td><%= ib.getStudentName() %></td>
    <td><%= ib.getBookTitle() %></td>
    <td><%= ib.getIssueDate() %></td>
    <td><%= ib.getReturnDate() == null ? "-" : ib.getReturnDate() %></td>
    <td><%= ib.getStatus() %></td>
</tr>
<% } %>
</table>

<br>
<a href="<%= request.getContextPath() %>/admin/adminDashboard.jsp" class="btn btn-outline-secondary">Back</a>

<jsp:include page="/common/footer.jsp" />
