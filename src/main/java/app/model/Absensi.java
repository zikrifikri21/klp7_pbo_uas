package app.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Absensi {
    private Long id;
    private Long mahasiswaId;
    private String nim; 
    private String nama;
    private LocalDate tanggal;
    private LocalTime jam;
    private String status;
    private String keterangan;

    public Absensi() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getMahasiswaId() { return mahasiswaId; }
    public void setMahasiswaId(Long mahasiswaId) { this.mahasiswaId = mahasiswaId; }
    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public LocalDate getTanggal() { return tanggal; }
    public void setTanggal(LocalDate tanggal) { this.tanggal = tanggal; }
    public LocalTime getJam() { return jam; }
    public void setJam(LocalTime jam) { this.jam = jam; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getKeterangan() { return keterangan; }
    public void setKeterangan(String keterangan) { this.keterangan = keterangan; }
}
