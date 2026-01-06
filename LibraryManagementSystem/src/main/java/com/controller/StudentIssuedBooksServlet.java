package com.controller;

import java.io.IOException;
import java.sql.ResultSet;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.dao.IssueBookDAO;
import com.model.IssuedBook;
import com.model.Student;


@WebServlet("/StudentIssuedBooksServlet")
public class StudentIssuedBooksServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("student") == null) {
            response.sendRedirect(request.getContextPath() + "/student/studentLogin.jsp");
            return;
        }

        Student s = (Student) session.getAttribute("student");

        IssueBookDAO dao = new IssueBookDAO();
        List<IssuedBook> list = dao.getIssuedBooksByStudent(s.getStudentId());

        request.setAttribute("issuedList", list);
        request.getRequestDispatcher("student/issuedBooks.jsp")
               .forward(request, response);
    }
}
