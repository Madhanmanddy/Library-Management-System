<%@ page import="com.model.Book" %>

<jsp:include page="/common/header.jsp" />

<div class="row justify-content-center">
    <div class="col-md-5">
        <div class="card shadow mt-5">
            <div class="card-body">

                <h3 class="text-center mb-4">Edit Book</h3>

                <%
                    Book b = (Book) request.getAttribute("book");
                %>

                <form action="<%= request.getContextPath() %>/UpdateBookServlet" method="post">

                    <!-- Hidden Book ID -->
                    <input type="hidden" name="bookId" value="<%= b.getBookId() %>">

                    <div class="mb-3">
                        <label class="form-label">Title</label>
                        <input type="text" name="title" class="form-control"
                               value="<%= b.getTitle() %>" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Author</label>
                        <input type="text" name="author" class="form-control"
                               value="<%= b.getAuthor() %>" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Quantity</label>
                        <input type="number" name="quantity" class="form-control"
                               value="<%= b.getQuantity() %>" min="0" required>
                    </div>

                    <div class="d-grid gap-2">
                        <button type="submit" class="btn btn-primary">
                            Update Book
                        </button>

                        <a href="<%= request.getContextPath() %>/ViewBookServlet"
                           class="btn btn-outline-secondary">
                            Back to Book List
                        </a>
                    </div>

                </form>

            </div>
        </div>
    </div>
</div>

<jsp:include page="/common/footer.jsp" />
