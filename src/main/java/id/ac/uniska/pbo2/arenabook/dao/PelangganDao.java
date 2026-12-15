package id.ac.uniska.pbo2.arenabook.dao;

import id.ac.uniska.pbo2.arenabook.model.Pelanggan;
import java.util.List;

/** Kontrak akses data pelanggan. */
public interface PelangganDao {
    List<Pelanggan> semua();

    /** Pelanggan yang nama, nomor telepon, atau emailnya mengandung kata kunci. */
    List<Pelanggan> cari(String katakunci);

    /** Mengembalikan null jika tidak ditemukan. */
    Pelanggan cariId(int id);

    /** Mengembalikan null jika tidak ada pelanggan dengan nomor telepon itu. */
    Pelanggan cariNoTelepon(String noTelepon);

    /** Menyimpan pelanggan baru dan mengembalikan pelanggan dengan id yang sudah terisi. */
    Pelanggan tambah(Pelanggan pelanggan);

    void ubah(Pelanggan pelanggan);

    void hapus(int id);
}