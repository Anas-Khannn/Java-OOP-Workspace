package com.example.librarymanagementsystem.model;

import java.time.LocalDate;

public class IssuedBook {

    private int issueId;
    private String studentName;
    private int bookId;
    private LocalDate issueDate;
    private LocalDate returnDate;
    private double fine;

    public IssuedBook() {
    }

    public IssuedBook(int issueId, String studentName, int bookId,
                      LocalDate issueDate, LocalDate returnDate, double fine) {
        this.issueId = issueId;
        this.studentName = studentName;
        this.bookId = bookId;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
        this.fine = fine;
    }

    public int getIssueId() {
        return issueId;
    }

    public void setIssueId(int issueId) {
        this.issueId = issueId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public double getFine() {
        return fine;
    }

    public void setFine(double fine) {
        this.fine = fine;
    }
}