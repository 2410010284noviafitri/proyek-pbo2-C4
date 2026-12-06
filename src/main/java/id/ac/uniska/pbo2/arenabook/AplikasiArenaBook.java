/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.arenabook.controller.LapanganController;
import id.ac.uniska.pbo2.arenabook.dao.LapanganDao;
import id.ac.uniska.pbo2.arenabook.dao.memori.LapanganDaoMemori;
import id.ac.uniska.pbo2.arenabook.model.Lapangan;
import id.ac.uniska.pbo2.arenabook.view.JendelaLapangan;
import javax.swing.SwingUtilities;

/**
 *
 * @author medip
 */
/** Titik awal aplikasi: merakit model, view, dan controller. */
public class AplikasiArenaBook {

    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> {
            LapanganDao dao = new LapanganDaoMemori();
            isiDataContoh(dao);
            JendelaLapangan jendela = new JendelaLapangan("ArenaBook: Data Lapangan");
            new LapanganController(dao, jendela.getLapanganPanel());
            jendela.setVisible(true);
        });
    }

    /** Data contoh agar tabel tidak kosong saat pertama dibuka. */
    private static void isiDataContoh(LapanganDao dao) {
        dao.tambah(new Lapangan(0, "Futsal A", "Futsal", 150000, true));
        dao.tambah(new Lapangan(0, "Futsal B", "Futsal", 120000, true));
        dao.tambah(new Lapangan(0, "Badminton 1", "Badminton", 50000, true));
        dao.tambah(new Lapangan(0, "Badminton 2", "Badminton", 50000, false));
        dao.tambah(new Lapangan(0, "Basket Outdoor", "Basket", 80000, true));
    }
}

