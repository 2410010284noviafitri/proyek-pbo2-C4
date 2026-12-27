/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook.dao;

import id.ac.uniska.pbo2.arenabook.model.Pengguna;
import java.time.LocalDateTime;

public interface PenggunaDao {
    Pengguna cariUsername(String username);
    void simpanPercobaan(int id, int gagal, LocalDateTime terkunciSampai);
}