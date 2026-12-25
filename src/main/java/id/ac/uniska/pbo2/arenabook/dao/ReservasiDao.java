/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook.dao;

import id.ac.uniska.pbo2.arenabook.model.Reservasi;
import id.ac.uniska.pbo2.arenabook.model.Pembayaran;
import id.ac.uniska.pbo2.arenabook.model.StatusReservasi;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author Ricky Abdillah
 */
public interface ReservasiDao {

    Reservasi tambah(Reservasi r);

    Reservasi cariId(int id);

    boolean bentrok(
            int lapanganId,
            LocalDate tanggal,
            LocalTime mulai,
            LocalTime selesai
    );

    void ubahStatus(int id, StatusReservasi status);

    Pembayaran cariPembayaran(int reservasiId);

    void simpanPembayaran(Pembayaran p, StatusReservasi statusBaru);
}