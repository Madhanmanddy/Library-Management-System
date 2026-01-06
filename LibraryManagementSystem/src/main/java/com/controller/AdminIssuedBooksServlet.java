package com.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.dao.IssueBookDAO;
import com.model.IssuedBook;


@WebServlet("/AdminIssuedBooksServlet")
public class AdminIssuedBooksServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // 🔐 admin-only access
        if (session == null || session.getAttribute("admin") == null) {
            response.sendRedirect("admin/adminLogin.jsp");
            return;
        }

        IssueBookDAO dao = new IssueBookDAO();
        List<IssuedBook> list = dao.getAllIssuedBooks();

        request.setAttribute("issuedList", list);
        request.getRequestDispatcher("admin/issuedBooks.jsp")
               .forward(request, response);
    }

}
