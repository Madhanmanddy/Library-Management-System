package com.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.dao.StudentDAO;
import com.model.Student;

@WebServlet("/StudentLoginServlet")
public class StudentLoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        StudentDAO dao = new StudentDAO();
        Student s = dao.login(email, password);

        if (s != null) {
            HttpSession session = request.getSession();
            session.setAttribute("student", s);
            response.sendRedirect(request.getContextPath() + "/student/studentDashboard.jsp");
        } else {
            response.sendRedirect(request.getContextPath() + "/student/studentLogin.jsp");
        }
    }
}
