package app.service;

import app.dao.AbsensiDAO;
import app.dao.impl.PostgreSQLAbsensiDAO;
import app.model.Absensi;
import app.config.DatabaseConfig;

import java.sql.Connection;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AbsensiService {
    private final AbsensiDAO absensiDAO;

    public AbsensiService() {
        try {
            Connection conn = DatabaseConfig.getConnection();
            this.absensiDAO = new PostgreSQLAbsensiDAO(conn);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize AbsensiService", e);
        }
    }

    public void record(Long mahasiswaId, LocalDate date, String status, String keterangan) throws Exception {
        if (absensiDAO.isAlreadyAbsence(mahasiswaId, date)) {
            throw new Exception("Mahasiswa sudah absen pada tanggal ini!");
        }

        Absensi a = new Absensi();
        a.setMahasiswaId(mahasiswaId);
        a.setTanggal(date);
        a.setJam(LocalTime.now());
        a.setStatus(status);
        a.setKeterangan(keterangan);
        
        absensiDAO.recordAbsensi(a);
    }

    public List<Absensi> getHistory(String name, String status, LocalDate start, LocalDate end) throws Exception {
        return absensiDAO.findHistory(name, status, start, end);
    }

    public Map<String, Integer> getTodayStats() throws Exception {
        LocalDate today = LocalDate.now();
        List<Absensi> absenses = absensiDAO.findHistory(null, null, today, today);
        
        Map<String, Integer> stats = new HashMap<>();
        stats.put("Hadir", 0);
        stats.put("Izin", 0);
        stats.put("Sakit", 0);
        stats.put("Alpha", 0);

        for (Absensi a : absenses) {
            String s = a.getStatus();
            stats.put(s, stats.getOrDefault(s, 0) + 1);
        }
        return stats;
    }
}
