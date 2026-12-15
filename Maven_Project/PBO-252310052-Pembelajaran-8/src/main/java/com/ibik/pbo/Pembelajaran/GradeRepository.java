package com.ibik.pbo.Pembelajaran;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GradeRepository {
    public List<Mahasiswa> findAll() throws SQLException {
        List<Mahasiswa> records = new ArrayList<>();
        try (Connection connection = ConnectionDB.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "SELECT npm, fullname, grade FROM grades ORDER BY npm");
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                records.add(new Mahasiswa(
                        result.getString("npm"),
                        result.getString("fullname"),
                        result.getString("grade")));
            }
        }
        return records;
    }

    public void save(Mahasiswa mahasiswa) throws SQLException {
        String sql = """
                INSERT INTO grades (npm, fullname, grade) VALUES (?, ?, ?)
                ON CONFLICT (npm) DO UPDATE SET fullname = EXCLUDED.fullname, grade = EXCLUDED.grade
                """;
        try (Connection connection = ConnectionDB.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, mahasiswa.getNpm());
            statement.setString(2, mahasiswa.getNama());
            statement.setString(3, mahasiswa.getNilai());
            statement.executeUpdate();
        }
    }

    public void delete(String npm) throws SQLException {
        try (Connection connection = ConnectionDB.getConnection();
             PreparedStatement statement = connection.prepareStatement("DELETE FROM grades WHERE npm = ?")) {
            statement.setString(1, npm);
            statement.executeUpdate();
        }
    }
}
