/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook.view;

import id.ac.uniska.pbo2.arenabook.model.Lapangan;
import java.util.List;
import java.util.Locale;
import javax.swing.table.AbstractTableModel;


/**
 *
 * @author Ricky Abdillah
 */
public class LapanganTableModel extends AbstractTableModel {
  
        private final String[] kolom = {
        "Nama",
        "Jenis Olahraga",
        "Tarif per Jam",
        "Status"
    };

    private List<Lapangan> data = List.of();

    public void setData(List<Lapangan> data) {
        this.data = List.copyOf(data);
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
        return kolom.length;
    }

    @Override
    public String getColumnName(int kolom) {
        return this.kolom[kolom];
    }

    @Override
    public Object getValueAt(int baris, int kolom) {
        Lapangan lapangan = data.get(baris);

        return switch (kolom) {
            case 0 -> lapangan.nama();
            case 1 -> lapangan.jenisOlahraga();
            case 2 -> String.format(
                    Locale.forLanguageTag("id-ID"),
                    "Rp %,.0f",
                    lapangan.tarifPerJam()
            );
            case 3 -> lapangan.aktif() ? "Aktif" : "Tidak Aktif";
            default -> null;
        };
    }    
}
