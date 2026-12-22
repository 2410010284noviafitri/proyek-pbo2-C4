package id.ac.uniska.pbo2.arenabook.model;

import java.time.LocalDateTime;

public record Pembayaran(
        int reservasiId,
        String bukti,
        double jumlah,
        StatusPembayaran status,
        String alasanPenolakan,
        LocalDateTime tanggalPembayaran,
        LocalDateTime tanggalKonfirmasi
) {}
