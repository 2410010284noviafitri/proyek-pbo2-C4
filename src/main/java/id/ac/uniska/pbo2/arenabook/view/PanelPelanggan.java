/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook.view;

import id.ac.uniska.pbo2.arenabook.model.Pelanggan;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;

/**
 *
 * @author medip
 */

/** Halaman data pelanggan. View hanya menyusun tampilan dan tidak memanggil DAO. */
public class PanelPelanggan extends JPanel {

    private final PelangganTableModel model = new PelangganTableModel();
    private final JTable tabel = new JTable(model);
    private final JScrollPane tabelScroll = new JScrollPane(tabel);
    private final JButton tambahButton = new JButton("Tambah");
    private final JButton ubahButton = new JButton("Ubah");
    private final JButton hapusButton = new JButton("Hapus");
    private final JButton cariButton = new JButton("Cari");
    private final JTextField cariField = new JTextField(18);
    private final JLabel statusLabel = new JLabel(" ");

    public PanelPelanggan() {
        setLayout(new BorderLayout(0, 8));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel tombolPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        tombolPanel.add(tambahButton);
        tombolPanel.add(ubahButton);
        tombolPanel.add(hapusButton);

        JPanel cariPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        cariPanel.add(cariField);
        cariPanel.add(cariButton);

        JPanel atasPanel = new JPanel(new BorderLayout());
        atasPanel.add(tombolPanel, BorderLayout.WEST);
        atasPanel.add(cariPanel, BorderLayout.EAST);

        add(atasPanel, BorderLayout.NORTH);
        add(tabelScroll, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);

        cariField.putClientProperty("JTextField.placeholderText", "Nama, telepon, atau email");
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.getColumnModel().getColumn(0).setPreferredWidth(180);
        tabel.getColumnModel().getColumn(3).setPreferredWidth(260);

        // Tombol Ubah dan Hapus hanya aktif jika ada baris yang dipilih
        tabel.getSelectionModel().addListSelectionListener(e -> perbaruiTombol());

        // Klik dua kali pada baris sama dengan menekan tombol Ubah
        tabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && tabel.getSelectedRow() >= 0) {
                    ubahButton.doClick();
                }
            }
        });
        perbaruiTombol();
    }

    // Listener tombol dipasang oleh controller melalui getter berikut
    public JButton getTambahButton() { return tambahButton; }
    public JButton getUbahButton() { return ubahButton; }
    public JButton getHapusButton() { return hapusButton; }
    public JButton getCariButton() { return cariButton; }
    public JTextField getCariField() { return cariField; }

    public String getKataKunci() {
        return cariField.getText().trim();
    }

    public void tampilkanData(List<Pelanggan> data) {
        model.setData(data);
        statusLabel.setText("Menampilkan " + data.size() + " pelanggan");
        perbaruiTombol();
    }

    /** Pelanggan pada baris yang dipilih, atau null jika belum ada yang dipilih. */
    public Pelanggan getPelangganTerpilih() {
        int baris = tabel.getSelectedRow();
        return baris < 0 ? null : model.get(tabel.convertRowIndexToModel(baris));
    }

    /** Membuka form pelanggan. Mengembalikan null jika pengguna membatalkan. */
    public Pelanggan tampilkanDialog(String judul, Pelanggan awal) {
        return new DialogPelanggan(SwingUtilities.getWindowAncestor(this), judul, awal).tampilkan();
    }

    public void tampilkanInfo(String pesan) {
        statusLabel.setText(pesan);
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Tidak Dapat Diproses",
                JOptionPane.ERROR_MESSAGE);
    }

    public boolean konfirmasi(String pertanyaan) {
        return JOptionPane.showConfirmDialog(this, pertanyaan, "Konfirmasi",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE) == JOptionPane.YES_OPTION;
    }

    private void perbaruiTombol() {
        boolean adaPilihan = tabel.getSelectedRow() >= 0;
        ubahButton.setEnabled(adaPilihan);
        hapusButton.setEnabled(adaPilihan);
    }
}