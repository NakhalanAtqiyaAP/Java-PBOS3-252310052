package com.ibik.pbo.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestKoneksiDB {

    private static final String URL = "jdbc:postgresql://localhost:5432/db_test_pbo";
    private static final String USER = "admin";
    private static final String PASSWORD = "password123";

    public static void main(String[] args) {
        System.out.println("Menghubungkan ke PostgreSQL di Docker...");

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("Koneksi berhasil terhubung ke: " + conn.getMetaData().getDatabaseProductVersion());

            String sqlInsert = "INSERT INTO aset_test (nama_aset, spesifikasi) VALUES (?, ROW(?, ?)::spec_singkat)";
            try (PreparedStatement pstmt = conn.prepareStatement(sqlInsert)) {
                pstmt.setString(1, "Router Mikrotik RB4011");
                pstmt.setString(2, "Mikrotik");
                pstmt.setInt(3, 2026);
                pstmt.executeUpdate();
                System.out.println("Data baru berhasil ditambahkan via JDBC.\n");
            }

            String sqlSelect = "SELECT id_aset, nama_aset, (spesifikasi).merk AS merk, (spesifikasi).tahun_beli AS tahun FROM aset_test ORDER BY id_aset";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sqlSelect)) {

                System.out.println("=== DATA ASET DI DATABASE ===");
                while (rs.next()) {
                    System.out.printf("ID: %d | Nama: %-25s | Merk: %-10s | Tahun: %d%n",
                            rs.getInt("id_aset"),
                            rs.getString("nama_aset"),
                            rs.getString("merk"),
                            rs.getInt("tahun"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Gagal terhubung atau menjalankan kueri SQL:");
            e.printStackTrace();
        }
    }
}