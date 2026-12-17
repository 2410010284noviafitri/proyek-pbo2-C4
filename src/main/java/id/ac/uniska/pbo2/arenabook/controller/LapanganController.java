package id.ac.uniska.pbo2.arenabook.controller;

import id.ac.uniska.pbo2.arenabook.dao.DataAksesException;
import id.ac.uniska.pbo2.arenabook.dao.LapanganDao;
import id.ac.uniska.pbo2.arenabook.model.Lapangan;
import id.ac.uniska.pbo2.arenabook.view.PanelLapangan;
import java.util.List;

/**
 * Menghubungkan PanelLapangan (view) dengan LapanganDao (model).
 * View tidak tahu cara data disimpan, dan DAO tidak tahu data ditampilkan di mana.
 */
public class LapanganController {

    private final LapanganDao dao;
    private final PanelLapangan view;

    public LapanganController(LapanganDao dao, PanelLapangan view) {
        this.dao = dao;
        this.view = view;
        view.getTambahButton().addActionListener(e -> jalankan(this::tambah));
        view.getUbahButton().addActionListener(e -> jalankan(this::ubah));
        view.getHapusButton().addActionListener(e -> jalankan(this::hapus));
        view.getCariButton().addActionListener(e -> jalankan(this::muatData));
        view.getCariField().addActionListener(e -> jalankan(this::muatData));
        jalankan(this::muatData);
    }

    /** Menjalankan aksi dan mengubah kegagalan database menjadi pesan untuk pengguna. */
    private void jalankan(Runnable aksi) {
        try {
            aksi.run();
        } catch (DataAksesException e) {
            String detail = e.getCause() == null ? "" : "\n\nDetail: " + e.getCause().getMessage();
            view.tampilkanKesalahan(e.getMessage() + detail);
        }
    }

    /** Mengambil data dari DAO lalu meminta view menampilkannya. */
   public void muatData() {
    String kata = view.getKataKunci();
    List<Lapangan> data = kata.isEmpty() ? dao.semua() : dao.cari(kata);
    view.tampilkanData(data);
}

    private void tambah() {
        Lapangan isian = null;
        while (true) {
            isian = view.tampilkanDialog("Tambah Lapangan", isian);
            if (isian == null) {
                return; // dibatalkan pengguna
            }
            if (dao.cariNama(isian.nama()) == null) {
                break;
            }
            view.tampilkanKesalahan("Nama lapangan \"" + isian.nama() + "\" sudah dipakai.");
        }
        dao.tambah(isian);
        muatData();
        view.tampilkanInfo("Lapangan \"" + isian.nama() + "\" berhasil ditambahkan.");
    }

    private void ubah() {
        Lapangan lama = view.getLapanganTerpilih();
        if (lama == null) {
            return;
        }
        Lapangan isian = lama;
        while (true) {
            isian = view.tampilkanDialog("Ubah Lapangan", isian);
            if (isian == null) {
                return;
            }
            Lapangan pemilikNama = dao.cariNama(isian.nama());
            if (pemilikNama == null || pemilikNama.id() == lama.id()) {
                break;
            }
            view.tampilkanKesalahan("Nama lapangan \"" + isian.nama() + "\" sudah dipakai.");
        }
        dao.ubah(isian);
        muatData();
        view.tampilkanInfo("Lapangan \"" + isian.nama() + "\" berhasil diubah.");
    }

    private void hapus() {
        Lapangan lapangan = view.getLapanganTerpilih();
        if (lapangan == null) {
            return;
        }
        if (view.konfirmasi("Hapus lapangan \"" + lapangan.nama() + "\"?")) {
            dao.hapus(lapangan.id());
            muatData();
            view.tampilkanInfo("Lapangan \"" + lapangan.nama() + "\" berhasil dihapus.");
        }
    }
}
