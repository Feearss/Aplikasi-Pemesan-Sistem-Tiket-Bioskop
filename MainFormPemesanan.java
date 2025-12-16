/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */


import javax.swing.*;
import java.awt.Font;


public class MainFormPemesanan extends JFrame {

    JComboBox<String> cbFilm, cbTiket;
    JTextField txtJumlah;
    JTextArea txtOutput;
    JButton btnHitung;

    public MainFormPemesanan() {
        setTitle("Sistem Pemesanan Tiket Bioskop");
        setSize(450, 550);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel lblFilm = new JLabel("Pilih Film:");
        lblFilm.setBounds(20, 20, 100, 25);
        add(lblFilm);

        cbFilm = new JComboBox<>(new String[]{
            "Avengers", "Spiderman", "Interstellar"
        });
        cbFilm.setBounds(150, 20, 250, 25);
        add(cbFilm);

        JLabel lblTiket = new JLabel("Jenis Tiket:");
        lblTiket.setBounds(20, 60, 100, 25);
        add(lblTiket);

        cbTiket = new JComboBox<>(new String[]{
            "Regular", "VIP", "VVIP", "Pelajar", "Member"
        });
        cbTiket.setBounds(150, 60, 250, 25);
        add(cbTiket);

        JLabel lblJumlah = new JLabel("Jumlah Tiket:");
        lblJumlah.setBounds(20, 100, 100, 25);
        add(lblJumlah);

        txtJumlah = new JTextField();
        txtJumlah.setBounds(150, 100, 250, 25);
        add(txtJumlah);

        btnHitung = new JButton("Hitung Total");
        btnHitung.setBounds(150, 140, 250, 30);
        add(btnHitung);

        txtOutput = new JTextArea();
        txtOutput.setBounds(20, 190, 380, 250);
        txtOutput.setEditable(false);
        txtOutput.setFont(new Font("Monospaced",Font.BOLD,16));
        add(txtOutput);

        btnHitung.addActionListener(e -> prosesHitung());
    }

    private void prosesHitung() {
        String film = cbFilm.getSelectedItem().toString();
        String jenis = cbTiket.getSelectedItem().toString();
        int jumlah = Integer.parseInt(txtJumlah.getText());

        TiketBioskop tiket = null;

   

        switch (jenis) {
    case "Regular":
        tiket = new TiketRegular(cbFilm.getSelectedItem().toString(), "Studio 1");
        break;
    case "VIP":
        tiket = new TiketVIP(cbFilm.getSelectedItem().toString(), "Studio 2");
        break;
    case "VVIP":
        tiket = new TiketVVIP(cbFilm.getSelectedItem().toString(), "Studio 3");
        break;
    case "Pelajar":
        tiket = new TiketPelajar(cbFilm.getSelectedItem().toString(), "Studio 1");
        break;
    case "Member":
        tiket = new TiketMember(cbFilm.getSelectedItem().toString(), "Studio 1");
        break;
}

double harga = tiket.hitungHarga();
double total = harga * jumlah;

        txtOutput.setText(
            "Film        : " + film +
            "\nJenis Tiket : " + jenis +
            "\nHarga Tiket : Rp " + harga +
            "\nJumlah      : " + jumlah +
            "\n---------------------------" +
            "\nTotal Bayar : Rp " + total
        );
    }

    public static void main(String[] args) {
        new MainFormPemesanan().setVisible(true);
    }
}

