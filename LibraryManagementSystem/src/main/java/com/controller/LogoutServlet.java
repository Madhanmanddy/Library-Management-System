package com.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet {
	 protected void doGet(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        HttpSession session = request.getSession(false);

	        if (session != null) {

	            // ✅ Student logout
	            if (session.getAttribute("student") != null) {
	                session.invalidate();
	                response.sendRedirect(request.getContextPath() + "/student/studentLogin.jsp");
	                return;
	            }

	            // ✅ Admin logout
	            if (session.getAttribute("admin") != null) {
	                session.invalidate();
	                response.sendRedirect(request.getContextPath() + "/admin/adminLogin.jsp");
	                return;
	            }
	        }

	        // Fallback (safety)
	        response.sendRedirect(request.getContextPath() + "/index.jsp");
	    }
}
