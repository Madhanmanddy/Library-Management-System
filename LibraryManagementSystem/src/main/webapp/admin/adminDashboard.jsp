<jsp:include page="/common/header.jsp" />

<h2 class="mb-4 text-center">Welcome Admin</h2>

<div class="row g-4 justify-content-center">

    <!-- Add Book -->
    <div class="col-md-3">
        <div class="card shadow text-center">
            <div class="card-body">
                <h5 class="card-title">Add Book</h5>
                <p class="card-text text-muted">Add new books to library</p>
                <a href="<%= request.getContextPath() %>/admin/addBook.jsp"
                   class="btn btn-primary w-100">
                   Go
                </a>
            </div>
        </div>
    </div>

    <!-- View Books -->
    <div class="col-md-3">
        <div class="card shadow text-center">
            <div class="card-body">
                <h5 class="card-title">View Books</h5>
                <p class="card-text text-muted">View & manage books</p>
                <a href="<%= request.getContextPath() %>/ViewBookServlet"
                   class="btn btn-success w-100">
                   Go
                </a>
            </div>
        </div>
    </div>

    <!-- Issued Books -->
    <div class="col-md-3">
        <div class="card shadow text-center">
            <div class="card-body">
                <h5 class="card-title">Issued Books</h5>
                <p class="card-text text-muted">View issue history</p>
                <a href="<%= request.getContextPath() %>/AdminIssuedBooksServlet"
                   class="btn btn-warning w-100">
                   Go
                </a>
            </div>
        </div>
    </div>

    <!-- Logout -->
    <div class="col-md-3">
        <div class="card shadow text-center border-danger">
            <div class="card-body">
                <h5 class="card-title text-danger">Logout</h5>
                <p class="card-text text-muted">End admin session</p>
                <a href="<%= request.getContextPath() %>/LogoutServlet"
                   class="btn btn-danger w-100">
                   Logout
                </a>
            </div>
        </div>
    </div>

</div>

<jsp:include page="/common/footer.jsp" />
