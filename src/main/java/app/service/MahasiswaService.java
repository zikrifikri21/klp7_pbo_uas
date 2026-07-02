package app.service;

import app.dao.MahasiswaDAO;
import app.dao.impl.PostgreSQLMahasiswaDAO;
import app.model.Mahasiswa;
import app.config.DatabaseConfig;

import java.sql.Connection;
import java.util.List;
import java.util.Optional;

public class MahasiswaService {
    private final MahasiswaDAO mahasiswaDAO;

    public MahasiswaService() {
        try {
            Connection conn = DatabaseConfig.getConnection();
            this.mahasiswaDAO = new PostgreSQLMahasiswaDAO(conn);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize MahasiswaService", e);
        }
    }

    public void addMahasiswa(Mahasiswa m) throws Exception {
        if (m.getNim() == null || m.getNim().isEmpty()) throw new IllegalArgumentException("NIM wajib diisi");
        if (m.getNama() == null || m.getNama().isEmpty()) throw new IllegalArgumentException("Nama wajib diisi");
        if (m.getSemester() == null || m.getSemester() < 1) throw new IllegalArgumentException("Semester tidak valid");
        
        if (mahasiswaDAO.findByNim(m.getNim()).isPresent()) {
            throw new Exception("NIM sudah terdaftar!");
        }
        mahasiswaDAO.create(m);
    }

    public void updateMahasiswa(Mahasiswa m) throws Exception {
        mahasiswaDAO.update(m);
    }

    public void deleteMahasiswa(Long id) throws Exception {
        mahasiswaDAO.delete(id);
    }

    public List<Mahasiswa> listAll() throws Exception {
        return mahasiswaDAO.findAll();
    }

    public Optional<Mahasiswa> findByNim(String nim) throws Exception {
        return mahasiswaDAO.findByNim(nim);
    }

    public List<Mahasiswa> search(String keyword) throws Exception {
        return mahasiswaDAO.search(keyword);
    }
}
