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

### Checkpoint 4 — ArenaBook

Aplikasi desktop reservasi lapangan olahraga berbasis Java (Swing & JDBC) dengan penyimpanan data menggunakan MySQL. Pada **Checkpoint 4** ini, aplikasi telah dilengkapi fitur **Login**, transaksi **Reservasi & Pembayaran** melalui `ReservasiService`, **Laporan Daftar Reservasi & Rekap per Lapangan** (filter, ekspor CSV, dan cetak), **Unit Test** (`ReservasiServiceTest`), serta perbaikan seluruh **4 temuan hasil uji kegunaan** dari Kelompok C3.

---

## Anggota Kelompok & Pembagian Tugas (Kelas 5C - Kelompok C4)

| Nama | NPM | Tugas Utama | File Kode & Pembaruan Dokumen |
| :--- | :--- | :--- | :--- |
| **Novia Fitri** *(Ketua)* | 2410010284 | Fondasi CP4 (`pom.xml`, SQL, enum, model, `Format`), **fitur Login**, `ReservasiService`, unit test, **perbaikan seluruh temuan uji kegunaan**, perapihan dokumen & pengumpulan. | `pom.xml`, `arenabook.sql`, fitur Login, `StatusReservasi`, `StatusPembayaran`, `Reservasi`, `Pembayaran`, `BarisReservasi`, `RekapLapangan`, `Format.java`, `AturanReservasiException`, `ReservasiService`, `ReservasiServiceTest`, perbaikan temuan 1–4, `README.md`, serta merapikan struktur folder dokumen dan menyelesaikan *merge* ke `main`. |
| **Ricky Abdillah** | 2410010448 | DAO Reservasi dan Pembayaran | `ReservasiDao`, `ReservasiDaoJdbc`. |
| **Ridho Kamaal** | 2410010059 | Seluruh halaman Laporan & ekspor CSV | `LaporanDao`, `LaporanDaoJdbc`, `BarisReservasiTableModel`, `RekapLapanganTableModel`, `RupiahRenderer`, `EksporCsv`, `PanelLaporan`, `LaporanController`. |
| **Muhammad Diva Saputra** | 2410010361 | Halaman Reservasi, jendela utama, dan perakitan aplikasi | `PanelReservasi`, `PilihanRenderer`, `ReservasiController`, `JendelaUtama`, `AplikasiArenaBook`. |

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
   - Buka **HeidiSQL** > **File** > **Load SQL file** > pilih `arenabook.sql` > tekan **F9** *(wajib dijalankan ulang agar struktur dan data contoh CP4 dengan status enum sesuai)*.

3. **Atur Konfigurasi Koneksi Database**
   - Salin file `config.example.properties` menjadi `config.properties`.
   - Sesuaikan *host*, nama *database*, *username*, dan *password* MySQL di `config.properties` sesuai pengaturan Laragon lokalmu *(file ini sengaja tidak di-push ke GitHub)*.

4. **Buka & Jalankan di NetBeans**
   - Buka proyek `proyek-pbo2-C4` di **NetBeans** (pastikan berada di branch `[main]`).
   - Klik kanan proyek → **Clean and Build** (tunggu sampai muncul `BUILD SUCCESS`), lalu jalankan **`AplikasiArenaBook.java`** (atau tekan **F6**).
   - **Login Aplikasi:**
     - **Petugas:** `petugas` / `petugas123`
     - **Kepala:** `kepala` / `kepala123`
   - **Menjalankan Unit Test:** klik kanan proyek di NetBeans → **Test** (target: seluruh 8 unit test di `ReservasiServiceTest` lulus; *test* memakai data tiruan di memori sehingga MySQL boleh mati).

---

## Hasil Uji Kegunaan & Perbaikan Temuan (Checkpoint 4)

Pengujian kegunaan dilakukan pada **27 Desember 2026** oleh **Kelompok C3** (fasilitator: Muhammad Zulfy) terhadap **4 peserta (P1–P4)** dengan **4 skenario tugas (T1–T4)**.

### Rekap Keberhasilan

| Tugas | P1 | P2 | P3 | P4 | Berhasil |
| :--- | :---: | :---: | :---: | :---: | :---: |
| **T1** (Tambah pelanggan baru) | Berhasil | Berhasil | Berhasil | Berhasil | **4/4** |
| **T2** (Buat reservasi lapangan) | Berhasil | Berhasil | Berhasil | Berhasil | **4/4** |
| **T3** (Catat & konfirmasi pembayaran) | Dibantu | Berhasil | Berhasil | Berhasil | **3/4** |
| **T4** (Baca rekap & ekspor CSV) | Berhasil | Berhasil | Berhasil | Berhasil | **4/4** |

### Daftar Temuan & Perbaikan

