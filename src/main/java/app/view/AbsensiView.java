package app.view;

import app.controller.AbsensiController;
import app.model.Mahasiswa;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.time.LocalDate;
import java.util.List;

public class AbsensiView extends BorderPane {
    private ComboBox<Mahasiswa> cbMahasiswa;
    private DatePicker dpTanggal;
    private ComboBox<String> cbStatus;
    private TextArea taKeterangan;
    private AbsensiController controller;

    public AbsensiView() {
        setupUI();
    }

    private void setupUI() {
        VBox form = new VBox(15);
        form.setPadding(new Insets(20));
        form.setPrefWidth(300);

        cbMahasiswa = new ComboBox<>();
        cbMahasiswa.setPrefWidth(250);
        cbMahasiswa.setConverter(new javafx.util.StringConverter<Mahasiswa>() {
            @Override
            public String toString(Mahasiswa m) {
                return m == null ? "" : m.getNim() + " - " + m.getNama();
            }

            @Override
            public Mahasiswa fromString(String s) {
                return null;
            }
        });
        dpTanggal = new DatePicker(LocalDate.now());
        cbStatus = new ComboBox<>();
        cbStatus.getItems().addAll("Hadir", "Izin", "Sakit", "Alpha");
        cbStatus.setPrefWidth(250);
        cbStatus.getSelectionModel().selectFirst();
        taKeterangan = new TextArea();
        taKeterangan.setPrefHeight(100);
        taKeterangan.setPromptText("Keterangan (Opsional)");

        Button btnSimpan = new Button("Simpan Absensi");
        btnSimpan.setMaxWidth(Double.MAX_VALUE);
        btnSimpan.setOnAction(e -> {
            if (cbMahasiswa.getSelectionModel().getSelectedItem() == null) {
                new Alert(Alert.AlertType.WARNING, "Pilih mahasiswa!").showAndWait();
                return;
            }
            controller.handleAbsensi(cbMahasiswa.getSelectionModel().getSelectedItem().getId(),
                    dpTanggal.getValue(), cbStatus.getValue(), taKeterangan.getText());
        });

        form.getChildren().addAll(new Label("Form Absensi"), new Label("Mahasiswa:"), cbMahasiswa,
                new Label("Tanggal:"), dpTanggal, new Label("Status:"), cbStatus, new Label("Keterangan:"),
                taKeterangan, btnSimpan);
        setLeft(form);
    }

    public void setController(AbsensiController controller) {
        this.controller = controller;
    }

    public void loadMahasiswa() {
        cbMahasiswa.setItems(FXCollections.observableArrayList(controller.getMahasiswaList()));
    }

    public void clearForm() {
        cbMahasiswa.getSelectionModel().clearSelection();
        dpTanggal.setValue(LocalDate.now());
        cbStatus.getSelectionModel().selectFirst();
        taKeterangan.clear();
    }

    public List<Mahasiswa> getMahasiswaList() {
        return controller.getMahasiswaList();
    }

    // Fixing the controller error from before
    public List<Mahasiswa> getMahasiswaListFromController() {
        // This is a bit messy, I'll fix the Controller to return it.
        return null;
    }
}
