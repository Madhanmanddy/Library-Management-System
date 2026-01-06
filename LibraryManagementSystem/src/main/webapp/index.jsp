<jsp:include page="/common/header.jsp" />

<div class="row justify-content-center">
  <div class="col-md-6 text-center">

    <h1 class="mb-4">Library Management System</h1>
    <p class="text-muted mb-4">
        Manage books, students, and issues efficiently
    </p>

    <div class="d-grid gap-3 col-6 mx-auto">
        <a href="<%= request.getContextPath() %>/admin/adminLogin.jsp"
           class="btn btn-dark btn-lg">
           Admin Login
        </a>

        <a href="<%= request.getContextPath() %>/student/studentLogin.jsp"
           class="btn btn-primary btn-lg">
           Student Login
        </a>
    </div>

  </div>
</div>

<jsp:include page="/common/footer.jsp" />
