package app.view;

import app.controller.LoginController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class LoginView extends VBox {
    private TextField txtUsername;
    private PasswordField txtPassword;
    private Button btnLogin;
    private Runnable onSuccess;

    public LoginView(LoginController controller) {
        this.setAlignment(Pos.CENTER);
        this.setSpacing(20);
        this.setPadding(new Insets(40));
        this.setStyle("-fx-background-color: #2c3e50;");

        Label lblTitle = new Label("SISTEM ABSENSI");
        lblTitle.setFont(Font.font("System", FontWeight.BOLD, 32));
        lblTitle.setTextFill(Color.WHITE);

        VBox form = new VBox(15);
        form.setAlignment(Pos.CENTER);
        form.setPrefWidth(300);

        txtUsername = new TextField();
        txtUsername.setPromptText("Username");
        txtUsername.setPrefHeight(40);

        txtPassword = new PasswordField();
        txtPassword.setPromptText("Password");
        txtPassword.setPrefHeight(40);

        btnLogin = new Button("Login");
        btnLogin.setPrefWidth(300);
        btnLogin.setPrefHeight(40);
        btnLogin.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 14px;");
        
        btnLogin.setOnAction(e -> {
            if (controller.login(txtUsername.getText(), txtPassword.getText())) {
                if (onSuccess != null) onSuccess.run();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Username atau password salah!");
                alert.showAndWait();
            }
        });

        form.getChildren().addAll(txtUsername, txtPassword, btnLogin);
        this.getChildren().addAll(lblTitle, form);
    }

    public void setOnSuccess(Runnable callback) {
        this.onSuccess = callback;
    }
}
