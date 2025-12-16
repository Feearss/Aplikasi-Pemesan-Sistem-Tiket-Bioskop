/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class TiketMember extends TiketBioskop {

    public TiketMember(String judulFilm, String studio) {
        super(judulFilm, studio, 35000);
    }

    @Override
    public double hitungHarga() {
        return hargaDasar * 0.9; // Diskon 10%
    }
}
