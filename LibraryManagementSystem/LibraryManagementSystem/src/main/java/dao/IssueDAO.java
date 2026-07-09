package com.example.librarymanagementsystem.dao;

import com.example.librarymanagementsystem.database.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class IssueDAO {

    Connection con = DBConnection.getConnection();

    // ==========================
    // Issue Book
    // ==========================
    public boolean issueBook(String studentName, int bookId) {

        try {

            // Check quantity
            PreparedStatement check = con.prepareStatement(
                    "SELECT quantity FROM books WHERE book_id=?");

            check.setInt(1, bookId);

            ResultSet rs = check.executeQuery();

            if (rs.next()) {

                int quantity = rs.getInt("quantity");

                if (quantity <= 0) {

                    return false;

                }

            }

            // Insert into issued_books
            PreparedStatement ps = con.prepareStatement(

                    "INSERT INTO issued_books(student_name,book_id,issue_date,return_date,fine) VALUES(?,?,?,?,?)"

            );

            ps.setString(1, studentName);
            ps.setInt(2, bookId);
            ps.setDate(3, java.sql.Date.valueOf(LocalDate.now()));
            ps.setDate(4, null);
            ps.setDouble(5, 0);

            ps.executeUpdate();

            // Decrease quantity
            PreparedStatement update = con.prepareStatement(

                    "UPDATE books SET quantity=quantity-1 WHERE book_id=?"

            );

            update.setInt(1, bookId);

            update.executeUpdate();

            return true;

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return false;

    }

    // ==========================
    // Return Book
    // ==========================
    public double returnBook(int bookId) {

        double fine = 0;

        try {

            PreparedStatement ps = con.prepareStatement(

                    "SELECT issue_date FROM issued_books WHERE book_id=?"

            );

            ps.setInt(1, bookId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                LocalDate issueDate =
                        rs.getDate("issue_date").toLocalDate();

                LocalDate today = LocalDate.now();

                long days =
                        ChronoUnit.DAYS.between(issueDate, today);

                if (days > 7) {

                    fine = (days - 7) * 20;

                }

            }

            // Delete record
            PreparedStatement delete = con.prepareStatement(

                    "DELETE FROM issued_books WHERE book_id=?"

            );

            delete.setInt(1, bookId);

            delete.executeUpdate();

            // Increase quantity
            PreparedStatement update = con.prepareStatement(

                    "UPDATE books SET quantity=quantity+1 WHERE book_id=?"

            );

            update.setInt(1, bookId);

            update.executeUpdate();

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return fine;

    }

}