package id.ac.uniska.pbo2.arenabook.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import id.ac.uniska.pbo2.arenabook.dao.PenggunaDao;
import id.ac.uniska.pbo2.arenabook.model.Pengguna;
import id.ac.uniska.pbo2.arenabook.model.Peran;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import org.junit.jupiter.api.Test;

class AuthServiceTest {
    // hash untuk kata sandi petugas123
    private static final String HASH =
            "120000:lT7R4qqw8i4aG76t5iyMqw==:hBtBeQDGUvILT+iXubH79OW4XXYaeZcPwL/FqiTpCDg=";
    private final Clock jam = Clock.fixed(Instant.parse("2026-12-31T00:00:00Z"), ZoneOffset.UTC);
    private final PenggunaDaoTiruan dao = new PenggunaDaoTiruan();
    private final AuthService auth = new AuthService(dao, jam);

    @Test
    void loginBerhasil() {
        assertEquals(Peran.PETUGAS, auth.login("petugas", "petugas123".toCharArray()).peran());
    }

    @Test
    void sandiSalahDitolak() {
        assertThrows(LoginException.class, () -> auth.login("petugas", "salah".toCharArray()));
        assertEquals(1, dao.gagal);
    }

    @Test
    void terkunciSetelahTigaKali() {
        gagalTigaKali();
        assertThrows(LoginException.class, () -> auth.login("petugas", "petugas123".toCharArray()));
    }

    @Test
    void bisaMasukSetelahLimaMenit() {
        gagalTigaKali();
        AuthService nanti = new AuthService(dao, Clock.offset(jam, Duration.ofMinutes(6)));
        assertEquals("petugas", nanti.login("petugas", "petugas123".toCharArray()).username());
    }

    private void gagalTigaKali() {
        for (int i = 0; i < 3; i++) {
            assertThrows(LoginException.class, () -> auth.login("petugas", "salah".toCharArray()));
        }
    }

    private static class PenggunaDaoTiruan implements PenggunaDao {
        int gagal;
        LocalDateTime kunci;

        @Override
        public Pengguna cariUsername(String username) {
            return username.equals("petugas")
                    ? new Pengguna(1, "petugas", HASH, Peran.PETUGAS, gagal, kunci) : null;
        }

        @Override
        public void simpanPercobaan(int id, int jumlah, LocalDateTime terkunciSampai) {
            gagal = jumlah;
            kunci = terkunciSampai;
        }
    }
}