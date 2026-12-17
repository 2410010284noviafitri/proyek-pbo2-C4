/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook.dao.jdbc;

import id.ac.uniska.pbo2.arenabook.config.Database;
import id.ac.uniska.pbo2.arenabook.dao.DataAksesException;
import id.ac.uniska.pbo2.arenabook.dao.LapanganDao;
import id.ac.uniska.pbo2.arenabook.model.Lapangan;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Ricky Abdillah
 */
public class LapanganDaoJdbc implements LapanganDao {

    private Lapangan map(ResultSet rs) throws SQLException {
        return new Lapangan(
                rs.getInt("id"),
                rs.getString("nama"),
                rs.getString("jenis_olahraga"),
                rs.getDouble("tarif_per_jam"),
                rs.getBoolean("aktif")
        );
    }

    @Override
    public List<Lapangan> semua() {
        String sql = "SELECT * FROM lapangan ORDER BY id";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<Lapangan> hasil = new ArrayList<>();

            while (rs.next()) {
                hasil.add(map(rs));
            }

            return hasil;

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mengambil data lapangan.", e);
        }
    }

    @Override
    public List<Lapangan> cari(String kataKunci) {
        String sql = """
                SELECT * FROM lapangan
                WHERE nama LIKE ? OR jenis_olahraga LIKE ?
                ORDER BY id
                """;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String kata = "%" + kataKunci + "%";
            ps.setString(1, kata);
            ps.setString(2, kata);

            try (ResultSet rs = ps.executeQuery()) {
                List<Lapangan> hasil = new ArrayList<>();

                while (rs.next()) {
                    hasil.add(map(rs));
                }

                return hasil;
            }

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari data lapangan.", e);
        }
    }

    @Override
    public Lapangan cariId(int id) {
        String sql = "SELECT * FROM lapangan WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari lapangan berdasarkan ID.", e);
        }
    }

    @Override
    public Lapangan cariNama(String nama) {
        String sql = "SELECT * FROM lapangan WHERE nama = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nama);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari lapangan berdasarkan nama.", e);
        }
    }

    @Override
    public Lapangan tambah(Lapangan lapangan) {
        String sql = """
                INSERT INTO lapangan
                (nama, jenis_olahraga, tarif_per_jam, aktif)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, lapangan.nama());
            ps.setString(2, lapangan.jenisOlahraga());
            ps.setDouble(3, lapangan.tarifPerJam());
            ps.setBoolean(4, lapangan.aktif());

            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return lapangan.denganId(keys.getInt(1));
                }
            }

            throw new SQLException("ID lapangan baru tidak ditemukan.");

        } catch (SQLException e) {
            throw new DataAksesException("Gagal menambahkan lapangan.", e);
        }
    }

    @Override
    public void ubah(Lapangan lapangan) {
        String sql = """
                UPDATE lapangan
                SET nama = ?, jenis_olahraga = ?, tarif_per_jam = ?, aktif = ?
                WHERE id = ?
                """;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, lapangan.nama());
            ps.setString(2, lapangan.jenisOlahraga());
            ps.setDouble(3, lapangan.tarifPerJam());
            ps.setBoolean(4, lapangan.aktif());
            ps.setInt(5, lapangan.id());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mengubah data lapangan.", e);
        }
    }

    @Override
    public void hapus(int id) {
        String sql = "DELETE FROM lapangan WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLIntegrityConstraintViolationException e) {
            throw new DataAksesException(
                    "Lapangan tidak dapat dihapus karena sudah memiliki riwayat reservasi.", e);
        } catch (SQLException e) {
            throw new DataAksesException("Gagal menghapus data lapangan.", e);
        }
    }
}
