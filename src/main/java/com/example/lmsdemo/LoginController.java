package com.example.lmsdemo;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginButton;

    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        try {
            // STUDENT LOGIN
            if ((username.equalsIgnoreCase("wasiq") || username.equalsIgnoreCase("faiqa"))
                    && password.equals("123")) {
                showInfo("Welcome " + username + "!");
                openWindowAndPassData("/com/example/lmsdemo/StudentDashboard.fxml", "Student Dashboard", username);
            }
            // ADMIN LOGIN
            else if (username.equalsIgnoreCase("admin") && password.equals("admin123")) {
                showInfo("Welcome Admin!");
                openWindow("/com/example/lmsdemo/LibrarianDashboard.fxml", "Librarian Dashboard");
            }
            // WRONG LOGIN
            else {
                showError("Incorrect username or password!");
            }
        } catch (Exception e) {
            e.printStackTrace();
            showError("Failed to load dashboard. Check FXML path!");
        }
    }

    @FXML
    private void handleClear() {
        usernameField.clear();
        passwordField.clear();
    }

    private void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, message);
        alert.showAndWait();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.showAndWait();
    }

    private void openWindow(String fxmlPath, String title) throws Exception {
        Stage currentStage = (Stage) loginButton.getScene().getWindow();
        currentStage.close();

        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
        Parent root = loader.load();

        Stage newStage = new Stage();
        newStage.setTitle(title);
        newStage.setScene(new Scene(root));
        newStage.show();
    }

    private void openWindowAndPassData(String fxmlPath, String title, String studentId) throws Exception {
        Stage currentStage = (Stage) loginButton.getScene().getWindow();
        currentStage.close();

        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
        Parent root = loader.load();

        Object controller = loader.getController();
        if (controller instanceof StudentController) {
            ((StudentController) controller).initData(studentId);
        }

        Stage newStage = new Stage();
        newStage.setTitle(title);
        newStage.setScene(new Scene(root));
        newStage.show();
    }


    public static void showLoginScreen(Stage currentStage) {
        try {
            FXMLLoader loader = new FXMLLoader(LoginController.class.getResource("/com/example/lmsdemo/Login.fxml"));
            Scene scene = new Scene(loader.load(), 1000, 700);
            scene.getStylesheets().add(LoginController.class.getResource("/com/example/lmsdemo/dark.css").toExternalForm());

            currentStage.setTitle("Library Management System - Dark Dashboard");
            currentStage.setScene(scene);
            currentStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}