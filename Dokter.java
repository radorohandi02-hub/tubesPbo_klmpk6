/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Sonic Pratama
 */
public class Dokter {

    private String namaDokter;
    private String spesialis;
    private String jamPraktek;

    public Dokter(
            String namaDokter,
            String spesialis,
            String jamPraktek) {

        this.namaDokter = namaDokter;
        this.spesialis = spesialis;
        this.jamPraktek = jamPraktek;
    }

    public String getNamaDokter() {
        return namaDokter;
    }

    public String getSpesialis() {
        return spesialis;
    }

    public String getJamPraktek() {
        return jamPraktek;
    }
}
