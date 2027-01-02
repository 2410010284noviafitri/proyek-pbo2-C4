/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook.view;

/**
 *
 * @author user
 */
public class JendelaUtama extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(JendelaUtama.class.getName());

    private final PanelLapangan lapanganPanel = new PanelLapangan();
    private final PanelPelanggan pelangganPanel = new PanelPelanggan();
    private final PanelReservasi reservasiPanel = new PanelReservasi();
    private final PanelLaporan laporanPanel = new PanelLaporan();
    private Runnable saatReservasi = () -> { };
    private Runnable saatLaporan = () -> { };

    /**
     * Creates new form JendelaUtama
     */
    public JendelaUtama(String judul) {
        initComponents();
        setTitle(judul);
        tab.addTab("Data Lapangan", lapanganPanel);
        tab.addTab("Data Pelanggan", pelangganPanel);
        tab.addTab("Reservasi", reservasiPanel);
        tab.addTab("Laporan", laporanPanel);
        tab.addChangeListener(e -> {
            if (tab.getSelectedComponent() == reservasiPanel) {
                saatReservasi.run();
            } else if (tab.getSelectedComponent() == laporanPanel) {
                saatLaporan.run();
            }
        });
        setSize(1000, 650);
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

    public void saatTabDibuka(Runnable reservasi, Runnable laporan) {
        saatReservasi = reservasi;
        saatLaporan = laporan;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tab = new javax.swing.JTabbedPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().add(tab, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTabbedPane tab;
    // End of variables declaration//GEN-END:variables
}
