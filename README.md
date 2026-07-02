# Sistem Absensi Mahasiswa

Aplikasi desktop berbasis JavaFX untuk manajemen absensi mahasiswa dengan arsitektur **MVC (Model-View-Controller)** dan **DAO (Data Access Object)**.

## Fitur Utama
- **Login Admin**: Menggunakan enkripsi **BCrypt** untuk keamanan password.
- **Dashboard**: Menampilkan statistik ringkas (Total Mhs, Hadir, Izin, Sakit, Alpha).
- **Manajemen Mahasiswa**: CRUD lengkap (Create, Read, Update, Delete) dengan validasi.
- **Sistem Absensi**: Input absensi harian dengan validasi (tidak boleh double absen di hari yang sama).
- **Riwayat Absensi**: Tabel riwayat dengan fitur filter dan pencarian.
- **Export Data**: Ekspor riwayat absensi ke format **CSV**.
- **Statistik**: Visualisasi sederhana pada dashboard.

## Teknologi yang Digunakan
- **Java 21** (OpenJDK Temurin)
- **Maven** (Dependency Management)
- **JavaFX** (GUI)
- **PostgreSQL** (Database utama - mudah diganti ke MySQL)
- **BCrypt** (Keamanan Password)
- **ControlsFX** (Komponen UI tambahan)

## Struktur Proyek (MVC + DAO)
- `app.model`: Entitas data (User, Mahasiswa, Absensi).
- `app.view`: Komponen antarmuka (GUI) menggunakan JavaFX.
- `app.controller`: Logika navigasi dan penghubung antara View dan Service.
- `app.service`: Logika bisnis (Business Logic).
- `app.dao`: Interface untuk akses data.
- `app.dao.impl`: Implementasi SQL spesifik database.
- `app.config`: Konfigurasi database.
- `app.util`: Utilitas (Export, Alert).

## Prasyarat
1. **JDK 21** terinstall.
2. **Maven** terinstall.
3. **PostgreSQL** berjalan di localhost port 5432.

## Cara Instalasi & Menjalankan

### 1. Setup Database
Jalankan script SQL yang tersedia di `psql -U postgres -h localhost -p 5432 < src/main/resources/database.sql` pada database PostgreSQL Anda.

### 2. Konfigurasi Database
Edit file `src/main/resources/application.properties` untuk menyesuaikan `username` dan `password` database Anda.

### 3. Build & Run
Gunakan Maven untuk menjalankan aplikasi:

```bash
mvn clean javafx:run
```

## Cara Penggunaan (Admin Default)
- **Username**: `admin`
- **Password**: `admin123`

---
*Dibuat dengan standar Clean Code & SOLID Principles.*
