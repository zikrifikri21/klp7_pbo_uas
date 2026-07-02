package app.dao.impl;

import app.dao.MahasiswaDAO;
import app.model.Mahasiswa;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PostgreSQLMahasiswaDAO implements MahasiswaDAO {
    private final Connection connection;

    public PostgreSQLMahasiswaDAO(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void create(Mahasiswa entity) throws SQLException {
        String sql = "INSERT INTO mahasiswa (nim, nama, prodi, semester) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, entity.getNim());
            pstmt.setString(2, entity.getNama());
            pstmt.setString(3, entity.getProdi());
            pstmt.setInt(4, entity.getSemester());
            pstmt.executeUpdate();
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                entity.setId(rs.getLong(1));
            }
        }
    }

    @Override
    public void update(Mahasiswa entity) throws SQLException {
        String sql = "UPDATE mahasiswa SET nim = ?, nama = ?, prodi = ?, semester = ? WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, entity.getNim());
            pstmt.setString(2, entity.getNama());
            pstmt.setString(3, entity.getProdi());
            pstmt.setInt(4, entity.getSemester());
            pstmt.setLong(5, entity.getId());
            pstmt.executeUpdate();
        }
    }

    @Override
    public void delete(Long id) throws SQLException {
        String sql = "DELETE FROM mahasiswa WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            pstmt.executeUpdate();
        }
    }

    @Override
    public Optional<Mahasiswa> findById(Long id) throws SQLException {
        String sql = "SELECT * FROM mahasiswa WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return Optional.of(mapResultSetToMahasiswa(rs));
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Mahasiswa> findAll() throws SQLException {
        List<Mahasiswa> list = new ArrayList<>();
        String sql = "SELECT * FROM mahasiswa ORDER BY nama ASC";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapResultSetToMahasiswa(rs));
            }
        }
        return list;
    }

    @Override
    public Optional<Mahasiswa> findByNim(String nim) throws SQLException {
        String sql = "SELECT * FROM mahasiswa WHERE nim = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, nim);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return Optional.of(mapResultSetToMahasiswa(rs));
            }
        }
        return Optional.empty();
    }

    public List<Mahasiswa> search(String keyword) throws SQLException {
        List<Mahasiswa> list = new ArrayList<>();
        String sql = "SELECT * FROM mahasiswa WHERE nama ILIKE ? OR nim ILIKE ? ORDER BY nama ASC";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, "%" + keyword + "%");
            pstmt.setString(2, "%" + keyword + "%");
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToMahasiswa(rs));
            }
        }
        return list;
    }

    private Mahasiswa mapResultSetToMahasiswa(ResultSet rs) throws SQLException {
        Mahasiswa m = new Mahasiswa();
        m.setId(rs.getLong("id"));
        m.setNim(rs.getString("nim"));
        m.setNama(rs.getString("nama"));
        m.setProdi(rs.getString("prodi"));
        m.setSemester(rs.getInt("semester"));
        return m;
    }
}
