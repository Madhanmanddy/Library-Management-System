package com.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.BookDAO;
import com.model.Book;


@WebServlet("/UpdateBookServlet")
public class UpdateBookServlet extends HttpServlet {
	 protected void doPost(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        int bookId = Integer.parseInt(request.getParameter("bookId"));
	        String title = request.getParameter("title");
	        String author = request.getParameter("author");
	        int quantity = Integer.parseInt(request.getParameter("quantity"));

	        Book b = new Book();
	        b.setBookId(bookId);
	        b.setTitle(title);
	        b.setAuthor(author);
	        b.setQuantity(quantity);

	        BookDAO dao = new BookDAO();
	        dao.updateBook(b);

	        response.sendRedirect("ViewBookServlet");
	    }

}
