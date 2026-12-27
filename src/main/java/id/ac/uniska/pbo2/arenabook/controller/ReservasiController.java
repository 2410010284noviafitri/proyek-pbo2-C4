/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook.controller;

import id.ac.uniska.pbo2.arenabook.dao.DataAksesException;
import id.ac.uniska.pbo2.arenabook.dao.LapanganDao;
import id.ac.uniska.pbo2.arenabook.dao.LaporanDao;
import id.ac.uniska.pbo2.arenabook.dao.PelangganDao;
import id.ac.uniska.pbo2.arenabook.model.BarisReservasi;
import id.ac.uniska.pbo2.arenabook.model.Lapangan;
import id.ac.uniska.pbo2.arenabook.model.Pelanggan;
import id.ac.uniska.pbo2.arenabook.model.Reservasi;
import id.ac.uniska.pbo2.arenabook.service.AturanReservasiException;
import id.ac.uniska.pbo2.arenabook.service.ReservasiService;
import id.ac.uniska.pbo2.arenabook.util.Format;
import id.ac.uniska.pbo2.arenabook.view.PanelReservasi;
import java.time.format.DateTimeParseException;

/**
 *
 * @author medip
 */
public class ReservasiController {

    private final ReservasiService service;
    private final PelangganDao pelangganDao;
    private final LapanganDao lapanganDao;
    private final LaporanDao laporanDao;
    private final PanelReservasi view;

    public ReservasiController(ReservasiService service, PelangganDao pelangganDao,
            LapanganDao lapanganDao, LaporanDao laporanDao, PanelReservasi view) {
        this.service = service;
        this.pelangganDao = pelangganDao;
        this.lapanganDao = lapanganDao;
        this.laporanDao = laporanDao;
        this.view = view;
        view.getPesanButton().addActionListener(e -> jalankan(this::pesan));
        view.getBayarButton().addActionListener(e -> jalankan(this::bayar));
        view.getKonfirmasiButton().addActionListener(e -> jalankan(this::konfirmasi));
        view.getTolakButton().addActionListener(e -> jalankan(this::tolak));
        view.getBatalButton().addActionListener(e -> jalankan(this::batalkan));
    }

    public void segarkan() { jalankan(this::muat); }

    private void jalankan(Runnable aksi) {
        try {
            aksi.run();
        } catch (AturanReservasiException | DataAksesException e) {
            view.peringatan(e.getMessage());
        }
    }

    private void muat() {
        view.tampilkan(pelangganDao.semua(), lapanganDao.semua(), laporanDao.berjalan());
    }

    private void pesan() {
        Pelanggan p = view.getPelanggan();
        Lapangan l = view.getLapangan();
        if (p == null || l == null) {
            view.peringatan("Pilih pelanggan dan lapangan dulu.");
            return;
        }
        try {
            Reservasi r = service.pesan(p.id(), l.id(), Format.parseTanggal(view.getTanggal()),
                    Format.parseJam(view.getMulai()), Format.parseJam(view.getSelesai()));
            muat();
            view.bersihkanForm();
            view.info(r.kode() + " dibuat. Biaya " + Format.rupiah(r.biaya()));
        } catch (DateTimeParseException e) {
            view.peringatan("Format: tanggal dd/mm/yyyy, jam HH:mm (contoh 19:00).");
        }
    }

    private void bayar() {
        BarisReservasi r = view.getTerpilih();
        if (r == null) return;
        String bukti = view.pilihBukti(r.kode());
        if (bukti == null) return;
        String jumlah = view.minta("Jumlah dibayar (angka saja), biaya " + Format.rupiah(r.biaya()));
        if (jumlah == null) return;
        try {
            service.catatPembayaran(r.id(), bukti, Double.parseDouble(jumlah.trim().replace(".", "")));
            muat();
            view.info("Pembayaran " + r.kode() + " dicatat, menunggu konfirmasi.");
        } catch (NumberFormatException e) {
            view.peringatan("Jumlah harus angka tanpa titik, contoh 150000.");
        }
    }

    private void konfirmasi() {
        BarisReservasi r = view.getTerpilih();
        if (r == null) return;
        if (view.konfirmasi("Konfirmasi pembayaran " + r.kode() + "?")) {
            service.konfirmasi(r.id());
            muat();
            view.info(r.kode() + " dikonfirmasi.");
        }
    }

    private void tolak() {
        BarisReservasi r = view.getTerpilih();
        if (r == null) return;
        String alasan = view.minta("Alasan penolakan " + r.kode() + ":");
        if (alasan != null) {
            service.tolak(r.id(), alasan);
            muat();
            view.info("Pembayaran " + r.kode() + " ditolak.");
        }
    }

    private void batalkan() {
        BarisReservasi r = view.getTerpilih();
        if (r == null) return;
        if (view.konfirmasi("Batalkan reservasi " + r.kode() + "?")) {
            service.batalkan(r.id());
            muat();
            view.info(r.kode() + " dibatalkan.");
        }
    }
}