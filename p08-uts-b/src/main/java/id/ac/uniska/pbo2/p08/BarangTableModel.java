/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
// Nama: Nuriatun Syalma
// NPM: 2410010128
package id.ac.uniska.pbo2.p08;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author ASUS
 */
public class BarangTableModel extends AbstractTableModel {
    private static final String[] KOLOM = {
        "Nama Barang", "Kategori", "Harga", "Jumlah", "Subtotal"
    };
    private static final long BATAS_DISKON = 100_000L;

    private final List<Barang> daftar = new ArrayList<>();

    public void tambah(Barang barang) {
        daftar.add(barang);
        int indeks = daftar.size() - 1;
        fireTableRowsInserted(indeks, indeks);
    }

    public boolean sudahAda(String namaBarang) {
        for (Barang b : daftar) {
            if (b.getNama().equalsIgnoreCase(namaBarang)) {
                return true;
            }
        }
        return false;
    }

    public long getTotal() {
        long total = 0;
        for (Barang b : daftar) {
            total += b.getSubtotal();
        }
        return total;
    }

    public long getDiskon() {
        long total = getTotal();
        if (total >= BATAS_DISKON) {
            return total / 10L; // 10% dibulatkan ke bawah
        }
        return 0L;
    }

    public long getBayar() {
        return getTotal() - getDiskon();
    }

    public static String formatRupiah(long nilai) {
        NumberFormat nf = NumberFormat.getIntegerInstance(Locale.forLanguageTag("id-ID"));
        return "Rp" + nf.format(nilai);
    }

    @Override
    public int getRowCount() {
        return daftar.size();
    }

    @Override
    public int getColumnCount() {
        return KOLOM.length;
    }

    @Override
    public String getColumnName(int column) {
        return KOLOM[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Barang b = daftar.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> b.getNama();
            case 1 -> b.getKategori().toString();
            case 2 -> formatRupiah(b.getHarga());
            case 3 -> b.getJumlah();
            case 4 -> formatRupiah(b.getSubtotal());
            default -> "";
        };
    }
}