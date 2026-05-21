package com.example.lmsdemo;

import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LibrarianController {

    @FXML private TableView<Book> booksTable;
    @FXML private TableColumn<Book, String> colBookId2;
    @FXML private TableColumn<Book, String> colTitle2;
    @FXML private TableColumn<Book, String> colAuthor2;
    @FXML private TableColumn<Book, Integer> colCopies2;

    @FXML private TableView<BorrowRequest> requestsTable;
    @FXML private TableColumn<BorrowRequest, String> colReqStudent;
    @FXML private TableColumn<BorrowRequest, String> colReqBook;
    @FXML private TableColumn<BorrowRequest, String> colReqStatus;

    @FXML private TextField txtBookId;
    @FXML private TextField txtTitle;
    @FXML private TextField txtAuthor;
    @FXML private TextField txtCopies;

    @FXML private VBox requestsContainer;
    @FXML private Label requestCountLabel;
    @FXML private Button bellButton;
    @FXML private Button logoutButton;

    @FXML
    private void initialize() {
        setupTables();
        loadTables();
        setupRequestListener();
        updateRequestBadge();

        requestsContainer.setVisible(false);
        requestsContainer.setManaged(false);

        bellButton.setOnAction(e -> toggleRequestPanel());
    }

    private void setupTables() {
        colBookId2.setCellValueFactory(new PropertyValueFactory<>("bookId"));
        colTitle2.setCellValueFactory(new PropertyValueFactory<>("title"));
        colAuthor2.setCellValueFactory(new PropertyValueFactory<>("author"));
        colCopies2.setCellValueFactory(new PropertyValueFactory<>("availableCopies"));

        colReqStudent.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        colReqBook.setCellValueFactory(new PropertyValueFactory<>("bookId"));
        colReqStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    private void loadTables() {
        booksTable.setItems(Library.getInstance().getAllBooks());
        requestsTable.setItems(Library.getInstance().getRequests());
    }

    private void setupRequestListener() {
        Library.getInstance().getRequests().addListener((ListChangeListener<BorrowRequest>) change -> updateRequestBadge());
    }

    private void updateRequestBadge() {
        long pending = Library.getInstance().getRequests().stream()
                .filter(r -> "Pending".equals(r.getStatus()))
                .count();

        requestCountLabel.setText(String.valueOf(pending));
        requestCountLabel.setVisible(pending > 0);
    }

    private void toggleRequestPanel() {
        boolean visible = requestsContainer.isVisible();
        requestsContainer.setVisible(!visible);
        requestsContainer.setManaged(!visible);
    }

    @FXML
    private void handleAddBook() {
        String id = txtBookId.getText().trim();
        String title = txtTitle.getText().trim();
        String author = txtAuthor.getText().trim();
        String copiesStr = txtCopies.getText().trim();

        if (title.isEmpty() || author.isEmpty() || copiesStr.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Fill all fields except Book ID.");
            return;
        }

        int copies;
        try {
            copies = Integer.parseInt(copiesStr);
            if (copies <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Copies must be a positive number.");
            return;
        }

        if (id.isEmpty()) {
            id = "B" + String.format("%03d", Library.getInstance().getAllBooks().size() + 1);
        }

        Library.getInstance().addOrIncrease(new Book(id, title, author, copies));

        txtBookId.clear();
        txtTitle.clear();
        txtAuthor.clear();
        txtCopies.clear();
        booksTable.refresh();

        showAlert(Alert.AlertType.INFORMATION, "Book added successfully!");
    }

    @FXML
    private void handleApproveRequest() {
        BorrowRequest req = requestsTable.getSelectionModel().getSelectedItem();
        if (req == null) {
            showAlert(Alert.AlertType.WARNING, "Select a request first.");
            return;
        }

        if (!"Pending".equals(req.getStatus())) {
            showAlert(Alert.AlertType.WARNING, "Already processed.");
            return;
        }

        boolean success = Library.getInstance().processIssue(req);
        showAlert(success ? Alert.AlertType.INFORMATION : Alert.AlertType.ERROR,
                success ? "Approved! Book issued." : "Book unavailable.");

        requestsTable.refresh();
        booksTable.refresh();
        updateRequestBadge();
    }

    @FXML
    private void handleRejectRequest() {
        BorrowRequest req = requestsTable.getSelectionModel().getSelectedItem();
        if (req == null) {
            showAlert(Alert.AlertType.WARNING, "Select a request.");
            return;
        }

        if (!"Pending".equals(req.getStatus())) {
            showAlert(Alert.AlertType.WARNING, "Already processed.");
            return;
        }

        Library.getInstance().processReject(req);
        showAlert(Alert.AlertType.INFORMATION, "Request rejected.");

        requestsTable.refresh();
        updateRequestBadge();
    }

    @FXML
    private void handleLogout() {
        Stage stage = (Stage) logoutButton.getScene().getWindow();
        LoginController.showLoginScreen(stage);
    }

    private void showAlert(Alert.AlertType type, String message) {
        new Alert(type, message).showAndWait();
    }
}
