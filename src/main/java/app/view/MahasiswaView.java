package app.view;

import app.controller.MahasiswaController;
import app.model.Mahasiswa;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;

public class MahasiswaView extends BorderPane {
    private TableView<Mahasiswa> table = new TableView<>();
    private TextField txtNim = new TextField();
    private TextField txtNama = new TextField();
    private TextField txtProdi = new TextField();
    private TextField txtSemester = new TextField();
    private MahasiswaController controller;

    public MahasiswaView() {
        setupTable();
        setupForm();
    }

    public void setController(MahasiswaController controller) {
        this.controller = controller;
    }

    private void setupTable() {
        TableColumn<Mahasiswa, String> colNim = new TableColumn<>("NIM");
        colNim.setCellValueFactory(new PropertyValueFactory<>("nim"));

        TableColumn<Mahasiswa, String> colNama = new TableColumn<>("Nama");
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));

        TableColumn<Mahasiswa, String> colProdi = new TableColumn<>("Prodi");
        colProdi.setCellValueFactory(new PropertyValueFactory<>("prodi"));

        TableColumn<Mahasiswa, Integer> colSem = new TableColumn<>("Semester");
        colSem.setCellValueFactory(new PropertyValueFactory<>("semester"));

        TableColumn<Mahasiswa, String> colAction = new TableColumn<>("Aksi");
        colAction.setCellFactory(param -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    Button btnDel = new Button("Hapus");
                    btnDel.setStyle("-fx-background-color: red; -fx-text-fill: white;");
                    btnDel.setOnAction(e -> controller.handleDelete(param.getTableView().getItems().get(getIndex()).getId()));
                    setGraphic(btnDel);
                }
            }
        });

        table.getColumns().addAll(colNim, colNama, colProdi, colSem, colAction);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
    }

    private void setupForm() {
        VBox form = new VBox(10);
        form.setPadding(new Insets(20));
        form.setPrefWidth(250);
        form.setStyle("-fx-background-color: white; -fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.1), 5, 0, 0, 0);");

        form.getChildren().addAll(
                new Label("Form Mahasiswa"),
                new Label("NIM"), txtNim,
                new Label("Nama"), txtNama,
                new Label("Prodi"), txtProdi,
                new Label("Semester"), txtSemester,
                createAddBtn()
        );
        setRight(form);
        setCenter(table);
    }

    private Button createAddBtn() {
        Button btn = new Button("Simpan");
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setOnAction(e -> {
            try {
                controller.handleAdd(txtNim.getText(), txtNama.getText(), txtProdi.getText(), Integer.parseInt(txtSemester.getText()));
                txtNim.clear(); txtNama.clear(); txtProdi.clear(); txtSemester.clear();
            } catch (Exception ex) {
                // Error handled in controller
            }
        });
        return btn;
    }

    public void updateTable(java.util.List<Mahasiswa> list) {
        table.setItems(FXCollections.observableArrayList(list));
    }
}
