package com.example.miniproject;

public class Buku {
    //Atribut
    String isbn;
    String judul;
    String pengarang;
    boolean statusDipinjam;

    //Construktor
    public Buku (String isbn, String judul, String pengarang) {
        this.isbn = isbn;
        this.judul = judul;
        this.pengarang = pengarang;
        this.statusDipinjam = false;
    }
}
