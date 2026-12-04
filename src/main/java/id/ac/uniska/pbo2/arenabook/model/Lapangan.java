package id.ac.uniska.pbo2.arenabook.model;

/** Data satu lapangan olahraga. Nilai id 0 berarti belum pernah disimpan. */
public record Lapangan(int id, String nama, String jenisOlahraga, double tarifPerJam, boolean aktif) {

    /** Salinan lapangan dengan id baru, dipakai setelah lapangan disimpan. */
    public Lapangan denganId(int idBaru) {
        return new Lapangan(idBaru, nama, jenisOlahraga, tarifPerJam, aktif);
    }

    /** Biaya sewa untuk sejumlah jam. */
    public double hitungBiaya(long jam) {
        return tarifPerJam * jam;
    }
}