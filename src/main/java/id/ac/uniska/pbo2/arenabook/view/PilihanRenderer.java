/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook.view;

import id.ac.uniska.pbo2.arenabook.model.Lapangan;
import id.ac.uniska.pbo2.arenabook.model.Pelanggan;
import id.ac.uniska.pbo2.arenabook.util.Format;
import java.awt.Component;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;

/**
 *
 * @author medip
 */
public class PilihanRenderer extends DefaultListCellRenderer {
    @Override
    public Component getListCellRendererComponent(JList<?> list, Object nilai, int indeks,
            boolean dipilih, boolean fokus) {
        super.getListCellRendererComponent(list, nilai, indeks, dipilih, fokus);
        if (nilai instanceof Pelanggan p) {
            setText(p.nama() + " (" + p.noTelepon() + ")");
        } else if (nilai instanceof Lapangan l) {
            setText(l.nama() + " - " + Format.rupiah(l.tarifPerJam()) + "/jam");
        }
        return this;
    }
}
