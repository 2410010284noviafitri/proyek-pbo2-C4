/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook.view;

import id.ac.uniska.pbo2.arenabook.dao.DataAksesException;
import id.ac.uniska.pbo2.arenabook.model.Pengguna;
import id.ac.uniska.pbo2.arenabook.service.AuthService;
import id.ac.uniska.pbo2.arenabook.service.LoginException;
import java.util.Arrays;
import java.util.function.Consumer;
import javax.swing.JOptionPane;

/**
 *
 * @author user
 */
public class FormLogin extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormLogin.class.getName());

    private AuthService auth;
    private Consumer<Pengguna> saatBerhasil;

    public FormLogin(AuthService auth, Consumer<Pengguna> saatBerhasil) {
        initComponents();
        rapikan();
        this.auth = auth;
        this.saatBerhasil = saatBerhasil;
        getRootPane().setDefaultButton(masukButton);
        setSize(760, 460);
        setLocationRelativeTo(null);
                sandiField.setText("");
        lihatCheck.addActionListener(e ->
                sandiField.setEchoChar(lihatCheck.isSelected() ? (char) 0 : '\u2022'));
    }

    private void masuk() {
        char[] sandi = sandiField.getPassword();
        try {
            Pengguna pengguna = auth.login(usernameField.getText(), sandi);
            dispose();
            saatBerhasil.accept(pengguna);
        } catch (LoginException | DataAksesException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Gagal masuk",
                    JOptionPane.WARNING_MESSAGE);
            sandiField.setText("");
        } finally {
            Arrays.fill(sandi, '\0');
        }
    }
    
        private void rapikan() {
        java.awt.Color biru = new java.awt.Color(173, 216, 230);

        // panel kiri: tulisan pas di tengah
        javax.swing.JPanel kotak = new javax.swing.JPanel(new java.awt.GridLayout(2, 1, 0, 4));
        kotak.setBackground(biru);
        kotak.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 10, 8, 10));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setFont(jLabel1.getFont().deriveFont(java.awt.Font.BOLD, 22f));
        kotak.add(jLabel1);
        kotak.add(jLabel2);
        panelKiri.removeAll();
        panelKiri.setLayout(new java.awt.GridBagLayout());
        panelKiri.add(kotak);

        // panel kanan: rata kiri dan sama lebar
        selamatLabel.setFont(selamatLabel.getFont().deriveFont(java.awt.Font.BOLD, 22f));
        lihatCheck.setText("Tampilkan Kata Sandi");
        panelKanan.removeAll();
        panelKanan.setLayout(new java.awt.GridBagLayout());
        java.awt.GridBagConstraints c = new java.awt.GridBagConstraints();
        c.gridx = 0;
        c.weightx = 1;
        c.fill = java.awt.GridBagConstraints.HORIZONTAL;

        javax.swing.JComponent[] isi = {selamatLabel, usernameLabel, usernameField,
            kataSandiLabel, sandiField, lihatCheck, masukButton};
        for (javax.swing.JComponent k : isi) {
            boolean besar = k == usernameField || k == sandiField || k == masukButton;
            int atas = k == usernameLabel || k == masukButton ? 20 : 6;
            c.ipady = besar ? 14 : 0;
            c.insets = new java.awt.Insets(atas, 48, 4, 48);
            panelKanan.add(k, c);
        }
    }
        
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelKiri = new PanelGaris();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        panelKanan = new javax.swing.JPanel();
        selamatLabel = new javax.swing.JLabel();
        usernameLabel = new javax.swing.JLabel();
        usernameField = new javax.swing.JTextField();
        kataSandiLabel = new javax.swing.JLabel();
        sandiField = new javax.swing.JPasswordField();
        lihatCheck = new javax.swing.JCheckBox();
        masukButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("ArenaBook: Login");

        panelKiri.setBackground(new java.awt.Color(173, 216, 230));
        panelKiri.setPreferredSize(new java.awt.Dimension(300, 460));

        jLabel1.setForeground(new java.awt.Color(13, 59, 102));
        jLabel1.setText("ArenaBook");

        jLabel2.setForeground(new java.awt.Color(13, 59, 102));
        jLabel2.setText("Reservasi Lapangan Olahraga");

        javax.swing.GroupLayout panelKiriLayout = new javax.swing.GroupLayout(panelKiri);
        panelKiri.setLayout(panelKiriLayout);
        panelKiriLayout.setHorizontalGroup(
            panelKiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelKiriLayout.createSequentialGroup()
                .addGroup(panelKiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelKiriLayout.createSequentialGroup()
                        .addGap(112, 112, 112)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelKiriLayout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addComponent(jLabel2)))
                .addGap(29, 78, Short.MAX_VALUE))
        );
        panelKiriLayout.setVerticalGroup(
            panelKiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelKiriLayout.createSequentialGroup()
                .addGap(113, 113, 113)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addContainerGap(137, Short.MAX_VALUE))
        );

        getContentPane().add(panelKiri, java.awt.BorderLayout.WEST);

        selamatLabel.setText("Selamat Datang");

        usernameLabel.setText("Username");

        kataSandiLabel.setText("Kata Sandi");

        sandiField.setText("jPasswordField1");

        lihatCheck.setText("Tampikan Kata Sandi");

        masukButton.setBackground(new java.awt.Color(173, 216, 230));
        masukButton.setForeground(new java.awt.Color(13, 59, 102));
        masukButton.setText("Masuk");
        masukButton.addActionListener(this::masukButtonActionPerformed);

        javax.swing.GroupLayout panelKananLayout = new javax.swing.GroupLayout(panelKanan);
        panelKanan.setLayout(panelKananLayout);
        panelKananLayout.setHorizontalGroup(
            panelKananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelKananLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(panelKananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(selamatLabel)
                    .addComponent(usernameLabel)
                    .addComponent(kataSandiLabel)
                    .addComponent(lihatCheck, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelKananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(sandiField, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 133, Short.MAX_VALUE)
                        .addComponent(usernameField, javax.swing.GroupLayout.Alignment.LEADING)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelKananLayout.createSequentialGroup()
                .addContainerGap(107, Short.MAX_VALUE)
                .addComponent(masukButton, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(56, 56, 56))
        );
        panelKananLayout.setVerticalGroup(
            panelKananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelKananLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(selamatLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(usernameLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(usernameField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(kataSandiLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sandiField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lihatCheck)
                .addGap(34, 34, 34)
                .addComponent(masukButton)
                .addContainerGap(51, Short.MAX_VALUE))
        );

        getContentPane().add(panelKanan, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void masukButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_masukButtonActionPerformed
        masuk();
    }//GEN-LAST:event_masukButtonActionPerformed

  

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel kataSandiLabel;
    private javax.swing.JCheckBox lihatCheck;
    private javax.swing.JButton masukButton;
    private javax.swing.JPanel panelKanan;
    private javax.swing.JPanel panelKiri;
    private javax.swing.JPasswordField sandiField;
    private javax.swing.JLabel selamatLabel;
    private javax.swing.JTextField usernameField;
    private javax.swing.JLabel usernameLabel;
    // End of variables declaration//GEN-END:variables
}
