package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.model.IssuedBook;
import com.util.DBConnection;

public class IssueBookDAO {
	public boolean issueBook(int studentId, int bookId) {

        try {
            Connection con = DBConnection.getConnection();
            con.setAutoCommit(false); // ✅ transaction start

            // 1️⃣ Check book quantity
            PreparedStatement check =
                con.prepareStatement("SELECT quantity FROM book WHERE book_id=?");
            check.setInt(1, bookId);

            var rs = check.executeQuery();
            if (!rs.next() || rs.getInt("quantity") <= 0) {
                return false;
            }

            // 2️⃣ Insert into issue_book
            PreparedStatement ps1 =
                con.prepareStatement(
                    "INSERT INTO issue_book(student_id, book_id, issue_date, status) VALUES (?, ?, ?, ?)"
                );
            ps1.setInt(1, studentId);
            ps1.setInt(2, bookId);
            ps1.setDate(3, java.sql.Date.valueOf(LocalDate.now()));
            ps1.setString(4, "ISSUED");
            ps1.executeUpdate();

            // 3️⃣ Reduce book quantity
            PreparedStatement ps2 =
                con.prepareStatement(
                    "UPDATE book SET quantity = quantity - 1 WHERE book_id=?"
                );
            ps2.setInt(1, bookId);
            ps2.executeUpdate();

            con.commit(); // ✅ success
            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
	public boolean returnBook(int issueId, int bookId) {

	    try {
	        Connection con = DBConnection.getConnection();
	        con.setAutoCommit(false); // transaction start

	        // 1️⃣ Update return_date ONLY if it is NULL
	        PreparedStatement ps1 = con.prepareStatement(
	            "UPDATE issue_book " +
	            "SET status = 'RETURNED', return_date = ? " +
	            "WHERE issue_id = ? AND return_date IS NULL"
	        );
	        ps1.setDate(1, java.sql.Date.valueOf(java.time.LocalDate.now()));
	        ps1.setInt(2, issueId);

	        int updated = ps1.executeUpdate();

	        if (updated == 0) {
	            con.rollback(); // already returned earlier
	            return false;
	        }

	        // 2️⃣ Increase book quantity (only once)
	        PreparedStatement ps2 = con.prepareStatement(
	            "UPDATE book SET quantity = quantity + 1 WHERE book_id = ?"
	        );
	        ps2.setInt(1, bookId);
	        ps2.executeUpdate();

	        con.commit();
	        return true;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}

	
	public List<IssuedBook> getIssuedBooksByStudent(int studentId) {

	    List<IssuedBook> list = new ArrayList<>();

	    try {
	        Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(
	            "SELECT b.title, i.issue_date, i.return_date, i.status, i.issue_id, b.book_id " +
	            "FROM issue_book i " +
	            "JOIN book b ON i.book_id = b.book_id " +
	            "WHERE i.student_id = ? " +
	            "ORDER BY i.issue_id DESC"
	        );
	        ps.setInt(1, studentId);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            IssuedBook ib = new IssuedBook();
	            ib.setBookTitle(rs.getString("title"));
	            ib.setIssueDate(rs.getDate("issue_date"));
	            ib.setReturnDate(rs.getDate("return_date"));
	            ib.setStatus(rs.getString("status"));
	            // store ids using setters (add these fields if needed)
	            ib.setIssueId(rs.getInt("issue_id"));
	            ib.setBookId(rs.getInt("book_id"));

	            list.add(ib);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}

	
	public List<IssuedBook> getAllIssuedBooks() {

	    List<IssuedBook> list = new ArrayList<>();

	    try {
	        Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(
	            "SELECT s.name AS studentName, b.title AS bookTitle, " +
	            "i.issue_date, i.return_date, i.status " +
	            "FROM issue_book i " +
	            "JOIN student s ON i.student_id = s.student_id " +
	            "JOIN book b ON i.book_id = b.book_id " +
	            "ORDER BY i.issue_id DESC"
	        );

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            IssuedBook ib = new IssuedBook();
	            ib.setStudentName(rs.getString("studentName"));
	            ib.setBookTitle(rs.getString("bookTitle"));
	            ib.setIssueDate(rs.getDate("issue_date"));
	            ib.setReturnDate(rs.getDate("return_date"));
	            ib.setStatus(rs.getString("status"));
	            list.add(ib);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}

}