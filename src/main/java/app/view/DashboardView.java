package app.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class DashboardView extends VBox {
    private VBox lblTotal;
    private VBox lblHadir;
    private VBox lblIzin;
    private VBox lblSakit;
    private VBox lblAlpha;

    public DashboardView() {
        this.setPadding(new Insets(30));
        this.setSpacing(20);
        this.setStyle("-fx-background-color: #ecf0f1;");

        Label lblTitle = new Label("Dashboard Statistik");
        lblTitle.setFont(Font.font("System", FontWeight.BOLD, 24));

        HBox cards = new HBox(20);
        cards.setAlignment(Pos.CENTER);

        lblTotal = createCard("Mahasiswa", "0", "#3498db");
        lblHadir = createCard("Hadir", "0", "#2ecc71");
        lblIzin = createCard("Izin", "0", "#f1c40f");
        lblSakit = createCard("Sakit", "0", "#e67e22");
        lblAlpha = createCard("Alpha", "0", "#e74c3c");

        cards.getChildren().addAll(lblTotal, lblHadir, lblIzin, lblSakit, lblAlpha);

        this.getChildren().addAll(lblTitle, cards);
    }

    private VBox createCard(String title, String value, String color) {
        VBox card = new VBox(10);
        card.setAlignment(Pos.CENTER);
        card.setPrefSize(200, 150);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 5);");

        Label lblT = new Label(title);
        lblT.setFont(Font.font("System", FontWeight.BOLD, 16));

        Label lblV = new Label(value);
        lblV.setFont(Font.font("System", FontWeight.BOLD, 32));
        lblV.setTextFill(Color.web(color));

        card.getChildren().addAll(lblT, lblV);
        return card;
    }

    public void updateStats(long total, int hadir, int izin, int sakit, int alpha) {
        setTextValue(lblTotal, String.valueOf(total));
        setTextValue(lblHadir, String.valueOf(hadir));
        setTextValue(lblIzin, String.valueOf(izin));
        setTextValue(lblSakit, String.valueOf(sakit));
        setTextValue(lblAlpha, String.valueOf(alpha));
    }

    private void setTextValue(VBox card, String val) {
        Label lblValue = (Label) card.getChildren().get(1);
        lblValue.setText(val);
    }
}
