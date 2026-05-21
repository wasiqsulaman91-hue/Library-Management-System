package com.example.lmsdemo;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class StudentController {

    private String studentId;

    @FXML private TableView<Book> booksTable;
    @FXML private TableColumn<Book, String> colBookId;
    @FXML private TableColumn<Book, String> colTitle;
    @FXML private TableColumn<Book, String> colAuthor;
    @FXML private TableColumn<Book, Integer> colCopies;

    @FXML private TableView<Book> myBooksTable;
    @FXML private TableColumn<Book, String> colMyBookId;
    @FXML private TableColumn<Book, String> colMyTitle;
    @FXML private TableColumn<Book, String> colMyAuthor;

    @FXML private VBox myBooksCard;
    @FXML private Button btnMyBooks;

    public void initData(String studentId) {
        this.studentId = studentId;
        setupTables();
        loadBooks();
        loadMyBooks();
        myBooksCard.setVisible(false);
        myBooksCard.setManaged(false);
    }

    private void setupTables() {

        colBookId.setCellValueFactory(new PropertyValueFactory<>("bookId"));
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colAuthor.setCellValueFactory(new PropertyValueFactory<>("author"));
        colCopies.setCellValueFactory(new PropertyValueFactory<>("availableCopies"));

        colMyBookId.setCellValueFactory(new PropertyValueFactory<>("bookId"));
        colMyTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colMyAuthor.setCellValueFactory(new PropertyValueFactory<>("author"));
    }

    private void loadBooks() {
        booksTable.setItems(Library.getInstance().getAllBooks());
    }

    private void loadMyBooks() {
        Student student = (Student) Library.getInstance().getUser(studentId);
        if (student != null) {
            myBooksTable.setItems(Library.getInstance().getStudentBorrowedBooks(studentId));
        }
    }

    @FXML
    private void handleRequestBook() {
        Book selected = booksTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Please select a book first.");
            return;
        }

        if (!selected.hasCopies()) {
            showAlert(Alert.AlertType.WARNING, "This book is currently out of stock.");
            return;
        }

        Library.getInstance().requestBook(studentId, selected.getBookId());
        showAlert(Alert.AlertType.INFORMATION, "Your request for '" + selected.getTitle() + "' has been submitted!");
    }

    @FXML
    private void handleReturnBook() {
        Book selected = myBooksTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Please select a book to return.");
            return;
        }

        boolean success = Library.getInstance().processReturn(studentId, selected.getBookId());
        if (success) {
            showAlert(Alert.AlertType.INFORMATION, "Book '" + selected.getTitle() + "' returned successfully!");
            loadMyBooks();
            booksTable.refresh();
        } else {
            showAlert(Alert.AlertType.ERROR, "Failed to return book.");
        }
    }

    @FXML
    private void handleLogout() {
        Stage stage = (Stage) booksTable.getScene().getWindow();
        LoginController.showLoginScreen(stage);
    }

    @FXML
    private void toggleMyBooks() {
        boolean visible = myBooksCard.isVisible();
        myBooksCard.setVisible(!visible);
        myBooksCard.setManaged(!visible);
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type, message);
        alert.showAndWait();
    }
}
