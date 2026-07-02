package app.view;

import app.controller.*;
import app.service.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class MainView extends BorderPane {
    private StackPane contentArea;
    private Label lblTitle;
    
    private UserService userService;
    private MahasiswaService mahasiswaService;
    private AbsensiService absensiService;
    
    private DashboardController dashboardController;
    private MahasiswaController mahasiswaController;
    private AbsensiController absensiController;
    private RiwayatController riwayatController;
    private LoginController loginController;

    public MainView(UserService us, MahasiswaService ms, AbsensiService as) {
        this.userService = us;
        this.mahasiswaService = ms;
        this.absensiService = as;

        setupLayout();
    }

    private void setupLayout() {
        // Sidebar
        VBox sidebar = new VBox(10);
        sidebar.setPrefWidth(250);
        sidebar.setStyle("-fx-background-color: #2c3e50;");
        sidebar.setPadding(new Insets(20));

        Label lblAppTitle = new Label("ABSENSI APP");
        lblAppTitle.setFont(Font.font("System", FontWeight.BOLD, 18));
        lblAppTitle.setTextFill(Color.WHITE);
        lblAppTitle.setPrefHeight(50);

        Button btnDash = createSidebarBtn("Dashboard");
        Button btnMhs = createSidebarBtn("Mahasiswa");
        Button btnAbsen = createSidebarBtn("Absensi");
        Button btnRiwayat = createSidebarBtn("Riwayat");
        Button btnLogout = createSidebarBtn("Logout");
        btnLogout.setStyle("-fx-background-color: #e74c3c;");

        sidebar.getChildren().addAll(lblAppTitle, new Separator(), btnDash, btnMhs, btnAbsen, btnRiwayat, btnLogout);

        contentArea = new StackPane();
        contentArea.setStyle("-fx-background-color: #ecf0f1;");

        setLeft(sidebar);
        setCenter(contentArea);

        btnDash.setOnAction(e -> showDashboard());
        btnMhs.setOnAction(e -> showMahasiswa());
        btnAbsen.setOnAction(e -> showAbsensi());
        btnRiwayat.setOnAction(e -> showRiwayat());
        btnLogout.setOnAction(e -> System.exit(0));

        showDashboard();
    }

    private Button createSidebarBtn(String text) {
        Button btn = new Button(text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 14px; -fx-alignment: CENTER_LEFT;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #34495e; -fx-text-fill: white; -fx-font-size: 14px; -fx-alignment: CENTER_LEFT;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 14px; -fx-alignment: CENTER_LEFT;"));
        return btn;
    }

    private void showDashboard() {
        DashboardView dv = new DashboardView();
        if (dashboardController == null) {
            dashboardController = new DashboardController(mahasiswaService, absensiService);
        }
        dashboardController.setView(dv);
        dashboardController.refreshDashboard();
        contentArea.getChildren().setAll(dv);
    }

    private void showMahasiswa() {
        MahasiswaView mv = new MahasiswaView();
        if (mahasiswaController == null) {
            mahasiswaController = new MahasiswaController(mahasiswaService);
        }
        mahasiswaController.setView(mv);
        mv.setController(mahasiswaController);
        mahasiswaController.refresh();
        contentArea.getChildren().setAll(mv);
    }

    private void showAbsensi() {
        AbsensiView av = new AbsensiView();
        if (absensiController == null) {
            absensiController = new AbsensiController(absensiService, mahasiswaService);
        }
        absensiController.setView(av);
        av.setController(absensiController);
        absensiController.loadMahasiswa();
        contentArea.getChildren().setAll(av);
    }

    private void showRiwayat() {
        RiwayatView rv = new RiwayatView();
        if (riwayatController == null) {
            riwayatController = new RiwayatController(absensiService);
        }
        riwayatController.setView(rv);
        rv.setController(riwayatController);
        riwayatController.loadRiwayat();
        contentArea.getChildren().setAll(rv);
    }
}