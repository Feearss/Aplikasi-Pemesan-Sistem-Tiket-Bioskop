/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class TiketVVIP extends TiketBioskop {

    public TiketVVIP(String judulFilm, String studio) {
        super(judulFilm, studio, 75000);
    }

    @Override
    public double hitungHarga() {
        return hargaDasar;
    }
}
