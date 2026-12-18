# CheckPoint 3

Aplikasi desktop reservasi lapangan olahraga berbasis Java (Swing & JDBC) dengan penyimpanan data menggunakan MySQL. Pada Checkpoint 3 ini, pengelolaan data modul **Lapangan** dan **Pelanggan** sudah terhubung ke database MySQL lewat Laragon lengkap dengan validasi input dan penanganan error.

---

## Anggota Kelompok & Pembagian Tugas (Kelas 5C - Kelompok C4)

| Nama | NPM | Tugas Utama | File Kode & Pembaruan Dokumen |
| :--- | :--- | :--- | :--- |
| **Novia Fitri** *(Ketua)* | 2410010284 | Fondasi database dan koneksi, form validasi Pelanggan, perapihan validasi/error handling & dokumen, pengumpulan. | `arenabook.sql`, `config.example.properties`, `.gitignore`, `pom.xml`, `Database.java`, `DataAksesException.java`, `DialogPelanggan.java`, Riwayat Perubahan, `README.md`, serta merapikan struktur folder dokumen dan menyelesaikan *merge* ke `main`. |
| **Ricky Abdillah**  | 2410010448 | CRUD Lapangan | `LapanganDao`, `LapanganDaoMemori`, `LapanganDaoJdbc`, `LapanganController`, Rancangan Database. |
| **Ridho Kamaal**  | 2410010059 | CRUD Pelanggan | `PelangganDao`, `PelangganDaoJdbc`, `PelangganController`, Class Diagram Lapisan. |
| **Muhammad Diva Saputra** | 2410010361 | Tampilan Pelanggan, jendela utama, dan perakitan aplikasi | `PelangganTableModel`, `PanelPelanggan`, `JendelaUtama`, `AplikasiArenaBook`, Struktur Paket. |

---

Link Video Demo CP 4 : https://drive.google.com/drive/folders/10ZMG7V-I5PvLJlmE4Jizz9-1pKGbE0_U?usp=sharing
---

## Cara Menjalankan Aplikasi

1. **Tarik Perubahan Terbaru dari GitHub (`main`)**
   - Buka terminal / Git Bash di folder proyek `proyek-pbo2-C4`.
   - Pindah ke branch `main` lalu tarik pembaruan terbaru:
     ```bash
     git checkout main
     git pull origin main
     ```

2. **Nyalakan MySQL di Laragon**
   - Buka **Laragon**, lalu klik **Start** / **Start All** agar layanan **MySQL** aktif.
   - Pastikan database `arenabook` sudah tersedia dan terisi tabel serta data awal dari file `arenabook.sql`.

3. **Atur Konfigurasi Koneksi Database**
   - Salin file `config.example.properties` menjadi `config.properties`.
   - Sesuaikan *host*, nama *database*, *username*, dan *password* MySQL di `config.properties` sesuai pengaturan Laragon lokalmu *(file ini sengaja tidak di-push ke GitHub)*.

4. **Buka & Jalankan di NetBeans**
   - Buka proyek `proyek-pbo2-C4` di **NetBeans** (pastikan berada di branch `[main]`).
   - Klik kanan proyek → **Clean and Build** (agar perubahan terbaru dan *dependencies* Maven termuat rapi), lalu jalankan **`AplikasiArenaBook.java`**.

---

## Deklarasi Penggunaan AI — Checkpoint 3

Pada tahap Checkpoint 3 ini, kami memakai **Claude** dan **Gemini** buat cari referensi dan bantu cek error saat memindahkan penyimpanan data Lapangan dan Pelanggan dari memori ke MySQL, plus merapikan alur CRUD dan penanganan error aplikasinya.

### Hal yang dibantu oleh AI:
- Memahami cara menyambungkan Java ke MySQL lewat JDBC, memakai `PreparedStatement`, membuat `DataAksesException`, serta mengatur konfigurasi lewat `config.example.properties` dan `config.properties` (tanpa ikut ke-push ke GitHub).
- Mencari solusi saat muncul *error* koneksi atau *query*, mengecek validasi input (seperti format nomor telepon, email, dan tarif > 0), pengecekan duplikat nomor telepon, penolakan hapus data berelasi reservasi, serta menyamakan alur pemanggilan antar-lapisan (`config`, `dao`, `dao.jdbc`, `dao.memori`, `controller`, dan `view`).
- Menelusuri masalah saat kerja kelompok di Git dan GitHub, seperti merapikan konflik di `pom.xml`, menyinkronkan perubahan antar-*branch* lewat `pull request` dan `git pull`, serta menyusun skenario *testing* dan alur demo.
```[cite: 2, 3]

Kalau ada file lain atau catatan khusus dari *commit* semalam yang mau ikut disebut di bagianmu, tinggal bilang aja!
