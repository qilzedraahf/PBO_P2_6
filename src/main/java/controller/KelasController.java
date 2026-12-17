/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package controller;

import config.Koneksi;
import model.Kelas;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KelasController {

    // Menampilkan semua data kelas
    public List<Kelas> getAllKelas() {
        List<Kelas> daftar = new ArrayList<>();

        String sql = "SELECT * FROM kelas";

        try (Connection conn = Koneksi.getConnection()) {
            if (conn == null) {
                return daftar;
            }
            try (Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                while (rs.next()) {
                    daftar.add(new Kelas(
                        rs.getInt("id_kelas"),
                        rs.getString("nama_kelas")
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil data: " + e.getMessage());
        }

        return daftar;
    }

    // Menambahkan data kelas
    public boolean tambahKelas(String namaKelas) {
        String sql = "INSERT INTO kelas (nama_kelas) VALUES (?)";

        try (Connection conn = Koneksi.getConnection()) {
            if (conn == null) {
                return false;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, namaKelas);
                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal menambah kelas: " + e.getMessage());
            return false;
        }
    }

    // Mengubah data kelas
    public boolean ubahKelas(int idKelas, String namaKelas) {
        String sql = "UPDATE kelas SET nama_kelas = ? WHERE id_kelas = ?";

        try (Connection conn = Koneksi.getConnection()) {
            if (conn == null) {
                return false;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, namaKelas);
                ps.setInt(2, idKelas);
                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengubah kelas: " + e.getMessage());
            return false;
        }
    }

    // Menghapus data kelas
    public boolean hapusKelas(int idKelas) {
        String sql = "DELETE FROM kelas WHERE id_kelas = ?";

        try (Connection conn = Koneksi.getConnection()) {
            if (conn == null) {
                return false;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, idKelas);
                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal menghapus kelas: " + e.getMessage());
            return false;
        }
    }
}
