/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook.view;

import id.ac.uniska.pbo2.arenabook.model.Pelanggan;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author medip
 */

/** Menampilkan daftar Pelanggan di JTable. Seluruh data diganti setiap kali dimuat ulang. */
public class PelangganTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {"Nama", "No. Telepon", "Email", "Alamat"};

    private List<Pelanggan> data = List.of();

    public void setData(List<Pelanggan> dataBaru) {
        data = List.copyOf(dataBaru);
        fireTableDataChanged();
    }

    public Pelanggan get(int baris) {
        return data.get(baris);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return KOLOM.length;
    }

    @Override
    public String getColumnName(int kolom) {
        return KOLOM[kolom];
    }

    @Override
    public Object getValueAt(int baris, int kolom) {
        Pelanggan p = data.get(baris);
        return switch (kolom) {
            case 0 -> p.nama();
            case 1 -> p.noTelepon();
            case 2 -> p.email();
            default -> p.alamat();
        };
    }
}
