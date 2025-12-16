/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public abstract class TiketBioskop {
    protected String judulFilm;
    protected String studio;
    protected double hargaDasar;

    public TiketBioskop(String judulFilm, String studio, double hargaDasar) {
        this.judulFilm = judulFilm;
        this.studio = studio;
        this.hargaDasar = hargaDasar;
    }

    public abstract double hitungHarga();
}

