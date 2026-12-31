package id.ac.uniska.pbo2.arenabook.service;

import id.ac.uniska.pbo2.arenabook.dao.LapanganDao;
import id.ac.uniska.pbo2.arenabook.dao.PelangganDao;
import id.ac.uniska.pbo2.arenabook.dao.ReservasiDao;
import id.ac.uniska.pbo2.arenabook.model.Lapangan;
import id.ac.uniska.pbo2.arenabook.model.Pembayaran;
import id.ac.uniska.pbo2.arenabook.model.Reservasi;
import id.ac.uniska.pbo2.arenabook.model.StatusPembayaran;
import id.ac.uniska.pbo2.arenabook.model.StatusReservasi;
import id.ac.uniska.pbo2.arenabook.util.Format;
import java.time.Clock;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class ReservasiService {
    private final LapanganDao lapanganDao;
    private final PelangganDao pelangganDao;
    private final ReservasiDao reservasiDao;
    private final Clock jam;

    public ReservasiService(LapanganDao lapanganDao, PelangganDao pelangganDao,
            ReservasiDao reservasiDao, Clock jam) {
        this.lapanganDao = lapanganDao;
        this.pelangganDao = pelangganDao;
        this.reservasiDao = reservasiDao;
        this.jam = jam;
    }

    public Reservasi pesan(int pelangganId, int lapanganId, LocalDate tanggal,
            LocalTime mulai, LocalTime selesai) {
        cek(pelangganDao.cariId(pelangganId) != null, "Pelanggan tidak ditemukan.");
        Lapangan lapangan = lapanganDao.cariId(lapanganId);
        cek(lapangan != null && lapangan.aktif(), "Lapangan tidak aktif atau tidak ditemukan.");
        cek(!LocalDateTime.of(tanggal, mulai).isBefore(LocalDateTime.now(jam)),
                "Waktu reservasi sudah lewat.");
        cek(selesai.isAfter(mulai), "Jam selesai harus setelah jam mulai.");
        long menit = Duration.between(mulai, selesai).toMinutes();
        cek(menit % 60 == 0, "Durasi sewa harus per jam penuh.");
        cek(!reservasiDao.bentrok(lapanganId, tanggal, mulai, selesai), "Jadwal bentrok.");
        return reservasiDao.tambah(new Reservasi(0, "", pelangganId, lapanganId, tanggal, mulai,
                selesai, StatusReservasi.MENUNGGU_PEMBAYARAN, lapangan.hitungBiaya(menit / 60)));
    }

    public void catatPembayaran(int reservasiId, String bukti, double jumlah) {
        Reservasi r = ambil(reservasiId, StatusReservasi.MENUNGGU_PEMBAYARAN);
        cek(bukti != null && !bukti.isBlank() && bukti.length() <= 255, "Bukti pembayaran wajib diisi.");
        cek(jumlah == r.biaya(), "Jumlah harus sama dengan biaya " + Format.rupiah(r.biaya()) + ".");
        reservasiDao.simpanPembayaran(new Pembayaran(reservasiId, bukti.trim(), jumlah,
                StatusPembayaran.MENUNGGU_KONFIRMASI, null, LocalDateTime.now(jam), null),
                StatusReservasi.MENUNGGU_KONFIRMASI);
    }

    public void konfirmasi(int reservasiId) {
        putuskan(reservasiId, StatusPembayaran.DIKONFIRMASI, null, StatusReservasi.DIKONFIRMASI);
    }

    public void tolak(int reservasiId, String alasan) {
        cek(alasan != null && !alasan.isBlank(), "Alasan penolakan wajib diisi.");
        putuskan(reservasiId, StatusPembayaran.DITOLAK, alasan.trim(),
                StatusReservasi.MENUNGGU_PEMBAYARAN);
    }

    public void batalkan(int reservasiId) {
        Reservasi r = reservasiDao.cariId(reservasiId);
        cek(r != null, "Reservasi tidak ditemukan.");
        cek(r.status() == StatusReservasi.MENUNGGU_PEMBAYARAN
                || r.status() == StatusReservasi.MENUNGGU_KONFIRMASI,
                "Reservasi ini tidak bisa dibatalkan.");
        cek(LocalDateTime.of(r.tanggal(), r.jamMulai()).isAfter(LocalDateTime.now(jam)),
                "Reservasi yang sudah dimulai tidak bisa dibatalkan.");
        reservasiDao.ubahStatus(reservasiId, StatusReservasi.DIBATALKAN);
    }

    private void putuskan(int id, StatusPembayaran hasil, String alasan, StatusReservasi statusBaru) {
        ambil(id, StatusReservasi.MENUNGGU_KONFIRMASI);
        Pembayaran p = reservasiDao.cariPembayaran(id);
        cek(p != null, "Data pembayaran tidak ditemukan.");
        reservasiDao.simpanPembayaran(new Pembayaran(id, p.bukti(), p.jumlah(), hasil, alasan,
                p.tanggalPembayaran(), LocalDateTime.now(jam)), statusBaru);
    }

    private Reservasi ambil(int id, StatusReservasi wajib) {
        Reservasi r = reservasiDao.cariId(id);
        cek(r != null, "Reservasi tidak ditemukan.");
        cek(r.status() == wajib, "Status reservasi harus " + wajib + ".");
        return r;
    }

    private static void cek(boolean syarat, String pesan) {
        if (!syarat) {
            throw new AturanReservasiException(pesan);
        }
    }
}
