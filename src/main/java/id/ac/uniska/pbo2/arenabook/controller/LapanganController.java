/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook.controller;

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
        view.getTambahButton().addActionListener(e -> tambah());
        view.getUbahButton().addActionListener(e -> ubah());
        view.getHapusButton().addActionListener(e -> hapus());
        view.getCariButton().addActionListener(e -> muatData());
        view.getCariField().addActionListener(e -> muatData());
        muatData();
    }

    /** Mengambil data dari DAO lalu meminta view menampilkannya. */
    public void muatData() {
        String kata = view.getKataKunci();
        List<Lapangan> data = kata.isEmpty() ? dao.semua() : dao.cari(kata);
        view.tampilkanData(data);
    }

    private void tambah() {
        Lapangan isian = view.tampilkanDialog("Tambah Lapangan", null);
        if (isian == null) {
            return; // dibatalkan pengguna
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
        Lapangan isian = view.tampilkanDialog("Ubah Lapangan", lama);
        if (isian == null) {
            return;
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
