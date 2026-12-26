package id.ac.uniska.pbo2.arenabook.view;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;

/** Jendela utama dengan empat halaman: Lapangan, Pelanggan, Reservasi, dan Laporan. */
public class JendelaUtama extends JFrame {

    private final PanelLapangan lapanganPanel = new PanelLapangan();
    private final PanelPelanggan pelangganPanel = new PanelPelanggan();
    private final PanelReservasi reservasiPanel = new PanelReservasi();
    private final PanelLaporan laporanPanel = new PanelLaporan();

    private Runnable saatReservasi = () -> { };
    private Runnable saatLaporan = () -> { };

    public JendelaUtama(String judul) {
        super(judul);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTabbedPane tab = new JTabbedPane();
        tab.addTab("Data Lapangan", lapanganPanel);
        tab.addTab("Data Pelanggan", pelangganPanel);
        tab.addTab("Reservasi", reservasiPanel);
        tab.addTab("Laporan", laporanPanel);
        // Data Reservasi dan Laporan dimuat ulang setiap tabnya dibuka
        tab.addChangeListener(e -> {
            if (tab.getSelectedComponent() == reservasiPanel) {
                saatReservasi.run();
            } else if (tab.getSelectedComponent() == laporanPanel) {
                saatLaporan.run();
            }
        });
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

    public PanelReservasi getReservasiPanel() {
        return reservasiPanel;
    }

    public PanelLaporan getLaporanPanel() {
        return laporanPanel;
    }

    /** Dipanggil dari AplikasiArenaBook untuk menentukan aksi saat tab dibuka. */
    public void saatTabDibuka(Runnable reservasi, Runnable laporan) {
        saatReservasi = reservasi;
        saatLaporan = laporan;
    }
}