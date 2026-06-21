/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Sonic Pratama
 */
public class Pasien {

    private String namaPasien;
    private String nimPasien;
    private String jenisLayanan;

    public Pasien(
            String namaPasien,
            String nimPasien,
            String jenisLayanan) {

        this.namaPasien = namaPasien;
        this.nimPasien = nimPasien;
        this.jenisLayanan = jenisLayanan;
    }

    public String getNamaPasien() {
        return namaPasien;
    }

    public String getNimPasien() {
        return nimPasien;
    }

    public String getJenisLayanan() {
        return jenisLayanan;
    }
}