Seluruh temuan berikut telah diperbaiki dan diuji ulang pada **27 Desember 2026** oleh **Novia Fitri (Kelompok C4)**.
| No | Masalah (Skor & Heuristik) | Perubahan yang Dilakukan | Bukti Sebelum (TM) | Bukti Sesudah |
| :-: | :--- | :--- | :---: | :---: |
| **1** | Rekap menghitung 2 reservasi (4 jam), padahal yang dikonfirmasi hanya 1.<br>*(Skor: 3 - Mayor \| Konsistensi dan standar)* | Rekap per Lapangan sekarang mengikuti filter **Status**. Jumlah, total jam, dan pendapatan hanya dihitung dari reservasi yang sesuai pilihan, sedangkan `"Semua status"` tetap tidak menghitung reservasi yang dibatalkan. | ![TM1 Rekap](docs/CheckPoint%204/images4/TM1..jpeg)<br>![TM1 CSV](docs/CheckPoint%204/images4/TM1.jpeg) | ![Perbaikan 1](docs/CheckPoint%204/images4/Perbaikan%20Temuan%201.png) |
| **2** | Kolom **Kode** kosong pada reservasi baru.<br>*(Skor: 2 - Minor \| Konsistensi dan standar)* | Penyimpanan reservasi diperbaiki sehingga kode `RSV-000x` dibuat otomatis dari nomor ID. Reservasi baru langsung tampil dengan kode (contoh: `RSV-0004`) di tabel dan pada pesan bagian bawah. | ![TM2](docs/CheckPoint%204/images4/TM2.jpeg) | ![Perbaikan 2](docs/CheckPoint%204/images4/Perbaikan%20Temuan%202.png) |
| **3** | Bukti bayar harus diketik sebagai nama file.<br>*(Skor: 2 - Minor \| Pencegahan kesalahan)* | Tombol **Catat Pembayaran** sekarang membuka jendela pilih file (`jpg`, `jpeg`, `png`, `pdf`), sehingga nama file bukti tidak perlu diketik manual. | ![TM3](docs/CheckPoint%204/images4/TM3.jpeg) | ![Perbaikan 3](docs/CheckPoint%204/images4/Perbaikan%20Temuan%203.png) |
| **4** | Pilihan pelanggan berubah sendiri menjadi Andi Pratama setelah reservasi disimpan, sedangkan tanggal dan jam tetap terisi.<br>*(Skor: 2 - Minor \| Pencegahan kesalahan)* | Setelah reservasi tersimpan, pilihan pelanggan dan lapangan serta isian tanggal, jam mulai, dan jam selesai dikosongkan otomatis. | ![TM4](docs/CheckPoint%204/images4/TM4.png) | ![Perbaikan 4](docs/CheckPoint%204/images4/Perbaikan%20Temuan%204.jpg) |
---

## Deklarasi Penggunaan AI — Checkpoint 4

Pada tahap Checkpoint 4 ini, kami memakai **Claude** dan **Gemini** buat cari referensi dan bantu cek error saat menyusun fitur login, transaksi reservasi & pembayaran, laporan & ekspor CSV, unit test, serta merapikan perbaikan hasil uji kegunaan dan dokumentasi `README.md`.

### Hal yang dibantu oleh AI:
- Menyusun referensi kode enum (`StatusReservasi`, `StatusPembayaran`), model, `Format.java`, layanan transaksi (`ReservasiService`), `AturanReservasiException`, dan unit test (`ReservasiServiceTest`).
- Mencari solusi saat muncul *error* koneksi, *query* laporan (`LaporanDaoJdbc`), ekspor CSV (`EksporCsv`), serta menyamakan alur pemanggilan antar-lapisan (`dao`, `dao.jdbc`, `service`, `controller`, dan `view`).
- Membantu saat error dalam pembuatan fitur login.
- Menelusuri perbaikan untuk keempat temuan hasil uji kegunaan dari Kelompok C3, serta membantu merapikan konflik Git/GitHub, laporan uji kegunaan, dan `README.md`.

### Hal yang kami lakukan sendiri:
- Tetap mencoba menyusun dan menulis sebagian kode, lalu menyesuaikan dan mengintegrasikannya ke proyek NetBeans sesuai pembagian tugas tim.
- Menyiapkan dan menjalankan MySQL di Laragon/HeidiSQL, mengecek skema serta data contoh di `arenabook.sql`, dan menjaga `config.properties` tetap di `.gitignore`.
- Menyusun tata letak form (`.form`), merakit alur aplikasi, serta memastikan fitur CP3 tetap jalan setelah perubahan.
- Menjalankan *build*, *unit test*, dan pengujian manual langsung di aplikasi, termasuk mengambil *screenshot* bukti sebelum dan sesudah perbaikan.
- Memfasilitasi dan mencatat uji kegunaan antar-kelompok, mengecek ulang perbaikan temuan T1–T4, serta mengelola *branch*, *commit*, *push*, dan *merge* di GitHub.
