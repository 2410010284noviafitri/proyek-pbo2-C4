package id.ac.uniska.pbo2.arenabook.service;

import id.ac.uniska.pbo2.arenabook.dao.ReservasiDao;
import id.ac.uniska.pbo2.arenabook.model.Pembayaran;
import id.ac.uniska.pbo2.arenabook.model.Reservasi;
import id.ac.uniska.pbo2.arenabook.model.StatusReservasi;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

class DaoTiruan implements ReservasiDao {
    private final Map<Integer, Reservasi> data = new HashMap<>();
    private final Map<Integer, Pembayaran> bayar = new HashMap<>();

    @Override
    public Reservasi tambah(Reservasi r) {
        int id = data.size() + 1;
        Reservasi baru = new Reservasi(id, "RSV-" + id, r.pelangganId(), r.lapanganId(),
                r.tanggal(), r.jamMulai(), r.jamSelesai(), r.status(), r.biaya());
        data.put(id, baru);
        return baru;
    }

    @Override
    public Reservasi cariId(int id) {
        return data.get(id);
    }

    @Override
    public boolean bentrok(int lapanganId, LocalDate t, LocalTime mulai, LocalTime selesai) {
        return data.values().stream().anyMatch(r -> r.lapanganId() == lapanganId
                && r.tanggal().equals(t) && r.status() != StatusReservasi.DIBATALKAN
                && r.jamMulai().isBefore(selesai) && r.jamSelesai().isAfter(mulai));
    }

    @Override
    public void ubahStatus(int id, StatusReservasi s) {
        Reservasi r = data.get(id);
        data.put(id, new Reservasi(id, r.kode(), r.pelangganId(), r.lapanganId(), r.tanggal(),
                r.jamMulai(), r.jamSelesai(), s, r.biaya()));
    }

    @Override
    public Pembayaran cariPembayaran(int id) {
        return bayar.get(id);
    }

    @Override
    public void simpanPembayaran(Pembayaran p, StatusReservasi s) {
        bayar.put(p.reservasiId(), p);
        ubahStatus(p.reservasiId(), s);
    }
}
