/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook.view;

import id.ac.uniska.pbo2.arenabook.model.Lapangan;
import java.util.List;
import java.util.Locale;
import javax.swing.table.AbstractTableModel;

/** Menampilkan daftar Lapangan di JTable. Seluruh data diganti setiap kali dimuat ulang. */
public class LapanganTableModel extends AbstractTableModel {
    private static final String[] KOLOM = {"Nama", "Jenis Olahraga", "Tarif per Jam", "Status"};
    private List<Lapangan> data = List.of();

    public void setData(List<Lapangan> dataBaru) {
        data = List.copyOf(dataBaru);
        fireTableDataChanged();
    }

    public Lapangan get(int baris) {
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
        Lapangan l = data.get(baris);
        return switch (kolom) {
            case 0 -> l.nama();
            case 1 -> l.jenisOlahraga();
            case 2 -> String.format(Locale.forLanguageTag("id-ID"), "Rp %,.0f", l.tarifPerJam());
            default -> l.aktif() ? "Aktif" : "Nonaktif";
        };
    }
}
