package app.dao;

import app.model.Mahasiswa;
import java.util.List;
import java.util.Optional;

public interface MahasiswaDAO extends GenericDAO<Mahasiswa> {
    Optional<Mahasiswa> findByNim(String nim) throws Exception;
    List<Mahasiswa> search(String keyword) throws Exception;
}
