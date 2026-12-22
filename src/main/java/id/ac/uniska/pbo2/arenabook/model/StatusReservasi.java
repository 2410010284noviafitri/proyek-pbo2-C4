package id.ac.uniska.pbo2.arenabook.model;

public enum StatusReservasi {
    MENUNGGU_PEMBAYARAN("Menunggu pembayaran"),
    MENUNGGU_KONFIRMASI("Menunggu konfirmasi"),
    DIKONFIRMASI("Dikonfirmasi"),
    DIBATALKAN("Dibatalkan");

    private final String label;

    StatusReservasi(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
