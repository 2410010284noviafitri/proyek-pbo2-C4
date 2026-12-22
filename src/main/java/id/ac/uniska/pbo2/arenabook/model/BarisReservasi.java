package id.ac.uniska.pbo2.arenabook.model;

import java.time.LocalDate;
import java.time.LocalTime;

public record BarisReservasi(
        int id,
        String kode,
        String namaPelanggan,
        String noTelepon,
        String namaLapangan,
        LocalDate tanggal,
        LocalTime jamMulai,
        LocalTime jamSelesai,
        StatusReservasi status,
        double biaya
) {}
