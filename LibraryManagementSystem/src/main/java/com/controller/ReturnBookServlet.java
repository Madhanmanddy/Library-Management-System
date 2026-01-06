package com.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.dao.IssueBookDAO;


@WebServlet("/ReturnBookServlet")
public class ReturnBookServlet extends HttpServlet {
	 protected void doGet(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        HttpSession session = request.getSession(false);

	        // 🔐 allow only student
	        if (session == null || session.getAttribute("student") == null) {
	            response.sendRedirect(request.getContextPath() + "/student/studentLogin.jsp");
	            return;
	        }

	        int issueId = Integer.parseInt(request.getParameter("issueId"));
	        int bookId = Integer.parseInt(request.getParameter("bookId"));

	        IssueBookDAO dao = new IssueBookDAO();
	        dao.returnBook(issueId, bookId);

	        response.sendRedirect(request.getContextPath() + "/StudentIssuedBooksServlet");
	    }
    

}