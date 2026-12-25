package id.ac.uniska.pbo2.arenabook.view;

import id.ac.uniska.pbo2.arenabook.model.RekapLapangan;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class RekapLapanganTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {
        "Lapangan", "Jenis", "Jumlah", "Total Jam", "Pendapatan"
    };
    private List<RekapLapangan> data = List.of();

    public void setData(List<RekapLapangan> baru) {
        data = List.copyOf(baru);
        fireTableDataChanged();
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
    public String getColumnName(int k) {
        return KOLOM[k];
    }

    @Override
    public Class<?> getColumnClass(int k) {
        return k == 4 ? Long.class : Object.class;
    }

    @Override
    public Object getValueAt(int b, int k) {
        RekapLapangan r = data.get(b);
        return switch (k) {
            case 0 -> r.nama();
            case 1 -> r.jenis();
            case 2 -> r.jumlah();
            case 3 -> r.totalJam();
            default -> Math.round(r.pendapatan());
        };
    }
}