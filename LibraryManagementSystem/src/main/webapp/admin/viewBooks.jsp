<%@ page import="java.util.List" %>
<%@ page import="com.model.Book" %>

<jsp:include page="/common/header.jsp" />


    <h2 class="mb-4 text-center">Book List</h2>


  <table class="table table-bordered table-hover text-center align-middle">


		<thead class="table-dark">
			<tr>
			    <th>ID</th>
			    <th>Title</th>
			    <th>Author</th>
			    <th>Quantity</th>
			    <th>Action</th>
			</tr>
		</thead>

        <%
            List<Book> list =
                (List<Book>) request.getAttribute("bookList");

            for (Book b : list) {
        %>
        <tr>
            <td><%= b.getBookId() %></td>
            <td><%= b.getTitle() %></td>
            <td><%= b.getAuthor() %></td>
            <td><%= b.getQuantity() %></td>
        
	     
			<td>
    <!-- STUDENT ACTION -->
    <%
        if (session.getAttribute("student") != null) {
            if (b.getQuantity() > 0) {
    %>
                <a href="<%= request.getContextPath() %>/IssueBookServlet?bookId=<%= b.getBookId() %>"
                   class="btn btn-sm btn-success">Issue</a>
    <%
            } else {
    %>
                <span class="badge bg-danger">Out of Stock</span>
    <%
            }
        }
    %>

    <!-- ADMIN ACTION -->
    <%
        if (session.getAttribute("admin") != null) {
    %>
        <a href="<%= request.getContextPath() %>/EditBookServlet?bookId=<%= b.getBookId() %>"
           class="btn btn-sm btn-warning ms-1">Edit</a>

        <a href="<%= request.getContextPath() %>/DeleteBookServlet?bookId=<%= b.getBookId() %>"
           class="btn btn-sm btn-danger ms-1"
           onclick="return confirm('Are you sure you want to delete this book?');">
           Delete
        </a>
    <%
        }
    %>
</td>


        </tr>
	        
        
        <% } %>
        
    </table>

    <br>
    <div class="mt-3">
		<%
		    if (session.getAttribute("admin") != null) {
		%>
		    <a href="<%= request.getContextPath() %>/admin/adminDashboard.jsp"
		      class="btn btn-secondary mt-3">Back</a>
		<%
		    } else if (session.getAttribute("student") != null) {
		%>
		   <a href="<%= request.getContextPath() %>/student/studentDashboard.jsp"
   class="btn btn-secondary mt-3">
   Back
</a>

		<%
		    }
		%>
	</div>
	
	<div class="text-center mt-4">
    <%
        if (session.getAttribute("admin") != null) {
    %>
        <a href="<%= request.getContextPath() %>/admin/adminDashboard.jsp"
           class="btn btn-secondary me-2">Back to Dashboard</a>
    <%
        } else if (session.getAttribute("student") != null) {
    %>
        <a href="<%= request.getContextPath() %>/student/studentDashboard.jsp"
           class="btn btn-secondary me-2">Back to Dashboard</a>
    <%
        }
    %>
</div>
	

<jsp:include page="/common/footer.jsp" />
