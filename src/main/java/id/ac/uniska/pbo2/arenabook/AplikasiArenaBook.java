package id.ac.uniska.pbo2.arenabook;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.arenabook.controller.LapanganController;
import id.ac.uniska.pbo2.arenabook.controller.LaporanController;
import id.ac.uniska.pbo2.arenabook.controller.PelangganController;
import id.ac.uniska.pbo2.arenabook.controller.ReservasiController;
import id.ac.uniska.pbo2.arenabook.dao.LapanganDao;
import id.ac.uniska.pbo2.arenabook.dao.LaporanDao;
import id.ac.uniska.pbo2.arenabook.dao.PelangganDao;
import id.ac.uniska.pbo2.arenabook.dao.ReservasiDao;
import id.ac.uniska.pbo2.arenabook.dao.jdbc.LapanganDaoJdbc;
import id.ac.uniska.pbo2.arenabook.dao.jdbc.LaporanDaoJdbc;
import id.ac.uniska.pbo2.arenabook.dao.jdbc.PelangganDaoJdbc;
import id.ac.uniska.pbo2.arenabook.dao.jdbc.PenggunaDaoJdbc;
import id.ac.uniska.pbo2.arenabook.dao.jdbc.ReservasiDaoJdbc;
import id.ac.uniska.pbo2.arenabook.model.Pengguna;
import id.ac.uniska.pbo2.arenabook.model.Peran;
import id.ac.uniska.pbo2.arenabook.service.AuthService;
import id.ac.uniska.pbo2.arenabook.service.ReservasiService;
import id.ac.uniska.pbo2.arenabook.view.FormLogin;
import id.ac.uniska.pbo2.arenabook.view.JendelaUtama;
import id.ac.uniska.pbo2.arenabook.controller.LoginController;
import java.time.Clock;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JMenuBar;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;

/** Titik awal aplikasi: merakit DAO, service, view, dan controller. */
public class AplikasiArenaBook {

    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(AplikasiArenaBook::mulai);
    }

   private static void mulai() {
        AuthService auth = new AuthService(new PenggunaDaoJdbc(), Clock.systemDefaultZone());
        FormLogin form = new FormLogin();
        new LoginController(auth, form, AplikasiArenaBook::bukaDashboard);
        form.setVisible(true);
    }
   
    private static void bukaDashboard(Pengguna pengguna) {
        LapanganDao lapanganDao = new LapanganDaoJdbc();
        PelangganDao pelangganDao = new PelangganDaoJdbc();
        ReservasiDao reservasiDao = new ReservasiDaoJdbc();
        LaporanDao laporanDao = new LaporanDaoJdbc();
        ReservasiService service = new ReservasiService(lapanganDao, pelangganDao,
                reservasiDao, Clock.systemDefaultZone());

        JendelaUtama jendela = new JendelaUtama("ArenaBook");
        jendela.setTitle("ArenaBook - " + pengguna.username() + " (" + pengguna.peran() + ")");
        new LapanganController(lapanganDao, jendela.getLapanganPanel());
        new PelangganController(pelangganDao, jendela.getPelangganPanel());
        ReservasiController reservasi = new ReservasiController(service, pelangganDao,
                lapanganDao, laporanDao, jendela.getReservasiPanel());
        LaporanController laporan = new LaporanController(laporanDao, jendela.getLaporanPanel());
        jendela.saatTabDibuka(reservasi::segarkan, laporan::segarkan);

        // petugas hanya Data Pelanggan dan Reservasi
        if (pengguna.peran() == Peran.PETUGAS) {
            JTabbedPane tab = (JTabbedPane) SwingUtilities.getAncestorOfClass(
                    JTabbedPane.class, jendela.getLaporanPanel());
            tab.remove(jendela.getLapanganPanel());
            tab.remove(jendela.getLaporanPanel());
        }

        // tombol Keluar
        JButton keluar = new JButton("Keluar");
        keluar.addActionListener(e -> {
            int jawab = JOptionPane.showConfirmDialog(jendela, "Yakin ingin keluar?",
                    "Keluar", JOptionPane.YES_NO_OPTION);
            if (jawab == JOptionPane.YES_OPTION) {
                jendela.dispose();
                mulai();
            }
        });
        JMenuBar menu = new JMenuBar();
        menu.add(Box.createHorizontalGlue());
        menu.add(keluar);
        jendela.setJMenuBar(menu);
        jendela.setVisible(true);
    }
}