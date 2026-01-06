package com.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.model.Book;
import com.util.DBConnection;
public class BookDAO {
	public List<Book> getAllBooks() {
        List<Book> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                con.prepareStatement("SELECT * FROM book");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Book b = new Book();
                b.setBookId(rs.getInt("book_id"));
                b.setTitle(rs.getString("title"));
                b.setAuthor(rs.getString("author"));
                b.setQuantity(rs.getInt("quantity"));

                list.add(b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
	
	public boolean deleteBook(int bookId) {
	    boolean status = false;

	    try {
	        Connection con = DBConnection.getConnection();
	        PreparedStatement ps =
	            con.prepareStatement("DELETE FROM book WHERE book_id=?");

	        ps.setInt(1, bookId);
	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            status = true;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return status;
	}

	public Book getBookById(int bookId) {
	    Book b = null;
	    try {
	        Connection con = DBConnection.getConnection();
	        PreparedStatement ps =
	            con.prepareStatement("SELECT * FROM book WHERE book_id=?");
	        ps.setInt(1, bookId);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            b = new Book();
	            b.setBookId(rs.getInt("book_id"));
	            b.setTitle(rs.getString("title"));
	            b.setAuthor(rs.getString("author"));
	            b.setQuantity(rs.getInt("quantity"));
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return b;
	}
	
	public boolean updateBook(Book b) {
	    boolean status = false;
	    try {
	        Connection con = DBConnection.getConnection();
	        PreparedStatement ps =
	            con.prepareStatement(
	                "UPDATE book SET title=?, author=?, quantity=? WHERE book_id=?"
	            );
	        ps.setString(1, b.getTitle());
	        ps.setString(2, b.getAuthor());
	        ps.setInt(3, b.getQuantity());
	        ps.setInt(4, b.getBookId());

	        status = ps.executeUpdate() > 0;
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return status;
	}


}
