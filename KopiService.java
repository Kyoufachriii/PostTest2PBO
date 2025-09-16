/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import java.util.ArrayList;
import model.Kopi;

/**
 *
 * @author fachr
 */
public class KopiService {
  private ArrayList<Kopi> daftarKopi = new ArrayList<>();

    public KopiService() {
        tambahKopi(new Kopi("Kopi Gayo", "Aceh", "Arabika", "Sedang", "Floral"));
        tambahKopi(new Kopi("Kopi Lintong", "Sumatera Utara", "Arabika", "Sedang", "Spicy"));
        tambahKopi(new Kopi("Kopi Mandailing", "Sumatera Utara", "Arabika", "Rendah", "Herbal"));
        tambahKopi(new Kopi("Kopi Sidikalang", "Sumatera Utara", "Arabika", "Rendah", "Nutty"));
        tambahKopi(new Kopi("Kopi Toraja", "Sulawesi Selatan", "Arabika", "Tinggi", "Earthy"));
        tambahKopi(new Kopi("Kopi Kalosi", "Sulawesi Selatan", "Arabika", "Sedang", "Caramel"));
        tambahKopi(new Kopi("Kopi Kintamani", "Bali", "Arabika", "Tinggi", "Fruity"));
        tambahKopi(new Kopi("Kopi Bajawa", "Flores, NTT", "Arabika", "Sedang", "Chocolate"));
        tambahKopi(new Kopi("Kopi Manggarai", "Flores, NTT", "Arabika", "Sedang", "Spicy"));
        tambahKopi(new Kopi("Kopi Papua Wamena", "Papua", "Arabika", "Tinggi", "Floral Fruity"));
        tambahKopi(new Kopi("Kopi Papua Amungme", "Papua", "Arabika", "Sedang", "Herbal"));
        tambahKopi(new Kopi("Kopi Jawa Preanger", "Jawa Barat", "Arabika", "Sedang", "Citrus"));
        tambahKopi(new Kopi("Kopi Ijen Raung", "Jawa Timur", "Arabika", "Tinggi", "Smoky"));
        tambahKopi(new Kopi("Kopi Malabar", "Jawa Barat", "Arabika", "Sedang", "Chocolatey"));
    }
    
    // Tambah data kopi
    public void tambahKopi(Kopi kopi) {
        daftarKopi.add(kopi);
    }

    // Tampilkan semua data kopi
    public void tampilkanKopi() {
        if (daftarKopi.isEmpty()) {
            System.out.println("Belum ada data kopi.");
            return;
        }
        System.out.printf("%-4s %-20s %-20s %-10s %-10s %-15s\n",
                "No", "Nama Kopi", "Asal", "Jenis", "Keasaman", "Aroma");
        System.out.println("--------------------------------------------------------------------------------");
        for (int i = 0; i < daftarKopi.size(); i++) {
            Kopi k = daftarKopi.get(i);
            System.out.printf("%-4d %-20s %-20s %-10s %-10s %-15s\n",
                    (i + 1), k.getNama(), k.getAsal(),
                    k.getJenis(), k.getKeasaman(), k.getAroma());
        }
    }

    // Ubah data kopi
    public void ubahKopi(int index, Kopi kopiBaru) {
        if (index >= 0 && index < daftarKopi.size()) {
            daftarKopi.set(index, kopiBaru);
            System.out.println("Data kopi berhasil diubah!");
        } else {
            System.out.println("Nomor kopi tidak valid.");
        }
    }

    // Hapus data kopi
    public void hapusKopi(int index) {
        if (index >= 0 && index < daftarKopi.size()) {
            daftarKopi.remove(index);
            System.out.println("Data kopi berhasil dihapus!");
        } else {
            System.out.println("Nomor kopi tidak valid.");
        }
    }

    // Getter daftar kopi
    public ArrayList<Kopi> getDaftarKopi() {
        return daftarKopi;
    }
    
    public boolean isEmpty() {
        return daftarKopi.isEmpty();
    }

    public int size() {
        return daftarKopi.size();
    }
    
public void cariKopi(int kriteria, String keyword) {
    if (daftarKopi.isEmpty()) {
        System.out.println("Belum ada data kopi.");
        return;
    }

    System.out.println("\nHasil Pencarian Kopi:");
    boolean found = false;

    System.out.printf("%-4s %-20s %-20s %-10s %-10s %-15s\n",
            "No", "Nama Kopi", "Asal", "Jenis", "Keasaman", "Aroma");
    System.out.println("--------------------------------------------------------------------------------");

    for (int i = 0; i < daftarKopi.size(); i++) {
        Kopi k = daftarKopi.get(i);
        boolean match = false;

        switch (kriteria) {
            case 1: // Nama
                match = k.getNama().toLowerCase().contains(keyword.toLowerCase());
                break;
            case 2: // Asal
                match = k.getAsal().toLowerCase().contains(keyword.toLowerCase());
                break;
            case 3: // Aroma
                match = k.getAroma().toLowerCase().contains(keyword.toLowerCase());
                break;
        }

        if (match) {
            System.out.printf("%-4d %-20s %-20s %-10s %-10s %-15s\n",
                    (i + 1), k.getNama(), k.getAsal(),
                    k.getJenis(), k.getKeasaman(), k.getAroma());
            found = true;
        }
    }

    if (!found) {
        System.out.println("Tidak ditemukan kopi dengan kriteria tersebut.");
    }
}
}
