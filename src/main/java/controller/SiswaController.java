/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package controller;

import config.Koneksi;
import model.Siswa;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SiswaController {

    // Menampilkan seluruh data siswa
    public List<Siswa> getAllSiswa() {
        List<Siswa> daftar = new ArrayList<>();

        String sql = "SELECT * FROM siswa";

        try (Connection conn = Koneksi.getConnection()) {
            if (conn == null) {
                return daftar;
            }
            try (Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                while (rs.next()) {
                    daftar.add(new Siswa(
                        rs.getString("nis"),
                        rs.getString("nama_siswa"),
                        rs.getString("jenis_kelamin"),
                        rs.getString("alamat"),
                        rs.getInt("id_kelas")
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil data siswa: " + e.getMessage());
        }

        return daftar;
    }

    // Menambahkan siswa
    public boolean tambahSiswa(Siswa siswa) {
        String sql = "INSERT INTO siswa "
                + "(nis, nama_siswa, jenis_kelamin, alamat, id_kelas) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Koneksi.getConnection()) {
            if (conn == null) {
                return false;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, siswa.getNis());
                ps.setString(2, siswa.getNamaSiswa());
                ps.setString(3, siswa.getJenisKelamin());
                ps.setString(4, siswa.getAlamat());
                ps.setInt(5, siswa.getIdKelas());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal menambah siswa: " + e.getMessage());
            return false;
        }
    }

    // Mengubah data siswa
    public boolean ubahSiswa(Siswa siswa) {
        String sql = "UPDATE siswa SET nama_siswa=?, "
                + "jenis_kelamin=?, alamat=?, id_kelas=? WHERE nis=?";

        try (Connection conn = Koneksi.getConnection()) {
            if (conn == null) {
                return false;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, siswa.getNamaSiswa());
                ps.setString(2, siswa.getJenisKelamin());
                ps.setString(3, siswa.getAlamat());
                ps.setInt(4, siswa.getIdKelas());
                ps.setString(5, siswa.getNis());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengubah siswa: " + e.getMessage());
            return false;
        }
    }

    // Menghapus data siswa
    public boolean hapusSiswa(String nis) {
        String sql = "DELETE FROM siswa WHERE nis=?";

        try (Connection conn = Koneksi.getConnection()) {
            if (conn == null) {
                return false;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, nis);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal menghapus siswa: " + e.getMessage());
            return false;
        }
    }
}
