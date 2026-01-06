
<jsp:include page="/common/header.jsp" />


  <div class="row justify-content-center">
    <div class="col-md-4">
      <div class="card shadow">
        <div class="card-body">
          <h3 class="text-center mb-4">Student Login</h3>

          <form action="<%= request.getContextPath() %>/StudentLoginServlet" method="post">
            <div class="mb-3">
              <label>Email</label>
              <input type="email" name="email" class="form-control" required>
            </div>

            <div class="mb-3">
              <label>Password</label>
              <input type="password" name="password" class="form-control" required>
            </div>

            <button class="btn btn-primary w-100">Login</button>
          </form>

          <div class="text-center mt-3">
            <a href="studentRegister.jsp">New Student? Register</a>
          </div>
          <div class="d-grid gap-2 mt-3">
		    <a href="<%= request.getContextPath() %>/index.jsp"
		       class="btn btn-outline-secondary">
		      	Back to Home
		    </a>
		  </div>
          

        </div>
      </div>
    </div>
  </div>
  
  
  
<jsp:include page="/common/footer.jsp" />

