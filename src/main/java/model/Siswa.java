/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package model;

public class Siswa {

    private String nis;
    private String namaSiswa;
    private String jenisKelamin;
    private String alamat;
    private int idKelas;

    public Siswa(String nis, String namaSiswa,
                 String jenisKelamin, String alamat, int idKelas) {
        this.nis = nis;
        this.namaSiswa = namaSiswa;
        this.jenisKelamin = jenisKelamin;
        this.alamat = alamat;
        this.idKelas = idKelas;
    }

    public String getNis() {
        return nis;
    }

    public String getNamaSiswa() {
        return namaSiswa;
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public String getAlamat() {
        return alamat;
    }

    public int getIdKelas() {
        return idKelas;
    }
}
