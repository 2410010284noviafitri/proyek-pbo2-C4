package id.ac.uniska.pbo2.arenabook.model;

/** Data satu pelanggan. Nilai id 0 berarti belum pernah disimpan. */
public record Pelanggan(int id, String nama, String noTelepon, String email, String alamat) {

    /** Salinan pelanggan dengan id baru, dipakai setelah pelanggan disimpan. */
    public Pelanggan denganId(int idBaru) {
        return new Pelanggan(idBaru, nama, noTelepon, email, alamat);
    }
}