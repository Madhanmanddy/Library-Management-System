<jsp:include page="/common/header.jsp" />

<div class="row justify-content-center">
    <div class="col-md-5">
        <div class="card shadow mt-5">
            <div class="card-body">

                <h3 class="text-center mb-4">Student Registration</h3>

                <form action="<%= request.getContextPath() %>/StudentRegisterServlet" method="post">

                    <div class="mb-3">
                        <label class="form-label">Name</label>
                        <input type="text" name="name" class="form-control"
                               placeholder="Enter full name" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Email</label>
                        <input type="email" name="email" class="form-control"
                               placeholder="Enter email address" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Password</label>
                        <input type="password" name="password" class="form-control"
                               placeholder="Create password" required>
                    </div>

                    <div class="d-grid gap-2">
                        <button type="submit" class="btn btn-primary">
                            Register
                        </button>

                        <a href="<%= request.getContextPath() %>/student/studentLogin.jsp"
                           class="btn btn-outline-secondary">
                           Already have an account? Login
                        </a>
                    </div>

                </form>

            </div>
        </div>
    </div>
</div>

<jsp:include page="/common/footer.jsp" />
