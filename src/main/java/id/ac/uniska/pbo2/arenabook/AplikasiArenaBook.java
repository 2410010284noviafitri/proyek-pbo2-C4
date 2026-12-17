/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.arenabook.controller.LapanganController;
import id.ac.uniska.pbo2.arenabook.controller.PelangganController;
import id.ac.uniska.pbo2.arenabook.dao.jdbc.LapanganDaoJdbc;
import id.ac.uniska.pbo2.arenabook.dao.jdbc.PelangganDaoJdbc;
import id.ac.uniska.pbo2.arenabook.view.JendelaUtama;
import javax.swing.SwingUtilities;

/**
 *
 * @author medip
 */
/** Titik awal aplikasi: merakit model, view, dan controller dengan DAO MySQL. */
public class AplikasiArenaBook {

    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> {
            JendelaUtama jendela = new JendelaUtama("ArenaBook: Data Master (MySQL)");
            new LapanganController(new LapanganDaoJdbc(), jendela.getLapanganPanel());
            new PelangganController(new PelangganDaoJdbc(), jendela.getPelangganPanel());
            jendela.setVisible(true);
        });
    }
}