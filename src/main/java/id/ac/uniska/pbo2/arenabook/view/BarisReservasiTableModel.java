package id.ac.uniska.pbo2.arenabook.view;

import id.ac.uniska.pbo2.arenabook.model.BarisReservasi;
import id.ac.uniska.pbo2.arenabook.util.Format;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class BarisReservasiTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {
        "Kode", "Pelanggan", "Telepon", "Lapangan", "Tanggal", "Jam", "Status", "Biaya"
    };
    private List<BarisReservasi> data = List.of();

    public void setData(List<BarisReservasi> baru) {
        data = List.copyOf(baru);
        fireTableDataChanged();
    }

    public BarisReservasi get(int baris) {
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
    public String getColumnName(int k) {
        return KOLOM[k];
    }

    @Override
    public Class<?> getColumnClass(int k) {
        return k == 7 ? Long.class : Object.class;
    }

    @Override
    public Object getValueAt(int b, int k) {
        BarisReservasi r = data.get(b);
        return switch (k) {
            case 0 -> r.kode();
            case 1 -> r.namaPelanggan();
            case 2 -> r.noTelepon();
            case 3 -> r.namaLapangan();
            case 4 -> Format.tanggal(r.tanggal());
            case 5 -> Format.jam(r.jamMulai()) + "-" + Format.jam(r.jamSelesai());
            case 6 -> r.status();
            default -> Math.round(r.biaya());
        };
    }
}