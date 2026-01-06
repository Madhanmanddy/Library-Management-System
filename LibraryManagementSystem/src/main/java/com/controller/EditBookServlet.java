package com.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.BookDAO;
import com.model.Book;


@WebServlet("/EditBookServlet")
public class EditBookServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int bookId = Integer.parseInt(request.getParameter("bookId"));

        BookDAO dao = new BookDAO();
        Book book = dao.getBookById(bookId);

        request.setAttribute("book", book);
        request.getRequestDispatcher("admin/editBook.jsp")
               .forward(request, response);
    }

}
