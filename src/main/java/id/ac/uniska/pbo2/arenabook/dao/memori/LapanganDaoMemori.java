/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook.dao.memori;

import id.ac.uniska.pbo2.arenabook.dao.LapanganDao;
import id.ac.uniska.pbo2.arenabook.model.Lapangan;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 *
 * @author Ricky Abdillah
 */
public class LapanganDaoMemori implements LapanganDao {
  
    private final List<Lapangan> daftar = new ArrayList<>();
    private int idTerakhir = 0;

    @Override
    public List<Lapangan> semua() {
        return daftar.stream()
                .sorted(Comparator.comparingInt(Lapangan::id))
                .toList();
    }

    @Override
    public List<Lapangan> cari(String kataKunci) {
        if (kataKunci == null || kataKunci.isBlank()) {
            return semua();
        }

        String kata = kataKunci.toLowerCase();

        return daftar.stream()
                .filter(l -> l.nama().toLowerCase().contains(kata)
                        || l.jenisOlahraga().toLowerCase().contains(kata))
                .toList();
    }

    @Override
    public Lapangan cariId(int id) {
        return daftar.stream()
                .filter(l -> l.id() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public Lapangan cariNama(String nama) {
        if (nama == null) {
            return null;
        }
        for (Lapangan l : daftar) {
            if (l.nama().equalsIgnoreCase(nama)) {
                return l;
            }
        }
        return null;
    }

    @Override
    public Lapangan tambah(Lapangan lapangan) {
        Lapangan baru = lapangan.denganId(++idTerakhir);
        daftar.add(baru);
        return baru;
    }

    @Override
    public void ubah(Lapangan lapangan) {
        for (int i = 0; i < daftar.size(); i++) {
            if (daftar.get(i).id() == lapangan.id()) {
                daftar.set(i, lapangan);
                return;
            }
        }
    }

    @Override
    public void hapus(int id) {
        daftar.removeIf(l -> l.id() == id);
    }  
}
