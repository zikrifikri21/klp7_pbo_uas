package app.controller;

import app.model.Mahasiswa;
import app.service.MahasiswaService;
import app.util.AppAlert;
import app.view.MahasiswaView;

import java.util.List;

public class MahasiswaController {
    private final MahasiswaService mahasiswaService;
    private MahasiswaView view;

    public MahasiswaController(MahasiswaService ms) {
        this.mahasiswaService = ms;
    }

    public void setView(MahasiswaView view) {
        this.view = view;
    }

    public void handleAdd(String nim, String nama, String prodi, int semester) {
        try {
            Mahasiswa m = new Mahasiswa(null, nim, nama, prodi, semester);
            mahasiswaService.addMahasiswa(m);
            refresh();
            AppAlert.showInfo("Sukses", "Mahasiswa berhasil ditambahkan");
        } catch (Exception e) {
            AppAlert.showError("Error", e.getMessage());
        }
    }

    public void handleDelete(Long id) {
        if (AppAlert.showConfirm("Konfirmasi", "Hapus mahasiswa ini?")) {
            try {
                mahasiswaService.deleteMahasiswa(id);
                refresh();
            } catch (Exception e) {
                AppAlert.showError("Error", e.getMessage());
            }
        }
    }

    public void refresh() {
        try {
            view.updateTable(mahasiswaService.listAll());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
