package com.controller;

import java.io.IOException;
import java.util.List;

import com.dao.BookDAO;
import com.model.Book;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ViewBookServlet")
public class ViewBookServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        BookDAO dao = new BookDAO();
        List<Book> books = dao.getAllBooks();

        request.setAttribute("bookList", books);
        request.getRequestDispatcher("admin/viewBooks.jsp")
               .forward(request, response);
    }
}