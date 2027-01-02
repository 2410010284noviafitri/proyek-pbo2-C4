package id.ac.uniska.pbo2.arenabook.service;

import id.ac.uniska.pbo2.arenabook.dao.memori.LapanganDaoMemori;
import id.ac.uniska.pbo2.arenabook.model.Lapangan;
import id.ac.uniska.pbo2.arenabook.model.Reservasi;
import id.ac.uniska.pbo2.arenabook.model.StatusPembayaran;
import id.ac.uniska.pbo2.arenabook.model.StatusReservasi;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneOffset;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ReservasiServiceTest {
    private ReservasiService service;
    private DaoTiruan reservasi;
    private final LocalDate besok = LocalDate.of(2026, 12, 22);

    @BeforeEach
    void siapkan() {
        LapanganDaoMemori lapangan = new LapanganDaoMemori();
        lapangan.tambah(new Lapangan(0, "Futsal A", "Futsal", 150000, true));
        lapangan.tambah(new Lapangan(0, "Badminton 2", "Badminton", 50000, false));
        reservasi = new DaoTiruan();
        Clock jam = Clock.fixed(Instant.parse("2026-12-21T00:00:00Z"), ZoneOffset.UTC);
        service = new ReservasiService(lapangan, new PelangganTiruan(), reservasi, jam);
    }

    private Reservasi pesan(int lapanganId, int mulai, int selesai) {
        return service.pesan(1, lapanganId, besok, LocalTime.of(mulai, 0), LocalTime.of(selesai, 0));
    }

    @Test void biayaDihitungDariDurasi() {
        assertEquals(300000, pesan(1, 19, 21).biaya());
    }

    @Test void jadwalBentrokDitolak() {
        pesan(1, 19, 21);
        assertThrows(AturanReservasiException.class, () -> pesan(1, 20, 22));
    }

    @Test void lapanganNonaktifDitolak() {
        assertThrows(AturanReservasiException.class, () -> pesan(2, 10, 11));
    }

    @Test void jamTerbalikDitolak() {
        assertThrows(AturanReservasiException.class, () -> pesan(1, 21, 19));
    }

    @Test void tanggalLewatDitolak() {
        assertThrows(AturanReservasiException.class, () -> service.pesan(1, 1,
                LocalDate.of(2026, 12, 1), LocalTime.of(10, 0), LocalTime.of(11, 0)));
    }

    @Test void jumlahBayarSalahDitolak() {
        int id = pesan(1, 19, 21).id();
        assertThrows(AturanReservasiException.class,
                () -> service.catatPembayaran(id, "bukti.jpg", 1000));
    }

    @Test void konfirmasiMengubahKeduaStatus() {
        int id = pesan(1, 19, 21).id();
        service.catatPembayaran(id, "bukti.jpg", 300000);
        service.konfirmasi(id);
        assertEquals(StatusReservasi.DIKONFIRMASI, reservasi.cariId(id).status());
        assertEquals(StatusPembayaran.DIKONFIRMASI, reservasi.cariPembayaran(id).status());
    }

    @Test void penolakanKembaliMenungguPembayaran() {
        int id = pesan(1, 19, 21).id();
        service.catatPembayaran(id, "bukti.jpg", 300000);
        service.tolak(id, "Bukti buram");
        assertEquals(StatusReservasi.MENUNGGU_PEMBAYARAN, reservasi.cariId(id).status());
    }

    @Test void reservasiBersambunganDiterima() {
        pesan(1, 10, 11);
        assertDoesNotThrow(() -> pesan(1, 11, 12));
    }

    @Test void reservasiBisaDibatalkan() {
        int id = pesan(1, 10, 11).id();
        service.batalkan(id);
        assertEquals(StatusReservasi.DIBATALKAN, reservasi.cariId(id).status());
    }

    @Test void jadwalBisaDipesanLagiSetelahDibatalkan() {
        int id = pesan(1, 10, 11).id();
        service.batalkan(id);
        assertDoesNotThrow(() -> pesan(1, 10, 11));
    }

    @Test void reservasiDikonfirmasiTidakBisaDibatalkan() {
        int id = pesan(1, 19, 21).id();
        service.catatPembayaran(id, "bukti.jpg", 300000);
        service.konfirmasi(id);
        assertThrows(AturanReservasiException.class, () -> service.batalkan(id));
    }
}