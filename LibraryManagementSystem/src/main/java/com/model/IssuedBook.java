package com.model;

import java.sql.Date;

public class IssuedBook {
	private String studentName;
    private String bookTitle;
    private Date issueDate;
    private Date returnDate;
    private String status;
    private int issueId;
    private int bookId;
    
   public IssuedBook() {
	
}

   public String getStudentName() {
	return studentName;
   }

   public void setStudentName(String studentName) {
	this.studentName = studentName;
   }

   public String getBookTitle() {
	return bookTitle;
   }

   public void setBookTitle(String bookTitle) {
	this.bookTitle = bookTitle;
   }

   public Date getIssueDate() {
	return issueDate;
   }

   public void setIssueDate(Date issueDate) {
	this.issueDate = issueDate;
   }

   public Date getReturnDate() {
	return returnDate;
   }

   public void setReturnDate(Date returnDate) {
	this.returnDate = returnDate;
   }

   public String getStatus() {
	return status;
   }

   public void setStatus(String status) {
	this.status = status;
   }

   public int getIssueId() {
	return issueId;
   }

   public void setIssueId(int issueId) {
	this.issueId = issueId;
   }

   public int getBookId() {
	return bookId;
   }

   public void setBookId(int bookId) {
	this.bookId = bookId;
   }

  
   
   
    
}