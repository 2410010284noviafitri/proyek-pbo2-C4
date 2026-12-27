/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook.service;

import id.ac.uniska.pbo2.arenabook.dao.PenggunaDao;
import id.ac.uniska.pbo2.arenabook.model.Pengguna;
import id.ac.uniska.pbo2.arenabook.util.KataSandi;
import java.time.Clock;
import java.time.Duration;
import java.time.LocalDateTime;

public class AuthService {
    private final PenggunaDao dao;
    private final Clock jam;

    public AuthService(PenggunaDao dao, Clock jam) {
        this.dao = dao;
        this.jam = jam;
    }

    public Pengguna login(String username, char[] sandi) {
        Pengguna p = dao.cariUsername(username.trim());
        if (p == null) {
            throw new LoginException("Username atau kata sandi salah.");
        }
        LocalDateTime kini = LocalDateTime.now(jam);
        LocalDateTime kunci = p.terkunciSampai();
        if (kunci != null && kunci.isAfter(kini)) {
            long menit = (Duration.between(kini, kunci).toSeconds() + 59) / 60;
            throw new LoginException("Akun terkunci. Coba lagi " + menit + " menit lagi.");
        }
        if (!KataSandi.cocok(sandi, p.passwordHash())) {
            int gagal = (kunci == null ? p.percobaanGagal() : 0) + 1;
            boolean terkunci = gagal >= 3;
            dao.simpanPercobaan(p.id(), gagal, terkunci ? kini.plusMinutes(5) : null);
            throw new LoginException(terkunci
                    ? "Terlalu banyak percobaan. Akun dikunci 5 menit."
                    : "Username atau kata sandi salah.");
        }
        dao.simpanPercobaan(p.id(), 0, null);
        return p;
    }
}