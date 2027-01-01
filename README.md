# ArenaBook
Aplikasi desktop reservasi lapangan olahraga. Proyek Pemrograman Berbasis Objek 2, UNISKA Banjarmasin, Kelompok C4.

## Fitur
- Login Admin dan Petugas, kata sandi disimpan sebagai hash, akun terkunci 5 menit setelah 3 kali gagal.
- Data lapangan (Admin) dan data pelanggan: tambah, ubah, hapus, cari.
- Reservasi: pesan (kode RSV otomatis, form kosong setelah disimpan), catat pembayaran dengan memilih file bukti (jpg, jpeg, png, pdf), konfirmasi, tolak, batal, cek jadwal bentrok. Pilih satu baris reservasi agar tombol aksinya aktif.
- Laporan daftar reservasi dan rekap per lapangan (Admin) mengikuti filter tanggal dan status, ekspor CSV, dan cetak.

## Prasyarat
JDK 21 atau lebih baru, Apache NetBeans (Maven), MySQL 8 (Laragon).

## Instalasi
1. Clone repository ini.
2. Jalankan MySQL, lalu jalankan database/arenabook.sql di HeidiSQL. Data lama bisa terhapus.
3. Salin config.example.properties menjadi config.properties, lalu isi kata sandi MySQL Anda (kosongkan jika tidak ada).
4. Buka di NetBeans dan tekan F6.

## Akun contoh
| Username | Kata sandi | Peran |
|---|---|---|
| admin | admin123 | Admin |
| petugas | petugas123 | Petugas |

## Membuat dan menjalankan JAR
1. Clean and Build, hasilnya target/arenabook.jar.
2. Letakkan JAR dan config.properties di satu folder.
3. Dari folder itu jalankan: java -jar arenabook.jar

## Struktur paket
| Paket | Isi |
|---|---|
| model | Data dan enum |
| dao, dao.jdbc | Akses database |
| service | Aturan reservasi dan login |
| controller | Penghubung view dengan service atau DAO |
| view | Form Swing |
| util | Format, CSV, kata sandi |
| config | Koneksi database |

## Pengujian
Klik kanan proyek, Test. Test tidak memerlukan database.

## Alur kerja Git tim
1. Buat branch dari main terbaru untuk setiap perubahan.
2. Commit kecil dengan pesan yang jelas. File .form di-commit bersama file .java.
3. Push branch, lalu buat pull request ke main dan isi templatenya.
4. Minimal satu anggota lain mereview dan menyetujui sebelum merge.
5. Jangan commit config.properties atau folder target.

## Anggota dan kontribusi
| Nama | NPM | Kontribusi utama |
|---|---|---|
| Novia Fitri | 2410010284 | SQL, enum, model, service, unit test, JAR |
| Ricky Abdillah | 2410010448 | DAO reservasi dan pembayaran, kesiapan rilis |
| Ridho Kamaal | 2410010059 | Halaman laporan, README |
| Muhammad Diva Saputra | 2410010361 | Halaman reservasi, jendela utama, perakitan, dokumen |

## Deklarasi AI
Kami memakai Claude (Anthropic) untuk menyusun panduan langkah kerja, contoh kode transaksi, laporan, ekspor CSV, unit test, rencana uji kegunaan, login, konfigurasi JAR, dan draf README. Hasilnya kami periksa dengan unit test dan tes manual.