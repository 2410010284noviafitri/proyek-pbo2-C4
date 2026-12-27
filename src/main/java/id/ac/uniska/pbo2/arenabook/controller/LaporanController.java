package id.ac.uniska.pbo2.arenabook.controller;

import id.ac.uniska.pbo2.arenabook.dao.DataAksesException;
import id.ac.uniska.pbo2.arenabook.dao.LaporanDao;
import id.ac.uniska.pbo2.arenabook.model.BarisReservasi;
import id.ac.uniska.pbo2.arenabook.model.StatusReservasi;
import id.ac.uniska.pbo2.arenabook.util.EksporCsv;
import id.ac.uniska.pbo2.arenabook.util.Format;
import id.ac.uniska.pbo2.arenabook.view.PanelLaporan;
import java.awt.print.PrinterException;
import java.io.IOException;
import java.text.MessageFormat;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.JTable;

public class LaporanController {

    private final LaporanDao dao;
    private final PanelLaporan view;

    public LaporanController(LaporanDao dao, PanelLaporan view) {
        this.dao = dao;
        this.view = view;
        LocalDate kini = LocalDate.now();
        view.setRentang(
                Format.tanggal(kini.withDayOfMonth(1)),
                Format.tanggal(kini.withDayOfMonth(kini.lengthOfMonth()))
        );
        view.getTampilkanButton().addActionListener(e -> segarkan());
        view.getEksporButton().addActionListener(e -> ekspor());
        view.getCetakButton().addActionListener(e -> cetak());
    }

    public void segarkan() {
        try {
            LocalDate dari = Format.parseTanggal(view.getDari());
            LocalDate sampai = Format.parseTanggal(view.getSampai());
            if (dari.isAfter(sampai)) {
                view.pesan("Tanggal awal tidak boleh setelah tanggal akhir.");
                return;
            }
            List<BarisReservasi> daftar = dao.reservasi(dari, sampai, view.getStatus());
            double lunas = daftar.stream()
                    .filter(r -> r.status() == StatusReservasi.DIKONFIRMASI)
                    .mapToDouble(BarisReservasi::biaya)
                    .sum();
            view.tampilkan(
                    daftar,
                    dao.rekapLapangan(dari, sampai, view.getStatus()),
                    daftar.size() + " reservasi, terkonfirmasi " + Format.rupiah(lunas)
            );
        } catch (DateTimeParseException e) {
            view.pesan("Tanggal harus berformat dd/mm/yyyy, contoh 01/12/2026.");
        } catch (DataAksesException e) {
            view.pesan(e.getMessage());
        }
    }

    private void ekspor() {
        var file = view.pilihFile(view.getJudulAktif().toLowerCase().replace(' ', '_') + ".csv");
        if (file == null) {
            return;
        }
        try {
            EksporCsv.tulis(view.getTabelAktif().getModel(), file);
            view.pesan("Laporan disimpan ke " + file.getFileName());
        } catch (IOException e) {
            view.pesan("Laporan gagal disimpan: " + e.getMessage());
        }
    }

    private void cetak() {
        try {
            view.getTabelAktif().print(
                    JTable.PrintMode.FIT_WIDTH,
                    new MessageFormat("ArenaBook, " + view.getJudulAktif()),
                    new MessageFormat("Halaman {0}")
            );
        } catch (PrinterException e) {
            view.pesan("Laporan gagal dicetak: " + e.getMessage());
        }
    }
}