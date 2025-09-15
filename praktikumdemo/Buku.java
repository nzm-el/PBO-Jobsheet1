package praktikumdemo;

class Buku {
    String judul;
    String penulis;

    Buku(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    void buka() {
        System.out.println("Buku " + judul + " dibuka.");
    }

    void tutup() {
        System.out.println("Buku " + judul + " ditutup.");
    }

    void cetakInfo() {
        System.out.println("Judul: " + judul + ", Penulis: " + penulis);
    }
}