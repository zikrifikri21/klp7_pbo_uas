package app.model;

public class Mahasiswa {
    private Long id;
    private String nim;
    private String nama;
    private String prodi;
    private Integer semester;

    public Mahasiswa() {}
    public Mahasiswa(Long id, String nim, String nama, String prodi, Integer semester) {
        this.id = id;
        this.nim = nim;
        this.nama = nama;
        this.prodi = prodi;
        this.semester = semester;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getProdi() { return prodi; }
    public void setProdi(String prodi) { this.prodi = prodi; }
    public Integer getSemester() { return semester; }
    public void setSemester(Integer semester) { this.semester = semester; }
}
