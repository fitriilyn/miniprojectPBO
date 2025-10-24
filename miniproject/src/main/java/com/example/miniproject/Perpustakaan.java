package com.example.miniproject;
import java.util.ArrayList;

public class Perpustakaan {
    //Atribut
    String nama;
    ArrayList<Buku> koleksiBuku;
    ArrayList<String> daftarPeminjaman;

    //Construktor
    public Perpustakaan (String nama) {
        this.nama = nama;
    //Inisialisasi ArrayList agar bisa digunakan
    this.koleksiBuku = new ArrayList<>();
    this.daftarPeminjaman = new ArrayList<>();
    }

    //Method menambahkan buku ke koleksi
    public void tambahBuku (Buku buku) {
        this.koleksiBuku.add(buku);
        System.out.println("Buku: " + buku.judul + " berhasil ditambahkan");
    }

    //method mencari buku berdasarkan ISBN
    public Buku cariBuku (String isbn) {
        //melakukan perulangan diseluruh koleksiBuku
        for (Buku buku : koleksiBuku) {
            //karena tidak ada getter jadi diakses langsung
            if (buku.isbn.equals(isbn)) {
                return buku; //jika objek ditemukan
            }
        }
        return null; //jika buku tidak ditemukan
    }

    //Logika peminjaman
    public void pinjamBuku (String idAnggota, String isbn) {
        Buku bukuYangDicari = cariBuku(isbn);
        //jika buku tidak ditemukan
        if (bukuYangDicari == null) {
            System.out.println("Peminjaman tidak berhasil : Buku tidak ditemukan");
            return;
        }
        //jika buku sedang dipinjam
        if (bukuYangDicari.statusDipinjam == true) {
            System.out.println("Peminjaman tidak berhasil : Buku " + bukuYangDicari.judul + " Sedang Dipinjam");
            return;
        }
        //peminjaman berhasil
        bukuYangDicari.statusDipinjam = true;
        //menambahkan log
        String log = idAnggota + " - " + bukuYangDicari.judul;
        this.daftarPeminjaman.add(log);
        System.out.println("Peminjaman berhasil : Anggota " + idAnggota + " meminjam buku " + bukuYangDicari.judul + ".");
    }

    //menampilkan semua buku
    public void  tampilkanKoleksiBuku() {
        System.out.println("\n--- KOLEKSI BUKU PERPUSTAKAAN " + this.nama.toUpperCase() + "---");
        if (koleksiBuku.isEmpty()) {
            System.out.println("Koleksi buku kosong");
            return;
        }
        for (Buku buku : koleksiBuku) {
            //tentukan status
            String status = buku.statusDipinjam ? "Dipinjam" : "Tersedia";
            //tampilkan detail
            System.out.println(
                    "ISBN: " + buku.isbn + "| Judul: " + buku.judul + "| Pengarang: " + buku.pengarang + "| Status: " + status);
        }
    }

    //menampilkan log peminjaman
    public void tampilkanLogPeminjaman () {
        System.out.println("\n--- LOG PEMINJAMAN BUKU ---");
        if (daftarPeminjaman.isEmpty()) {
            System.out.println("Belum ada riwayat peminjaman.");
            return;
        }
        //melakukan perulangan di ArrayList daftarPeminjaman
        for (String log : daftarPeminjaman) {
            System.out.println(" - " + log);
        }
    }
}
