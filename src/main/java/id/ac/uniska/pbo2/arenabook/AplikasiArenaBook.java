/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.arenabook.controller.LapanganController;
import id.ac.uniska.pbo2.arenabook.dao.LapanganDao;
import id.ac.uniska.pbo2.arenabook.dao.jdbc.LapanganDaoJdbc;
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
            LapanganDao dao = new LapanganDaoJdbc();

            JendelaLapangan jendela =
                    new JendelaLapangan("ArenaBook: Data Lapangan");

            new LapanganController(dao, jendela.getLapanganPanel());

            jendela.setVisible(true);
        });
    }
}