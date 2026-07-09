package com.example.librarymanagementsystem.dao;

import com.example.librarymanagementsystem.database.DBConnection;
import com.example.librarymanagementsystem.model.Book;

import java.sql.*;
import java.util.ArrayList;

public class BookDAO {

    Connection con = DBConnection.getConnection();

    // ===========================
    // Add Book
    // ===========================
    public boolean addBook(Book book) {

        String sql = "INSERT INTO books VALUES (?,?,?,?)";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, book.getBookId());
            ps.setString(2, book.getBookName());
            ps.setString(3, book.getAuthor());
            ps.setInt(4, book.getQuantity());

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;
    }

    // ===========================
    // View All Books
    // ===========================
    public ArrayList<Book> getAllBooks() {

        ArrayList<Book> books = new ArrayList<>();

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM books");

            while (rs.next()) {

                Book book = new Book(

                        rs.getInt("book_id"),
                        rs.getString("book_name"),
                        rs.getString("author"),
                        rs.getInt("quantity")

                );

                books.add(book);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return books;
    }

    // ===========================
    // Delete Book
    // ===========================
    public boolean deleteBook(int id) {

        try {

            PreparedStatement ps = con.prepareStatement(

                    "DELETE FROM books WHERE book_id=?"

            );

            ps.setInt(1, id);

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;
    }

    // ===========================
    // Update Book
    // ===========================
    public boolean updateBook(Book book) {

        try {

            String sql = "UPDATE books SET book_name=?, author=?, quantity=? WHERE book_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, book.getBookName());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getQuantity());
            ps.setInt(4, book.getBookId());

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;
    }

    // ===========================
    // Search Book
    // ===========================
    public Book searchBook(int id) {

        try {

            String sql = "SELECT * FROM books WHERE book_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Book(

                        rs.getInt("book_id"),
                        rs.getString("book_name"),
                        rs.getString("author"),
                        rs.getInt("quantity")

                );

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return null;
    }

    // ===========================
    // Available Books
    // ===========================
    public int availableBooks() {

        int total = 0;

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(

                    "SELECT SUM(quantity) AS total FROM books"

            );

            if (rs.next()) {

                total = rs.getInt("total");

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return total;
    }

}