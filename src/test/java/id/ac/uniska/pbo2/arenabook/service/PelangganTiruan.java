package id.ac.uniska.pbo2.arenabook.service;

import id.ac.uniska.pbo2.arenabook.dao.PelangganDao;
import id.ac.uniska.pbo2.arenabook.model.Pelanggan;
import java.util.List;

class PelangganTiruan implements PelangganDao {
    private final Pelanggan budi = new Pelanggan(1, "Budi", "081200000001", "", "");

    @Override public List<Pelanggan> semua() { return List.of(budi); }
    @Override public List<Pelanggan> cari(String k) { return semua(); }
    @Override public Pelanggan cariId(int id) { return id == 1 ? budi : null; }
    @Override public Pelanggan cariNoTelepon(String n) { return null; }
    @Override public Pelanggan tambah(Pelanggan p) { return p; }
    @Override public void ubah(Pelanggan p) { }
    @Override public void hapus(int id) { }
}
