package agjencia.klientet;

import agjencia.DatabaseConnection;
import java.sql.*;
import java.util.Optional;

public class KlientiRepository {

    public Klienti save(Klienti klienti) throws SQLException {
        String sql = "INSERT INTO public.klienti (emri, mbiemri, email, telefoni) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, new String[]{"id_klienti"})) {

            stmt.setString(1, klienti.getEmri());
            stmt.setString(2, klienti.getMbiemri());
            stmt.setString(3, klienti.getEmail());
            stmt.setString(4, "044000000");

            int rreshta = stmt.executeUpdate();
            if (rreshta == 0) {
                throw new SQLException("Ruajtja e klientit deshtoi.");
            }

            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) {
                    klienti.setIdKlienti(String.valueOf(keys.getInt(1)));
                }
            }
        }
        return klienti;
    }

    public Optional<Klienti> findById(int idKlienti) throws SQLException {
        String sql = "SELECT id_klienti, emri, mbiemri, email FROM public.klienti WHERE id_klienti = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idKlienti);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Klienti k = new Klienti(
                            String.valueOf(rs.getInt("id_klienti")),
                            rs.getString("emri"),
                            rs.getString("mbiemri"),
                            rs.getString("email")
                    );
                    return Optional.of(k);
                }
            }
        }
        return Optional.empty();
    }
}

