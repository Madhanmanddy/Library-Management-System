<jsp:include page="/common/header.jsp" />

<div class="row justify-content-center">
    <div class="col-md-4">
        <div class="card shadow mt-5">
            <div class="card-body">

                <h3 class="text-center mb-4">Admin Login</h3>

                <form action="<%= request.getContextPath() %>/AdminLoginServlet" method="post">

                    <div class="mb-3">
                        <label class="form-label">Username</label>
                        <input type="text" name="username" class="form-control" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Password</label>
                        <input type="password" name="password" class="form-control" required>
                    </div>

                    <div class="d-grid">
                        <button type="submit" class="btn btn-dark">
                            Login
                        </button>
                    </div>
                     <div class="d-grid gap-2 mt-3">
		    			<a href="<%= request.getContextPath() %>/index.jsp"
		       				class="btn btn-outline-secondary">
		      				Back to Home
		    			</a>
		  			</div>

                </form>

            </div>
        </div>
    </div>
</div>

<jsp:include page="/common/footer.jsp" />
