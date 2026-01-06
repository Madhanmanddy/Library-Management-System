<jsp:include page="/common/header.jsp" />

<div class="row justify-content-center">
    <div class="col-md-5">
        <div class="card shadow mt-5">
            <div class="card-body">

                <h3 class="text-center mb-4">Add Book</h3>

                <form action="<%= request.getContextPath() %>/AddBookServlet" method="post">

                    <div class="mb-3">
                        <label class="form-label">Title</label>
                        <input type="text" name="title" class="form-control" placeholder="Enter book title" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Author</label>
                        <input type="text" name="author" class="form-control" placeholder="Enter author name" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Quantity</label>
                        <input type="number" name="quantity" class="form-control" placeholder="Enter quantity" min="1" required>
                    </div>

                    <div class="d-grid gap-2">
                        <button type="submit" class="btn btn-primary">
                            Add Book
                        </button>

                        <a href="<%= request.getContextPath() %>/admin/adminDashboard.jsp"
                           class="btn btn-outline-secondary">
                           Back to Dashboard
                        </a>
                    </div>

                </form>

            </div>
        </div>
    </div>
</div>

<jsp:include page="/common/footer.jsp" />
