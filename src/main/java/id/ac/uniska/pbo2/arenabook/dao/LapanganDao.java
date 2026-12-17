package id.ac.uniska.pbo2.arenabook.dao;

import id.ac.uniska.pbo2.arenabook.model.Lapangan;
import java.util.List;

/**
 * Kontrak akses data lapangan. Controller hanya mengenal interface ini, sehingga
 * penyimpanan di memori dapat diganti database tanpa mengubah controller dan tampilan.
 */
public interface LapanganDao {

    List<Lapangan> semua();

    /** Lapangan yang nama atau jenis olahraganya mengandung kata kunci. */
    List<Lapangan> cari(String kataKunci);

    /** Mengembalikan null jika tidak ditemukan. */
    Lapangan cariId(int id);

    /** Mengembalikan null jika tidak ada lapangan dengan nama itu. */
    Lapangan cariNama(String nama);

    /** Menyimpan lapangan baru dan mengembalikan lapangan dengan id yang sudah terisi. */
    Lapangan tambah(Lapangan lapangan);

    void ubah(Lapangan lapangan);

    void hapus(int id);
}
