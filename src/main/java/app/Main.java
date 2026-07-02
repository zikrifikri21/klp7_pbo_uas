package app;

import app.config.DatabaseConfig;
import app.controller.*;
import app.service.*;
import app.view.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    private UserService userService;
    private MahasiswaService mahasiswaService;
    private AbsensiService absensiService;

    @Override
    public void start(Stage primaryStage) {
        try {
            // Initialize Database
            DatabaseConfig.getConnection().close();

            // Initialize Services
            userService = new UserService();
            mahasiswaService = new MahasiswaService();
            absensiService = new AbsensiService();

            // --- LOGIN FLOW ---
            showLogin(primaryStage);

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Gagal menginisialisasi database. Pastikan PostgreSQL menyala.");
        }
    }

    private void showLogin(Stage primaryStage) {
        LoginController loginController = new LoginController(userService);
        LoginView loginView = new LoginView(loginController);
        
        loginView.setOnSuccess(() -> showMainDashboard(primaryStage));

        Scene scene = new Scene(loginView, 400, 500);
        scene.getStylesheets().add(getClass().getResource("/styles/main.css").toExternalForm());
        
        primaryStage.setScene(scene);
        primaryStage.setTitle("Login - Sistem Absensi");
        primaryStage.show();
    }

    private void showMainDashboard(Stage primaryStage) {
        MainView mainView = new MainView(userService, mahasiswaService, absensiService);
        Scene scene = new Scene(mainView, 1200, 700);
        scene.getStylesheets().add(getClass().getResource("/styles/main.css").toExternalForm());
        
        primaryStage.setScene(scene);
        primaryStage.setTitle("Sistem Absensi Mahasiswa");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
