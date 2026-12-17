/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook.view;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;

/**
 *
 * @author medip
 */

/** Jendela utama dengan dua halaman master: Lapangan dan Pelanggan. */
public class JendelaUtama extends JFrame {

    private final PanelLapangan lapanganPanel = new PanelLapangan();
    private final PanelPelanggan pelangganPanel = new PanelPelanggan();

    public JendelaUtama(String judul) {
        super(judul);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTabbedPane tab = new JTabbedPane();
        tab.addTab("Data Lapangan", lapanganPanel);
        tab.addTab("Data Pelanggan", pelangganPanel);
        add(tab);

        setSize(950, 560);
        setLocationRelativeTo(null);
    }

    public PanelLapangan getLapanganPanel() {
        return lapanganPanel;
    }

    public PanelPelanggan getPelangganPanel() {
        return pelangganPanel;
    }
}