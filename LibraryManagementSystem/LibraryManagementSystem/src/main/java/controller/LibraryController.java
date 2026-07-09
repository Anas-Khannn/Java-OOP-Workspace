package com.example.librarymanagementsystem.controller;

import com.example.librarymanagementsystem.dao.BookDAO;
import com.example.librarymanagementsystem.dao.IssueDAO;
import com.example.librarymanagementsystem.model.Book;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class LibraryController {

    @FXML
    private TextField txtBookId;

    @FXML
    private TextField txtBookName;

    @FXML
    private TextField txtAuthor;

    @FXML
    private TextField txtQuantity;

    @FXML
    private TextField txtStudentName;

    @FXML
    private DatePicker issueDate;

    @FXML
    private DatePicker returnDate;

    @FXML
    private Label lblAvailableBooks;

    @FXML
    private TableView<Book> tableBooks;

    @FXML
    private TableColumn<Book,Integer> colId;

    @FXML
    private TableColumn<Book,String> colName;

    @FXML
    private TableColumn<Book,String> colAuthor;

    @FXML
    private TableColumn<Book,Integer> colQuantity;

    BookDAO dao = new BookDAO();

    IssueDAO issueDAO = new IssueDAO();

    ObservableList<Book> list =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        colId.setCellValueFactory(new PropertyValueFactory<>("bookId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("bookName"));
        colAuthor.setCellValueFactory(new PropertyValueFactory<>("author"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        loadBooks();

        updateAvailableBooks();

        tableBooks.setOnMouseClicked(e -> {

            Book book = tableBooks.getSelectionModel().getSelectedItem();

            if(book!=null){

                txtBookId.setText(String.valueOf(book.getBookId()));
                txtBookName.setText(book.getBookName());
                txtAuthor.setText(book.getAuthor());
                txtQuantity.setText(String.valueOf(book.getQuantity()));

            }

        });

    }
    // =========================
    // Add Book
    // =========================
    @FXML
    public void addBook() {

        try {

            Book book = new Book(

                    Integer.parseInt(txtBookId.getText()),
                    txtBookName.getText(),
                    txtAuthor.getText(),
                    Integer.parseInt(txtQuantity.getText())

            );

            if (dao.addBook(book)) {

                showMessage("Book Added Successfully");

                loadBooks();

                clear();

                updateAvailableBooks();

            }

            else {

                showMessage("Book Could Not Be Added");

            }

        }

        catch (Exception e) {

            showMessage("Enter Valid Data");

        }

    }

    // =========================
    // Update Book
    // =========================
    @FXML
    public void updateBook() {

        try {

            Book book = new Book(

                    Integer.parseInt(txtBookId.getText()),
                    txtBookName.getText(),
                    txtAuthor.getText(),
                    Integer.parseInt(txtQuantity.getText())

            );

            if (dao.updateBook(book)) {

                showMessage("Book Updated Successfully");

                loadBooks();

                clear();

                updateAvailableBooks();

            }

            else {

                showMessage("Update Failed");

            }

        }

        catch (Exception e) {

            showMessage("Enter Valid Data");

        }

    }

    // =========================
    // Delete Book
    // =========================
    @FXML
    public void deleteBook() {

        Book book = tableBooks.getSelectionModel().getSelectedItem();

        if (book != null) {

            dao.deleteBook(book.getBookId());

            showMessage("Book Deleted Successfully");

            loadBooks();

            clear();

            updateAvailableBooks();

        }

        else {

            showMessage("Select a Book");

        }

    }

    // =========================
    // Search Book
    // =========================
    @FXML
    public void searchBook() {

        try {

            int id = Integer.parseInt(txtBookId.getText());

            Book book = dao.searchBook(id);

            if (book != null) {

                txtBookName.setText(book.getBookName());

                txtAuthor.setText(book.getAuthor());

                txtQuantity.setText(
                        String.valueOf(book.getQuantity()));

            }

            else {

                showMessage("Book Not Found");

            }

        }

        catch (Exception e) {

            showMessage("Invalid Book ID");

        }

    }

    // =========================
    // Load Books
    // =========================
    @FXML
    public void loadBooks() {

        list.clear();

        list.addAll(dao.getAllBooks());

        tableBooks.setItems(list);

    }

    // =========================
    // Clear Fields
    // =========================
    @FXML
    public void clear() {

        txtBookId.clear();

        txtBookName.clear();

        txtAuthor.clear();

        txtQuantity.clear();

        txtStudentName.clear();

        issueDate.setValue(null);

        returnDate.setValue(null);

        tableBooks.getSelectionModel().clearSelection();

    }
    // =========================
    // Issue Book
    // =========================
    @FXML
    public void issueBook() {

        try {

            String studentName = txtStudentName.getText();

            int bookId = Integer.parseInt(txtBookId.getText());

            if (studentName.isEmpty()) {

                showMessage("Enter Student Name");

                return;

            }

            boolean success = issueDAO.issueBook(studentName, bookId);

            if (success) {

                showMessage("Book Issued Successfully");

                loadBooks();

                updateAvailableBooks();

                clear();

            }

            else {

                showMessage("Book Not Available");

            }

        }

        catch (Exception e) {

            showMessage("Invalid Data");

        }

    }

    // =========================
    // Return Book
    // =========================
    @FXML
    public void returnBook() {

        try {

            int bookId = Integer.parseInt(txtBookId.getText());

            double fine = issueDAO.returnBook(bookId);

            showMessage("Book Returned Successfully\nFine = Rs " + fine);

            loadBooks();

            updateAvailableBooks();

            clear();

        }

        catch (Exception e) {

            showMessage("Invalid Book ID");

        }

    }

    // =========================
    // Available Books
    // =========================
    public void updateAvailableBooks() {

        int total = dao.availableBooks();

        lblAvailableBooks.setText(String.valueOf(total));

    }

    // =========================
    // Alert Message
    // =========================
    private void showMessage(String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Library Management System");

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();

    }

}