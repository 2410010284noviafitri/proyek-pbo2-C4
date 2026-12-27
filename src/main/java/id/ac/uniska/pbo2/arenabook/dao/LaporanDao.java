package id.ac.uniska.pbo2.arenabook.dao;

import id.ac.uniska.pbo2.arenabook.model.BarisReservasi;
import id.ac.uniska.pbo2.arenabook.model.RekapLapangan;
import id.ac.uniska.pbo2.arenabook.model.StatusReservasi;
import java.time.LocalDate;
import java.util.List;

public interface LaporanDao {
    /** status null berarti semua status. */
    List<BarisReservasi> reservasi(LocalDate dari, LocalDate sampai, StatusReservasi status);

    /** Semua reservasi yang belum dibatalkan, untuk halaman Reservasi. */
    List<BarisReservasi> berjalan();

   List<RekapLapangan> rekapLapangan(LocalDate dari, LocalDate sampai, StatusReservasi status);
}