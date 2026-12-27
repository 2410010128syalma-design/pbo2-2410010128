/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
// Nama: Nuriatun Syalma
// NPM: 2410010128
package id.ac.uniska.pbo2.p08;

/**
 *
 * @author ASUS
 */
public class Barang {
    private final String nama;
    private final Kategori kategori;
    private final int harga;
    private final int jumlah;

    public Barang(String nama, Kategori kategori, int harga, int jumlah) {
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
        this.jumlah = jumlah;
    }

    public String getNama() {
        return nama;
    }

    public Kategori getKategori() {
        return kategori;
    }

    public int getHarga() {
        return harga;
    }

    public int getJumlah() {
        return jumlah;
    }

    public long getSubtotal() {
        return (long) harga * jumlah;
    }
}

