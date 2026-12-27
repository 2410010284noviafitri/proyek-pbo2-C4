/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook.dao.jdbc;

import id.ac.uniska.pbo2.arenabook.config.Database;
import id.ac.uniska.pbo2.arenabook.dao.DataAksesException;
import id.ac.uniska.pbo2.arenabook.dao.ReservasiDao;
import id.ac.uniska.pbo2.arenabook.model.Pembayaran;
import id.ac.uniska.pbo2.arenabook.model.Reservasi;
import id.ac.uniska.pbo2.arenabook.model.StatusPembayaran;
import id.ac.uniska.pbo2.arenabook.model.StatusReservasi;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Statement;
import java.sql.Date;
import java.sql.Time;
import java.time.LocalDateTime;

/**
 *
 * @author Ricky Abdillah
 */
public class ReservasiDaoJdbc implements ReservasiDao {

    private Reservasi mapReservasi(ResultSet rs) throws SQLException {
        return new Reservasi(
                rs.getInt("id"),
                rs.getString("kode"),
                rs.getInt("pelanggan_id"),
                rs.getInt("lapangan_id"),
                rs.getDate("tanggal").toLocalDate(),
                rs.getTime("jam_mulai").toLocalTime(),
                rs.getTime("jam_selesai").toLocalTime(),
                StatusReservasi.valueOf(rs.getString("status")),
                rs.getDouble("biaya")
        );
    }

    private Pembayaran mapPembayaran(ResultSet rs) throws SQLException {
        Timestamp pembayaran = rs.getTimestamp("tanggal_pembayaran");
        Timestamp konfirmasi = rs.getTimestamp("tanggal_konfirmasi");

        return new Pembayaran(
                rs.getInt("reservasi_id"),
                rs.getString("bukti_pembayaran"),
                rs.getDouble("jumlah"),
                StatusPembayaran.valueOf(rs.getString("status")),
                rs.getString("alasan_penolakan"),
                pembayaran == null ? null : pembayaran.toLocalDateTime(),
                konfirmasi == null ? null : konfirmasi.toLocalDateTime()
        );
    }

    @Override
    public Reservasi tambah(Reservasi r) {
        String sql = """
                INSERT INTO reservasi
                (kode, pelanggan_id, lapangan_id, tanggal,
                 jam_mulai, jam_selesai, status, biaya)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = Database.getConnection()) {

            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(
                         sql, Statement.RETURN_GENERATED_KEYS);
                 PreparedStatement ubahKode = conn.prepareStatement(
                         "UPDATE reservasi SET kode = ? WHERE id = ?")) {

                ps.setString(1, "TMP-" + System.nanoTime()); // kode sementara
                ps.setInt(2, r.pelangganId());
                ps.setInt(3, r.lapanganId());
                ps.setDate(4, Date.valueOf(r.tanggal()));
                ps.setTime(5, Time.valueOf(r.jamMulai()));
                ps.setTime(6, Time.valueOf(r.jamSelesai()));
                ps.setString(7, r.status().name());
                ps.setDouble(8, r.biaya());
                ps.executeUpdate();

                int id;
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (!keys.next()) {
                        throw new SQLException("ID reservasi baru tidak ditemukan.");
                    }
                    id = keys.getInt(1);
                }

                String kode = String.format("RSV-%04d", id);
                ubahKode.setString(1, kode);
                ubahKode.setInt(2, id);
                ubahKode.executeUpdate();

                conn.commit();

                return new Reservasi(id, kode, r.pelangganId(), r.lapanganId(),
                        r.tanggal(), r.jamMulai(), r.jamSelesai(),
                        r.status(), r.biaya());

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }

        } catch (SQLException e) {
            throw new DataAksesException("Gagal menambahkan reservasi.", e);
        }
    }

    @Override
    public Reservasi cariId(int id) {
        String sql = "SELECT * FROM reservasi WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapReservasi(rs) : null;
            }

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal mencari reservasi berdasarkan ID.", e);
        }
    }

    @Override
    public boolean bentrok(int lapanganId, java.time.LocalDate tanggal,
                           java.time.LocalTime mulai,
                           java.time.LocalTime selesai) {

        String sql = """
                SELECT COUNT(*) FROM reservasi
                WHERE lapangan_id = ?
                AND tanggal = ?
                AND jam_mulai < ?
                AND jam_selesai > ?
                AND status <> 'DIBATALKAN'
                """;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, lapanganId);
            ps.setDate(2, Date.valueOf(tanggal));
            ps.setTime(3, Time.valueOf(selesai));
            ps.setTime(4, Time.valueOf(mulai));

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal memeriksa bentrok jadwal reservasi.", e);
        }
    }

    @Override
    public void ubahStatus(int id, StatusReservasi status) {
        String sql = "UPDATE reservasi SET status = ? WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status.name());
            ps.setInt(2, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal mengubah status reservasi.", e);
        }
    }

    @Override
    public Pembayaran cariPembayaran(int reservasiId) {
        String sql = """
                SELECT * FROM pembayaran
                WHERE reservasi_id = ?
                """;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, reservasiId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapPembayaran(rs) : null;
            }

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal mencari pembayaran reservasi.", e);
        }
    }

    @Override
    public void simpanPembayaran(Pembayaran p,
                                 StatusReservasi statusBaru) {

        String sqlPembayaran = """
                INSERT INTO pembayaran
                (reservasi_id, bukti_pembayaran, jumlah, status,
                 alasan_penolakan, tanggal_pembayaran, tanggal_konfirmasi)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                ON DUPLICATE KEY UPDATE
                bukti_pembayaran = VALUES(bukti_pembayaran),
                jumlah = VALUES(jumlah),
                status = VALUES(status),
                alasan_penolakan = VALUES(alasan_penolakan),
                tanggal_pembayaran = VALUES(tanggal_pembayaran),
                tanggal_konfirmasi = VALUES(tanggal_konfirmasi)
                """;

        String sqlReservasi =
                "UPDATE reservasi SET status = ? WHERE id = ?";

        try (Connection conn = Database.getConnection()) {

            conn.setAutoCommit(false);

            try {
                try (PreparedStatement ps =
                             conn.prepareStatement(sqlPembayaran)) {

                    ps.setInt(1, p.reservasiId());
                    ps.setString(2, p.bukti());
                    ps.setDouble(3, p.jumlah());
                    ps.setString(4, p.status().name());
                    ps.setString(5, p.alasanPenolakan());

                    if (p.tanggalPembayaran() == null) {
                        ps.setTimestamp(6, null);
                    } else {
                        ps.setTimestamp(6,
                                Timestamp.valueOf(p.tanggalPembayaran()));
                    }

                    if (p.tanggalKonfirmasi() == null) {
                        ps.setTimestamp(7, null);
                    } else {
                        ps.setTimestamp(7,
                                Timestamp.valueOf(p.tanggalKonfirmasi()));
                    }

                    ps.executeUpdate();
                }

                try (PreparedStatement ps =
                             conn.prepareStatement(sqlReservasi)) {

                    ps.setString(1, statusBaru.name());
                    ps.setInt(2, p.reservasiId());
                    ps.executeUpdate();
                }

                conn.commit();

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal menyimpan pembayaran dan mengubah status reservasi.",
                    e);
        }
    }
}