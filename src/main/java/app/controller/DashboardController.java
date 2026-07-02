package app.controller;

import app.model.Mahasiswa;
import app.model.Absensi;
import app.service.MahasiswaService;
import app.service.AbsensiService;
import app.view.DashboardView;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class DashboardController {
    private final MahasiswaService mahasiswaService;
    private final AbsensiService absensiService;
    private DashboardView view;

    public DashboardController(MahasiswaService ms, AbsensiService as) {
        this.mahasiswaService = ms;
        this.absensiService = as;
    }

    public void setView(DashboardView view) {
        this.view = view;
    }

    public void refreshDashboard() {
        try {
            long jmlMahasiswa = mahasiswaService.listAll().size();
            Map<String, Integer> stats = absensiService.getTodayStats();

            view.updateStats(jmlMahasiswa, 
                stats.getOrDefault("Hadir", 0), 
                stats.getOrDefault("Izin", 0), 
                stats.getOrDefault("Sakit", 0), 
                stats.getOrDefault("Alpha", 0));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
