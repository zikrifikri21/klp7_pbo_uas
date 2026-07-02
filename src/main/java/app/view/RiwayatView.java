package app.view;

import app.controller.RiwayatController;
import app.model.Absensi;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import java.time.LocalDate;

public class RiwayatView extends BorderPane {
    private TableView<Absensi> table = new TableView<>();
    private DatePicker dpStart = new DatePicker(LocalDate.now().minusMonths(1));
    private DatePicker dpEnd = new DatePicker(LocalDate.now());
    private ComboBox<String> cbStatus = new ComboBox<>();
    private TextField txtSearch = new TextField();
    private RiwayatController controller;

    public RiwayatView() {
        setupUI();
    }

    private void setupUI() {
        HBox toolbar = new HBox(10);
        toolbar.setPadding(new Insets(10));
        toolbar.setStyle("-fx-background-color: #bdc3c7;");

        cbStatus.getItems().addAll("Hadir", "Izin", "Sakit", "Alpha", "");
        cbStatus.setPromptText("Semua");

        Button btnFilter = new Button("Filter");
        btnFilter.setOnAction(e -> controller.loadRiwayat(
            txtSearch.getText().isBlank() ? null : txtSearch.getText(),
            cbStatus.getValue(),
            dpStart.getValue(),
            dpEnd.getValue()
        ));

        Button btnExport = new Button("Export CSV");
        btnExport.setOnAction(e -> controller.exportCSV(table.getItems()));

        toolbar.getChildren().addAll(new Label("Mulai:"), dpStart, new Label("Sampai:"), dpEnd, cbStatus, txtSearch, btnFilter, btnExport);

        TableColumn<Absensi, LocalDate> colDate = new TableColumn<>("Tanggal");
        colDate.setCellValueFactory(new PropertyValueFactory<>("tanggal"));

        TableColumn<Absensi, String> colTime = new TableColumn<>("Jam");
        colTime.setCellValueFactory(new PropertyValueFactory<>("jam"));

        TableColumn<Absensi, String> colNim = new TableColumn<>("NIM");
        colNim.setCellValueFactory(new PropertyValueFactory<>("nim"));

        TableColumn<Absensi, String> colNama = new TableColumn<>("Nama");
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));

        TableColumn<Absensi, String> colStatus = new TableColumn<>("Status");
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        table.getColumns().addAll(colDate, colTime, colNim, colNama, colStatus);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        setTop(toolbar);
        setCenter(table);
    }

    public void setController(RiwayatController controller) {
        this.controller = controller;
    }

    public void loadRiwayat() {
        controller.loadRiwayat();
    }

    public void updateTable(java.util.List<Absensi> list) {
        table.setItems(FXCollections.observableArrayList(list));
    }
}
