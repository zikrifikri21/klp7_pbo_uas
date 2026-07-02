package app.controller;

import app.model.Absensi;
import app.service.AbsensiService;
import app.util.AppAlert;
import app.util.CSVExporter;
import app.view.RiwayatView;

import java.time.LocalDate;
import java.util.List;

public class RiwayatController {
    private final AbsensiService absensiService;
    private RiwayatView view;

    public RiwayatController(AbsensiService as) {
        this.absensiService = as;
    }

    public void setView(RiwayatView view) {
        this.view = view;
    }

    public void loadRiwayat(String name, String status, LocalDate start, LocalDate end) {
        try {
            view.updateTable(absensiService.getHistory(name, status, start, end));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void loadRiwayat() {
        loadRiwayat(null, null, null, null);
    }

    public void exportCSV(List<Absensi> list) {
        try {
            CSVExporter.exportToCSV(list, "riwayat_absensi.csv");
            AppAlert.showInfo("Sukses", "File diexport ke riwayat_absensi.csv");
        } catch (Exception e) {
            AppAlert.showError("Gagal", "Gagal mengekspor CSV: " + e.getMessage());
        }
    }
}
