-- ArenaBook (Kelompok C4) - Skrip database Checkpoint 3
CREATE DATABASE IF NOT EXISTS arenabook
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE arenabook;

DROP TABLE IF EXISTS pembayaran;
DROP TABLE IF EXISTS reservasi;
DROP TABLE IF EXISTS pelanggan;
DROP TABLE IF EXISTS lapangan;
DROP TABLE IF EXISTS pengguna;

CREATE TABLE pengguna (
  id BIGINT NOT NULL AUTO_INCREMENT,
  username VARCHAR(50) NOT NULL,
  password_hash VARCHAR(255) NOT NULL,
  peran VARCHAR(20) NOT NULL,
  percobaan_gagal INT NOT NULL DEFAULT 0,
  terkunci_sampai DATETIME NULL,
  PRIMARY KEY (id),
  UNIQUE (username),
  CHECK (peran IN ('ADMIN', 'PELANGGAN', 'PETUGAS', 'KEPALA'))
) ENGINE=InnoDB;

CREATE TABLE lapangan (
  id BIGINT NOT NULL AUTO_INCREMENT,
  nama VARCHAR(100) NOT NULL,
  jenis_olahraga VARCHAR(50) NOT NULL,
  tarif_per_jam DECIMAL(12,2) NOT NULL,
  aktif BOOLEAN NOT NULL DEFAULT TRUE,
  PRIMARY KEY (id),
  UNIQUE (nama),
  CHECK (tarif_per_jam >= 0)
) ENGINE=InnoDB;

CREATE TABLE pelanggan (
  id BIGINT NOT NULL AUTO_INCREMENT,
  pengguna_id BIGINT NULL,
  nama VARCHAR(100) NOT NULL,
  no_telepon VARCHAR(20),
  email VARCHAR(100),
  alamat VARCHAR(255),
  PRIMARY KEY (id),
  UNIQUE (pengguna_id),
  UNIQUE (no_telepon),
  FOREIGN KEY (pengguna_id) REFERENCES pengguna(id)
) ENGINE=InnoDB;

CREATE TABLE reservasi (
  id BIGINT NOT NULL AUTO_INCREMENT,
  kode VARCHAR(30) NOT NULL,
  pelanggan_id BIGINT NOT NULL,
  lapangan_id BIGINT NOT NULL,
  tanggal DATE NOT NULL,
  jam_mulai TIME NOT NULL,
  jam_selesai TIME NOT NULL,
  status VARCHAR(30) NOT NULL,
  biaya DECIMAL(12,2) NOT NULL,
  dibuat_pada DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE (kode),
  FOREIGN KEY (pelanggan_id) REFERENCES pelanggan(id),
  FOREIGN KEY (lapangan_id) REFERENCES lapangan(id),
  CHECK (jam_selesai > jam_mulai),
  CHECK (biaya >= 0)
) ENGINE=InnoDB;

CREATE TABLE pembayaran (
  id BIGINT NOT NULL AUTO_INCREMENT,
  reservasi_id BIGINT NOT NULL,
  admin_id BIGINT NULL,
  bukti_pembayaran VARCHAR(255),
  jumlah DECIMAL(12,2) NOT NULL,
  status VARCHAR(30) NOT NULL,
  alasan_penolakan TEXT NULL,
  tanggal_pembayaran DATETIME NOT NULL,
  tanggal_konfirmasi DATETIME NULL,
  PRIMARY KEY (id),
  UNIQUE (reservasi_id),
  FOREIGN KEY (reservasi_id) REFERENCES reservasi(id),
  FOREIGN KEY (admin_id) REFERENCES pengguna(id)
) ENGINE=InnoDB;

-- Data contoh tabel master Lapangan (5 baris)
INSERT INTO lapangan (nama, jenis_olahraga, tarif_per_jam, aktif) VALUES
('Futsal A', 'Futsal', 150000, TRUE),
('Futsal B', 'Futsal', 120000, TRUE),
('Badminton 1', 'Badminton', 50000, TRUE),
('Badminton 2', 'Badminton', 50000, FALSE),
('Basket Outdoor', 'Basket', 80000, TRUE);

-- Data contoh tabel master Pelanggan (5 baris)
INSERT INTO pelanggan (nama, no_telepon, email, alamat) VALUES
('Budi Santoso', '081200000001', 'budi@example.com', 'Jl. A. Yani Km 5, Banjarmasin'),
('Siti Rahmawati', '081200000002', 'siti@example.com', 'Jl. Veteran No. 10, Banjarmasin'),
('Andi Pratama', '081200000003', 'andi@example.com', 'Jl. Sultan Adam No. 7, Banjarmasin'),
('Rina Wulandari', '081200000004', 'rina@example.com', 'Jl. Kayu Tangi, Banjarmasin'),
('Dedi Kurniawan', '081200000005', 'dedi@example.com', 'Jl. Pangeran Antasari, Banjarmasin');

-- Data contoh reservasi dan pembayaran (CP4)
INSERT INTO reservasi (kode, pelanggan_id, lapangan_id, tanggal, jam_mulai, jam_selesai, status, biaya) VALUES
('RSV-0001', 1, 1, '2026-12-20', '19:00:00', '21:00:00', 'DIKONFIRMASI', 300000),
('RSV-0002', 2, 3, CURDATE() + INTERVAL 7 DAY, '10:00:00', '11:00:00', 'MENUNGGU_PEMBAYARAN', 50000),
('RSV-0003', 3, 2, CURDATE() + INTERVAL 8 DAY, '16:00:00', '18:00:00', 'MENUNGGU_KONFIRMASI', 240000);

INSERT INTO pembayaran (reservasi_id, bukti_pembayaran, jumlah, status, tanggal_pembayaran, tanggal_konfirmasi)
VALUES
(1, 'bukti-budi.jpg', 300000, 'DIKONFIRMASI', '2026-12-18 10:00:00', '2026-12-18 10:15:00'),
(3, 'bukti-andi.jpg', 240000, 'MENUNGGU_KONFIRMASI', NOW(), NULL);

-- Akun login: admin123 dan petugas123
INSERT INTO pengguna (username, password_hash, peran, percobaan_gagal) VALUES
('admin', '120000:foZ+GkrQjB+qXpHsj+jI+Q==:oXliBbzEGw5E8057uo3MnpTWzpasxjWqi6o5+EMVur8=', 'ADMIN', 0),
('petugas', '120000:lT7R4qqw8i4aG76t5iyMqw==:hBtBeQDGUvILT+iXubH79OW4XXYaeZcPwL/FqiTpCDg=', 'PETUGAS', 0);

UPDATE pengguna SET password_hash = '120000:foZ+GkrQjB+qXpHsj+jI+Q==:oXliBbzEGw5E8057uo3MnpTWzpasxjWqi6o5+EMVur8=',
    peran = 'ADMIN', percobaan_gagal = 0, terkunci_sampai = NULL
WHERE username = 'admin';