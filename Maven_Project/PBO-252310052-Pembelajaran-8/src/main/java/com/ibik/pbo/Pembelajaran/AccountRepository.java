package com.ibik.pbo.Pembelajaran;

import java.security.GeneralSecurityException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Locale;
import java.util.Optional;

public class AccountRepository {
    public void register(String fullname, String email, String phone, char[] password,
            String gender, String citizenship) throws SQLException, GeneralSecurityException {
        byte[] salt = PasswordHasher.generateSalt();
        byte[] hash = PasswordHasher.hash(password, salt);
        String sql = """
                INSERT INTO accounts (fullname, email, phone, password_salt, password_hash, gender, citizenship)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection connection = ConnectionDB.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, fullname);
            statement.setString(2, normalizeEmail(email));
            statement.setString(3, phone);
            statement.setBytes(4, salt);
            statement.setBytes(5, hash);
            statement.setString(6, gender);
            statement.setString(7, citizenship);
            statement.executeUpdate();
        }
    }

    public Optional<String> authenticate(String email, char[] password)
            throws SQLException, GeneralSecurityException {
        String sql = "SELECT fullname, password_salt, password_hash FROM accounts WHERE email = ?";
        try (Connection connection = ConnectionDB.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, normalizeEmail(email));
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    return Optional.empty();
                }
                boolean valid = PasswordHasher.matches(
                        password, result.getBytes("password_salt"), result.getBytes("password_hash"));
                return valid ? Optional.of(result.getString("fullname")) : Optional.empty();
            }
        }
    }

    private static String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
