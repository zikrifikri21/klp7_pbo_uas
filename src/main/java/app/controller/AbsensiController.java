package app.controller;

import app.model.Absensi;
import app.model.Mahasiswa;
import app.service.AbsensiService;
import app.service.MahasiswaService;
import app.util.AppAlert;
import app.view.AbsensiView;

import java.time.LocalDate;
import java.util.List;

public class AbsensiController {
    private final AbsensiService absensiService;
    private final MahasiswaService mahasiswaService;
    private AbsensiView view;

    public AbsensiController(AbsensiService as, MahasiswaService ms) {
        this.absensiService = as;
        this.mahasiswaService = ms;
    }

    public void setView(AbsensiView view) {
        this.view = view;
    }

    public List<Mahasiswa> getMahasiswaList() {
        try {
            return mahasiswaService.listAll();
        } catch (Exception e) {
            return List.of();
        }
    }

    public void loadMahasiswa() {
        try {
            view.loadMahasiswa();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void handleAbsensi(Long mahasiswaId, LocalDate date, String status, String keterangan) {
        try {
            absensiService.record(mahasiswaId, date, status, keterangan);
            AppAlert.showInfo("Sukses", "Absensi berhasil disimpan");
            view.clearForm();
        } catch (Exception e) {
            AppAlert.showError("Gagal", e.getMessage());
        }
    }
}
