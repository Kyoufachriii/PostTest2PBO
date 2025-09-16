/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.kopi;

import java.util.ArrayList;
import java.util.Scanner;
import model.Kopi;
import service.KopiService;

/**
 *
 * @author fachr
 */
public class KopiNusantara {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        KopiService service = new KopiService();


        int pilihan;
        do {
            System.out.println("\n============      KataKopi      =============");
            System.out.println("===     Selamat Datang Di KataKopiii      ===");
            System.out.println("Ini Dia Fitur-Fitur Yang Ada Di KataKopiii");
            System.out.println("1. Tambah Kopi");
            System.out.println("2. Lihat Daftar Kopi");
            System.out.println("3. Ubah Data Kopi");
            System.out.println("4. Hapus Data Kopi");
            System.out.println("5. Cari Kopi");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.println("--   Wahh Kamu Mau Nambah Data Kopi Baruu?   --");
                    System.out.println("---           Isi Yang Benar Yaaa           ---");
                    int kosongCounter = 0;
                    String nama = "";
                    while (nama.isEmpty()) {
                        System.out.print("Masukkan nama kopi: ");
                        nama = input.nextLine().trim();
                        if (nama.isEmpty()) {
                            kosongCounter++;
                            if (kosongCounter == 2) {
                                System.out.println("DibiLang gabole kosong kocak");
                                break;
                            }
                            System.out.println("Inputannya gabole kosong ya");
                        }
                    }
                    if (nama.isEmpty()) break;

                    System.out.print("Masukkan asal kopi: ");
                    String asal = input.nextLine();

                    String jenis;
                    while (true) {
                        System.out.print("Masukkan jenis kopi (Arabika/Robusta/Liberika): ");
                        jenis = input.nextLine().trim();
                        if (jenis.equalsIgnoreCase("Arabika") ||
                            jenis.equalsIgnoreCase("Robusta") ||
                            jenis.equalsIgnoreCase("Liberika")) break;
                        System.out.println("Jenis kopinya isi yang bener");
                    }

                    String asam;
                    while (true) {
                        System.out.print("Masukkan tingkat keasaman (Rendah/Sedang/Tinggi): ");
                        asam = input.nextLine().trim();
                        if (asam.equalsIgnoreCase("Rendah") ||
                            asam.equalsIgnoreCase("Sedang") ||
                            asam.equalsIgnoreCase("Tinggi")) break;
                        System.out.println("Isi yang bener ya");
                    }

                    System.out.print("Masukkan aroma kopi: ");
                    String aroma = input.nextLine();
                   System.out.println("\nYeay Kamu Berhasil Nambah Data Kopi Baruu");
                    service.tambahKopi(new Kopi(nama, asal, jenis, asam, aroma));
                

                case 2:
                    System.out.println("\n==== Daftar KataKopi ====");
                    System.out.println("\nIni Adalah Daftar Kopi Yang Ada Di Katakopiii");
                    System.out.println("\nKamu Mau Tau Tentang Kopi Apa Nihhh??");
                    System.out.println("\n     ");
                    service.tampilkanKopi();
                    break;

                case 3:
                    if (service.isEmpty()) {
                        System.out.println("Data kopi yang kamu masukin belum ada nih");
                        break;
                    }

                    service.tampilkanKopi();
                    System.out.print("Yakin Nihh Mau Ngubah Data Kopii? (y/n): ");
                    String konfirmasiUbah = input.nextLine().trim();
                    if (konfirmasiUbah.equalsIgnoreCase("n")) {
                        System.out.println("Dibatalin nih yee");
                        break;
                    }

                    System.out.print("Kopi Mana Yang Mau Kamu Ubah? (Masukkan Nomor Kopi): ");
                    int ubah = input.nextInt() - 1;
                    input.nextLine();

                    // Validasi input kosong max 2x
                    int percobaan = 0;
                    String nBaru = "";
                    while (nBaru.isEmpty()) {
                        System.out.print("Nama baru: ");
                        nBaru = input.nextLine().trim();
                        if (nBaru.isEmpty()) {
                            percobaan++;
                            if (percobaan >= 2) {
                                System.out.println("Inputannya gabole kosong");
                                break;
                            }
                            System.out.println("Gabole kosong kocak");
                        }
                    }
                    if (nBaru.isEmpty()) break; // keluar kalau gagal isi nama

                    percobaan = 0;
                    String aBaru = "";
                    while (aBaru.isEmpty()) {
                        System.out.print("Asal baru: ");
                        aBaru = input.nextLine().trim();
                        if (aBaru.isEmpty()) {
                            percobaan++;
                            if (percobaan >= 2) {
                                System.out.println("Inputannya gabole kosong");
                                break;
                            }
                            System.out.println("Gabole kosong");
                        }
                    }
                    if (aBaru.isEmpty()) break;

                    String jBaru;
                    while (true) {
                        System.out.print("Jenis baru (Arabika/Robusta/Liberika): ");
                        jBaru = input.nextLine().trim();
                        if (jBaru.equalsIgnoreCase("Arabika") ||
                            jBaru.equalsIgnoreCase("Robusta") ||
                            jBaru.equalsIgnoreCase("Liberika")) break;
                        System.out.println("Isi yang benar lah");
                    }

                    String kBaru;
                    while (true) {
                        System.out.print("Keasaman baru (Rendah/Sedang/Tinggi): ");
                        kBaru = input.nextLine().trim();
                        if (kBaru.equalsIgnoreCase("Rendah") ||
                            kBaru.equalsIgnoreCase("Sedang") ||
                            kBaru.equalsIgnoreCase("Tinggi")) break;
                        System.out.println("Tingkat keasamannya cuma rendah, sedang, dan tinggi, masukin yang benar ya");
                    }

                    percobaan = 0;
                    String arBaru = "";
                    while (arBaru.isEmpty()) {
                        System.out.print("Aroma baru: ");
                        arBaru = input.nextLine().trim();
                        if (arBaru.isEmpty()) {
                            percobaan++;
                            if (percobaan >= 2) {
                                System.out.println("Inputannya gabole kosong");
                                break;
                            }
                            System.out.println("gabole kosong kocak");
                        }
                    }
                    if (arBaru.isEmpty()) break;

                    service.ubahKopi(ubah, new Kopi(nBaru, aBaru, jBaru, kBaru, arBaru));
                    break;

                case 4:
                    service.tampilkanKopi();
                    System.out.print("Kamu Yakin Nihhh Mau Hapus Salah Satu Kopinyaaa?? (y/n): ");
                    String konfirmasi = input.nextLine();

                    if (konfirmasi.equalsIgnoreCase("y")) {
                        System.out.print("Masukkan nomor kopi yang mau kamu hapus: ");
                        int hapus = input.nextInt();
                        input.nextLine();
                        service.hapusKopi(hapus - 1);
                    } else {
                        System.out.println("Gajadi Nihhh? Pilih Menu Yang lain Aja");
                    }
                    break;
                    
                case 5:
                   
                if (service.isEmpty()) {
                        System.out.println("Data kopi ini belum adaa");
                        break;
                    }

                    int kriteria = 0;
                    int attempts = 0;
                    boolean aborted = false;

                    while (true) {
                        System.out.println("Cari kopi berdasarkan:");
                        System.out.println("1. Nama");
                        System.out.println("2. Asal");
                        System.out.println("3. Aroma");
                        System.out.print("Mau cari kopi berdasarkan apa nihh? (1/2/3): ");

                        String line = input.nextLine().trim();
                        try {
                            kriteria = Integer.parseInt(line);
                            if (kriteria >= 1 && kriteria <= 3) {
                                break; 
                            } else {
                                attempts++;
                                System.out.println("Pilihan harus 1, 2, atau 3!");
                            }
                        } catch (NumberFormatException e) {
                            attempts++;
                            System.out.println("Input harus berupa angka dan hanya angka 1, 2, dan 3 yaa");
                        }

                        if (attempts >= 3) {
                            System.out.println("Terlalu banyak percobaan tapi gada yang valid, coba lagi nanti");
                            aborted = true;
                            break;
                        }
                    }

                    if (aborted) break;

                    System.out.print("Masukkan kata kunci pencarian: ");
                    String keyword = input.nextLine().trim();

                    service.cariKopi(kriteria, keyword);
                    break;
            
                case 6:
                    System.out.println("Terima kasih telah mengunjungi KataKopiii");
                    break;

                default:
                    System.out.println("Pilihan mu ga valid");
            }
        } while (pilihan != 6);

        input.close();
    }
 }

