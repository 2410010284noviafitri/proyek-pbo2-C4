# ArenaBook — Aplikasi Reservasi Lapangan Olahraga

## Deklarasi Penggunaan AI

### CheckPoint 1

Dalam pengerjaan Checkpoint 1 ini, kami dari kelompok C4 (Novia Fitri, Ridho Kamaal, Ricky Abdillah, dan Muhammad Diva Saputra) menggunakan bantuan AI (**Claude**) sebagai referensi belajar saat menyusun dokumen kebutuhan sistem.

**Hal yang dibantu oleh AI:**
- Memahami cara memetakan alur reservasi lapangan ke dalam *use case diagram* dan *activity diagram*, serta mempelajari dasar penggunaan Git dan GitHub untuk kerja kelompok.
- Merapikan tata bahasa pada draf tulisan masing-masing anggota (bagian analisis masalah, kebutuhan sistem, dan skenario *use case*) agar lebih enak dibaca.
- Mengecek keseragaman penulisan nama aktor (*Admin* dan *Pelanggan*) serta istilah di seluruh bagian dokumen.

**Hal yang kami kerjakan sendiri:**
Penentuan topik **ArenaBook**, aturan bisnis reservasi, pembuatan diagram, penyesuaian isi dokumen dengan ketentuan tugas, pengelolaan repositori GitHub, serta penggabungan dokumen akhir dikerjakan langsung oleh anggota kelompok sesuai pembagian tugas.

---

### CheckPoint 2

Pada tahap Checkpoint 2, kami menggunakan **Claude** dan **Gemini** sebagai tempat bertanya dan mencari referensi saat mulai mengimplementasikan rancangan ke dalam proyek Java Maven.

**Hal yang dibantu oleh AI:**
- Memahami penerapan konsep *layered architecture* pada *class diagram* serta pembagian paket proyek (`model`, `dao`, `dao.memori`, dan `view`) di NetBeans.
- Mencari solusi saat menemui error atau kendala teknis pada tampilan Java Swing dengan tema FlatLaf (seperti pengaturan `LapanganTableModel`, `PanelLapangan`, dan `DialogLapangan`), serta saat mengatasi *merge conflict* pada berkas dokumen dan *pull request* di GitHub.
- Merapikan kalimat pada revisi dokumen kebutuhan agar sesuai dengan struktur kode yang dibuat.

**Hal yang kami kerjakan sendiri:**
Perancangan struktur kelas, penulisan dan pengujian kode di setiap modul, pembuatan tampilan form di NetBeans, pengelolaan *branch*, *commit*, dan *pull request* di GitHub, hingga penyusunan dokumen revisi dikerjakan langsung oleh kelompok kami.

---

### CheckPoint 3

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

Link Video Demo CP 3 : https://drive.google.com/drive/folders/10ZMG7V-I5PvLJlmE4Jizz9-1pKGbE0_U?usp=sharing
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

### Hal yang kami kerjakan sendiri:
Menjalankan MySQL lewat Laragon dan menyiapkan data awal *database* `arenabook.sql`, menulis `Database.java`, mengerjakan CRUD Lapangan dan Pelanggan (DAO JDBC, DAO memori, controller, tabel model, panel/dialog, `JendelaUtama`, dan `AplikasiArenaBook`) sesuai pembagian tugas masing-masing, melakukan tes dan perekaman demo di NetBeans, serta memperbarui dokumen dan `README.md` dikerjakan sendiri oleh kelompok kami.
