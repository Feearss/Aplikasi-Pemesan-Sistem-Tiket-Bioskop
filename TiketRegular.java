/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class TiketRegular extends TiketBioskop {

    public TiketRegular(String judulFilm, String studio) {
        super(judulFilm, studio, 35000);
    }

    @Override
    public double hitungHarga() {
        return hargaDasar;
    }
}
