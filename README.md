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

Pada tahap Checkpoint 3 ini, kami memakai **Claude** dan **Gemini** buat cari referensi dan bantu cek error saat memindahkan penyimpanan data Lapangan dan Pelanggan dari memori ke MySQL, plus merapikan alur CRUD dan tampilan aplikasinya.

**Hal yang dibantu oleh AI:**
- Memahami cara menyambungkan Java ke MySQL lewat JDBC, memakai `PreparedStatement`, membuat `DataAksesException`, serta mengatur konfigurasi lewat `config.example.properties` dan `config.properties` (tanpa ikut ke-push ke GitHub).
- Mencari solusi saat muncul *error* koneksi atau *query*, mengecek validasi input di `DialogPelanggan` (nama, nomor telepon, email, alamat), serta menyamakan alur pemanggilan antar-lapisan (`config`, `dao`, `dao.jdbc`, `controller`, dan `view`).
- Menelusuri masalah saat kerja kelompok di Git dan GitHub, seperti merapikan konflik di `pom.xml` dan menyinkronkan perubahan antar-*branch* lewat `git pull` dan `pull request`.

**Hal yang kami kerjakan sendiri:**
Menjalankan `arenabook.sql` di MySQL, menulis `Database.java`, mengerjakan CRUD Lapangan dan Pelanggan (DAO JDBC, controller, `PelangganTableModel`, `PanelPelanggan`, `JendelaUtama`, dan `AplikasiArenaBook`) sesuai pembagian tugas masing-masing, melakukan tes bersama di NetBeans, serta memperbarui dokumen dan `README.md` dikerjakan sendiri oleh kelompok kami.
