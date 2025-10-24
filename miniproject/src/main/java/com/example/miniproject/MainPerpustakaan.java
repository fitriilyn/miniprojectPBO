package com.example.miniproject;

public class MainPerpustakaan {
    public  static void main(String [] args) {
        //Objek perpustakaan (objek utama)
        Perpustakaan kampus = new Perpustakaan("UNIVERSITAS TEKNOLOGI BANDUNG");

        //Objek buku dan tambahkan ke koleksi
        Buku buku1 = new Buku("978-602-03-3295-8", "Filosofi Teras", "Henry Manampiring");
        Buku buku2 = new Buku("978-602-06-6552-2", "Atomic Habits", "James Clear");
        Buku buku3 = new Buku("978-979-91-0677-1", "Bumi Manusia", "Pramoedya Anantya Toer");

        kampus.tambahBuku(buku1);
        kampus.tambahBuku(buku2);
        kampus.tambahBuku(buku3);

        //menampilkan koleksi awal
        kampus.tampilkanKoleksiBuku();

        //melakukan aksi peminjaman
        System.out.println("\n=== AKSI PEMINJAMAN ===");

        //aksi berhasil
        kampus.pinjamBuku("A001", "978-602-06-6552-2");
        kampus.pinjamBuku("A002", "978-979-91-0677-1");
        kampus.pinjamBuku("A005", "978-602-03-3295-8");

        //aksi gagal (buku sudah dipinjam)
        kampus.pinjamBuku("A003", "978-602-06-6552-2");
        kampus.pinjamBuku("A006", "978-602-03-3295-8");

        //aksi gagal (buku tidak ada dikoleksi)
        kampus.pinjamBuku("A004", "111-222-333-444-5");

        //tampilkan koleksi buku setelah peminjaman
        kampus.tampilkanKoleksiBuku();

        //tampilkan log peminjaman
        kampus.tampilkanLogPeminjaman();
    }
}
