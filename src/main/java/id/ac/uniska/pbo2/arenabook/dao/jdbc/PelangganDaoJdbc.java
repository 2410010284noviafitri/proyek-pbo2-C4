package id.ac.uniska.pbo2.arenabook.dao.jdbc;

import id.ac.uniska.pbo2.arenabook.config.Database;
import id.ac.uniska.pbo2.arenabook.dao.DataAksesException;
import id.ac.uniska.pbo2.arenabook.dao.PelangganDao;
import id.ac.uniska.pbo2.arenabook.model.Pelanggan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Implementasi PelangganDao dengan MySQL. Seluruh SQL tabel pelanggan berada di kelas ini. */
public class PelangganDaoJdbc implements PelangganDao {

    private static final String SELECT =
            "SELECT id, nama, no_telepon, email, alamat FROM pelanggan";

    @Override
    public List<Pelanggan> semua() {
        return query(SELECT + " ORDER BY nama");
    }

    @Override
    public List<Pelanggan> cari(String katakunci) {
        String pola = "%" + katakunci + "%";
        return query(
                SELECT + " WHERE nama LIKE ? OR no_telepon LIKE ? OR email LIKE ? ORDER BY nama",
                pola, pola, pola);
    }

    @Override
    public Pelanggan cariId(int id) {
        List<Pelanggan> hasil = query(SELECT + " WHERE id = ?", id);
        return hasil.isEmpty() ? null : hasil.get(0);
    }

    @Override
    public Pelanggan cariNoTelepon(String noTelepon) {
        List<Pelanggan> hasil = query(SELECT + " WHERE no_telepon = ?", noTelepon);
        return hasil.isEmpty() ? null : hasil.get(0);
    }

    @Override
    public Pelanggan tambah(Pelanggan pelanggan) {
        String sql = "INSERT INTO pelanggan (nama, no_telepon, email, alamat) VALUES (?, ?, ?, ?)";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            isiParameter(ps, pelanggan.nama(), pelanggan.noTelepon(), pelanggan.email(), pelanggan.alamat());
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return pelanggan.denganId(kunci.getInt(1));
            }
        } catch (SQLException e) {
            throw new DataAksesException("Pelanggan " + pelanggan.nama() + " gagal disimpan.", e);
        }
    }

    @Override
    public void ubah(Pelanggan pelanggan) {
        String sql = "UPDATE pelanggan SET nama = ?, no_telepon = ?, email = ?, alamat = ? WHERE id = ?";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps, pelanggan.nama(), pelanggan.noTelepon(), pelanggan.email(), pelanggan.alamat(), pelanggan.id());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Pelanggan " + pelanggan.nama() + " gagal diubah.", e);
        }
    }

    @Override
    public void hapus(int id) {
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM pelanggan WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            // Ditolak foreign key: pelanggan masih dipakai tabel reservasi
            throw new DataAksesException(
                    "Pelanggan tidak dapat dihapus karena sudah memiliki riwayat reservasi.", e);
        } catch (SQLException e) {
            throw new DataAksesException("Pelanggan gagal dihapus.", e);
        }
    }

    /** Menjalankan SELECT dengan parameter lalu mengubah setiap baris menjadi object Pelanggan. */
    private List<Pelanggan> query(String sql, Object... parameter) {
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps, parameter);
            try (ResultSet rs = ps.executeQuery()) {
                List<Pelanggan> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(kePelanggan(rs));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data pelanggan gagal dibaca.", e);
        }
    }

    /** Mengisi tanda tanya pada SQL secara berurutan, dimulai dari nomor 1. */
    private static void isiParameter(PreparedStatement ps, Object... nilai) throws SQLException {
        for (int i = 0; i < nilai.length; i++) {
            ps.setObject(i + 1, nilai[i]);
        }
    }

    /** Kolom yang kosong di database dijadikan teks kosong supaya tidak muncul "null". */
    private static Pelanggan kePelanggan(ResultSet rs) throws SQLException {
        return new Pelanggan(
                rs.getInt("id"),
                rs.getString("nama"),
                Objects.toString(rs.getString("no_telepon"), ""),
                Objects.toString(rs.getString("email"), ""),
                Objects.toString(rs.getString("alamat"), ""));
    }
}