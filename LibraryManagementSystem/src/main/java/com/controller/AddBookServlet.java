package com.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.util.DBConnection;

@WebServlet("/AddBookServlet")
public class AddBookServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

//	    System.out.println("AddBookServlet CALLED"); // 👈 DEBUG

	    String title = request.getParameter("title");
	    String author = request.getParameter("author");
	    int quantity = Integer.parseInt(request.getParameter("quantity"));

//	    System.out.println(title + " " + author + " " + quantity); // 👈 DEBUG

	    try {
	        Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(
	            "INSERT INTO book(title, author, quantity) VALUES (?, ?, ?)"
	        );
	        ps.setString(1, title);
	        ps.setString(2, author);
	        ps.setInt(3, quantity);

	        int i = ps.executeUpdate();
//	        System.out.println("Rows inserted: " + i); // 👈 DEBUG

	        response.sendRedirect("admin/adminDashboard.jsp");

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

}