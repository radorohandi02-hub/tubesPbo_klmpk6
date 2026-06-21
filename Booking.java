/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Sonic Pratama
 */
public class Booking {

    private String layanan;
    private String nama;
    private String nim;
    private String dokter;
    private String tanggal;
    private String jam;

    public Booking(
            String layanan,
            String nama,
            String nim,
            String dokter,
            String tanggal,
            String jam) {

        this.layanan = layanan;
        this.nama = nama;
        this.nim = nim;
        this.dokter = dokter;
        this.tanggal = tanggal;
        this.jam = jam;
    }

    public String getLayanan() {
        return layanan;
    }

    public String getNama() {
        return nama;
    }

    public String getNim() {
        return nim;
    }

    public String getDokter() {
        return dokter;
    }

    public String getTanggal() {
        return tanggal;
    }

    public String getJam() {
        return jam;
    }
}
