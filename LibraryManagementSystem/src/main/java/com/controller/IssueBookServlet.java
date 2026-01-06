package com.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.dao.IssueBookDAO;
import com.model.Student;


@WebServlet("/IssueBookServlet")
public class IssueBookServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // 🔐 security check
        if (session == null || session.getAttribute("student") == null) {
            response.sendRedirect("student/studentLogin.jsp");
            return;
        }

        Student s = (Student) session.getAttribute("student");
        int studentId = s.getStudentId();

        int bookId = Integer.parseInt(request.getParameter("bookId"));

        IssueBookDAO dao = new IssueBookDAO();
        boolean issued = dao.issueBook(studentId, bookId);

        response.sendRedirect("ViewBookServlet");
    }

}
