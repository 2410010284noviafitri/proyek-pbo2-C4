package id.ac.uniska.pbo2.arenabook.dao.jdbc;

import id.ac.uniska.pbo2.arenabook.config.Database;
import id.ac.uniska.pbo2.arenabook.dao.DataAksesException;
import id.ac.uniska.pbo2.arenabook.dao.LaporanDao;
import id.ac.uniska.pbo2.arenabook.model.BarisReservasi;
import id.ac.uniska.pbo2.arenabook.model.RekapLapangan;
import id.ac.uniska.pbo2.arenabook.model.StatusReservasi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class LaporanDaoJdbc implements LaporanDao {

    private static final String SELECT = """
            SELECT r.id, r.kode, p.nama AS pelanggan, p.no_telepon, l.nama AS lapangan,
                   r.tanggal, r.jam_mulai, r.jam_selesai, r.status, r.biaya
            FROM reservasi r
            JOIN pelanggan p ON p.id = r.pelanggan_id
            JOIN lapangan l ON l.id = r.lapangan_id
            """;

    @Override
    public List<BarisReservasi> reservasi(LocalDate dari, LocalDate sampai, StatusReservasi status) {
        StringBuilder sql = new StringBuilder(SELECT).append(" WHERE r.tanggal BETWEEN ? AND ?");
        List<Object> param = new ArrayList<>(List.of(dari, sampai));
        if (status != null) {
            sql.append(" AND r.status = ?");
            param.add(status.name());
        }
        sql.append(" ORDER BY r.tanggal, r.jam_mulai");
        return daftar(sql.toString(), param);
    }

    @Override
    public List<BarisReservasi> berjalan() {
        return daftar(
                SELECT + " WHERE r.status <> ? ORDER BY r.tanggal DESC, r.jam_mulai",
                List.of(StatusReservasi.DIBATALKAN.name())
        );
    }

    @Override
    public List<RekapLapangan> rekapLapangan(LocalDate dari, LocalDate sampai, StatusReservasi status) {
        // "Semua status" = semua kecuali yang dibatalkan
        String syarat = status == null ? "r.status <> ?" : "r.status = ?";
        StatusReservasi nilai = status == null ? StatusReservasi.DIBATALKAN : status;
        String sql = """
                SELECT l.nama, l.jenis_olahraga, COUNT(r.id) AS jumlah,
                       SUM(TIMESTAMPDIFF(HOUR, r.jam_mulai, r.jam_selesai)) AS total_jam,
                       SUM(CASE WHEN r.status = 'DIKONFIRMASI' THEN r.biaya ELSE 0 END) AS pendapatan
                FROM reservasi r
                JOIN lapangan l ON l.id = r.lapangan_id
                WHERE r.tanggal BETWEEN ? AND ? AND %s
                GROUP BY l.id, l.nama, l.jenis_olahraga
                ORDER BY jumlah DESC, l.nama
                """.formatted(syarat);
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setObject(1, dari);
            ps.setObject(2, sampai);
            ps.setString(3, nilai.name());
            try (ResultSet rs = ps.executeQuery()) {
                List<RekapLapangan> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(new RekapLapangan(
                            rs.getString("nama"),
                            rs.getString("jenis_olahraga"),
                            rs.getInt("jumlah"),
                            rs.getInt("total_jam"),
                            rs.getDouble("pendapatan")
                    ));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Rekap lapangan gagal dibaca.", e);
        }
    }

    private List<BarisReservasi> daftar(String sql, List<?> param) {
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < param.size(); i++) {
                ps.setObject(i + 1, param.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                List<BarisReservasi> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(new BarisReservasi(
                            rs.getInt("id"),
                            rs.getString("kode"),
                            rs.getString("pelanggan"),
                            rs.getString("no_telepon"),
                            rs.getString("lapangan"),
                            rs.getObject("tanggal", LocalDate.class),
                            rs.getObject("jam_mulai", LocalTime.class),
                            rs.getObject("jam_selesai", LocalTime.class),
                            StatusReservasi.valueOf(rs.getString("status")),
                            rs.getDouble("biaya")
                    ));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Laporan reservasi gagal dibaca.", e);
        }
    }
}