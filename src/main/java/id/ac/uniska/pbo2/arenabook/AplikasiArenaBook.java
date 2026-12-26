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
import id.ac.uniska.pbo2.arenabook.dao.jdbc.ReservasiDaoJdbc;
import id.ac.uniska.pbo2.arenabook.service.ReservasiService;
import id.ac.uniska.pbo2.arenabook.view.JendelaUtama;
import java.time.Clock;
import javax.swing.SwingUtilities;

/** Titik awal aplikasi: merakit DAO, service, view, dan controller. */
public class AplikasiArenaBook {

    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> {
            LapanganDao lapanganDao = new LapanganDaoJdbc();
            PelangganDao pelangganDao = new PelangganDaoJdbc();
            ReservasiDao reservasiDao = new ReservasiDaoJdbc();
            LaporanDao laporanDao = new LaporanDaoJdbc();
            ReservasiService service = new ReservasiService(lapanganDao, pelangganDao,
                    reservasiDao, Clock.systemDefaultZone());

            JendelaUtama jendela = new JendelaUtama("ArenaBook");
            new LapanganController(lapanganDao, jendela.getLapanganPanel());
            new PelangganController(pelangganDao, jendela.getPelangganPanel());
            ReservasiController reservasi = new ReservasiController(service, pelangganDao,
                    lapanganDao, laporanDao, jendela.getReservasiPanel());
            LaporanController laporan = new LaporanController(laporanDao, jendela.getLaporanPanel());
            jendela.saatTabDibuka(reservasi::segarkan, laporan::segarkan);
            jendela.setVisible(true);
        });
    }
}