package app.dao;

import app.model.Absensi;
import java.time.LocalDate;
import java.util.List;

public interface AbsensiDAO extends GenericDAO<Absensi> {
    void recordAbsensi(Absensi absensi) throws Exception;
    boolean isAlreadyAbsence(Long mahasiswaId, LocalDate date) throws Exception;
    List<Absensi> findHistory(String name, String status, LocalDate startDate, LocalDate endDate) throws Exception;
    List<Absensi> getStatsByStatus(LocalDate date) throws Exception;
}
