package id.ac.uniska.pbo2.arenabook.model;

import java.time.LocalDate;
import java.time.LocalTime;

public record Reservasi(
        int id,
        String kode,
        int pelangganId,
        int lapanganId,
        LocalDate tanggal,
        LocalTime jamMulai,
        LocalTime jamSelesai,
        StatusReservasi status,
        double biaya
) {}
