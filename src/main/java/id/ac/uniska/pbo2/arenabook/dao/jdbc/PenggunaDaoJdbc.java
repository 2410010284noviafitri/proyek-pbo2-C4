/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook.dao.jdbc;

import id.ac.uniska.pbo2.arenabook.config.Database;
import id.ac.uniska.pbo2.arenabook.dao.DataAksesException;
import id.ac.uniska.pbo2.arenabook.dao.PenggunaDao;
import id.ac.uniska.pbo2.arenabook.model.Pengguna;
import id.ac.uniska.pbo2.arenabook.model.Peran;
import java.sql.*;
import java.time.LocalDateTime;

public class PenggunaDaoJdbc implements PenggunaDao {
    @Override
    public Pengguna cariUsername(String username) {
        String sql = "SELECT * FROM pengguna WHERE username = ? AND peran IN ('PETUGAS','KEPALA')";
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                return new Pengguna(rs.getInt("id"), rs.getString("username"),
                        rs.getString("password_hash"), Peran.valueOf(rs.getString("peran")),
                        rs.getInt("percobaan_gagal"),
                        rs.getObject("terkunci_sampai", LocalDateTime.class));
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data pengguna gagal dibaca.", e);
        }
    }

    @Override
    public void simpanPercobaan(int id, int gagal, LocalDateTime terkunciSampai) {
        String sql = "UPDATE pengguna SET percobaan_gagal = ?, terkunci_sampai = ? WHERE id = ?";
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, gagal);
            ps.setObject(2, terkunciSampai);
            ps.setInt(3, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Status login gagal disimpan.", e);
        }
    }
}