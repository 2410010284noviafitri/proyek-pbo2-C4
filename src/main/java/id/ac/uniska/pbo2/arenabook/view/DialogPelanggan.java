package id.ac.uniska.pbo2.arenabook.view;

import com.formdev.flatlaf.FlatLaf;
import id.ac.uniska.pbo2.arenabook.model.Pelanggan;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Window;
import java.util.regex.Pattern;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/** Form tambah/ubah pelanggan. Mengembalikan null dari tampilkan() jika dibatalkan. */
public class DialogPelanggan extends JDialog {

    private static final Pattern POLA_EMAIL = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");
    private static final Pattern POLA_TELEPON = Pattern.compile("^[0-9]{10,15}$");

    private final int id;
    private Pelanggan hasil; // tetap null jika dibatalkan

    private final JTextField namaField = new JTextField(22);
    private final JTextField teleponField = new JTextField(22);
    private final JTextField emailField = new JTextField(22);
    private final JTextField alamatField = new JTextField(22);
    private final JLabel pesanLabel = new JLabel(" ");
    private final JButton batalButton = new JButton("Batal");
    private final JButton simpanButton = new JButton("Simpan");

    /** @param awal pelanggan yang diubah atau isian sebelumnya, null untuk form kosong */
    public DialogPelanggan(Window pemilik, String judul, Pelanggan awal) {
        super(pemilik, judul, ModalityType.APPLICATION_MODAL);
        id = awal == null ? 0 : awal.id();
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        if (awal != null) {
            namaField.setText(awal.nama());
            teleponField.setText(awal.noTelepon());
            emailField.setText(awal.email());
            alamatField.setText(awal.alamat());
        }

        namaField.putClientProperty("JTextField.placeholderText", "Contoh: Budi Santoso");
        teleponField.putClientProperty("JTextField.placeholderText", "Contoh: 081234567890");
        emailField.putClientProperty("JTextField.placeholderText", "Boleh dikosongkan");
        alamatField.putClientProperty("JTextField.placeholderText", "Boleh dikosongkan");

        JPanel isian = new JPanel(new GridLayout(0, 2, 8, 8));
        isian.add(new JLabel("Nama"));
        isian.add(namaField);
        isian.add(new JLabel("No. Telepon"));
        isian.add(teleponField);
        isian.add(new JLabel("Email"));
        isian.add(emailField);
        isian.add(new JLabel("Alamat"));
        isian.add(alamatField);

        pesanLabel.putClientProperty("FlatLaf.styleClass", "small");
        pesanLabel.setForeground(FlatLaf.isLafDark()
                ? new Color(0xFF8A80) : new Color(0xC62828));

        JPanel tombolPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        tombolPanel.add(batalButton);
        tombolPanel.add(simpanButton);

        JPanel bawahPanel = new JPanel(new BorderLayout());
        bawahPanel.add(pesanLabel, BorderLayout.NORTH);
        bawahPanel.add(tombolPanel, BorderLayout.SOUTH);

        JPanel isi = new JPanel(new BorderLayout(0, 10));
        isi.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        isi.add(isian, BorderLayout.CENTER);
        isi.add(bawahPanel, BorderLayout.SOUTH);

        setContentPane(isi);

        batalButton.addActionListener(e -> dispose());
        simpanButton.addActionListener(e -> simpan());
        getRootPane().setDefaultButton(simpanButton);

        pack();
        setLocationRelativeTo(pemilik);
    }

    private void simpan() {
        String nama = namaField.getText().trim();
        if (nama.isEmpty()) {
            tandai(namaField, "Nama pelanggan wajib diisi");
            return;
        }
        if (nama.length() > 100) {
            tandai(namaField, "Nama paling banyak 100 huruf");
            return;
        }

        String telepon = teleponField.getText().trim().replaceAll("[\\s-]", "");
        if (!POLA_TELEPON.matcher(telepon).matches()) {
            tandai(teleponField, "No. telepon wajib angka saja, 10 sampai 15 digit");
            return;
        }

        String email = emailField.getText().trim();
        if (!email.isEmpty() && !POLA_EMAIL.matcher(email).matches()) {
            tandai(emailField, "Format email salah. Contoh: nama@example.com");
            return;
        }
        if (email.length() > 100) {
            tandai(emailField, "Email paling banyak 100 huruf");
            return;
        }

        String alamat = alamatField.getText().trim();
        if (alamat.length() > 255) {
            tandai(alamatField, "Alamat paling banyak 255 huruf");
            return;
        }

        hasil = new Pelanggan(id, nama, telepon, email, alamat);
        dispose();
    }

    private void tandai(JTextField field, String pesan) {
        pesanLabel.setText(pesan);
        field.requestFocusInWindow();
    }

    /** Menampilkan dialog dan menunggu sampai ditutup. */
    public Pelanggan tampilkan() {
        setVisible(true);
        return hasil;
    }
}