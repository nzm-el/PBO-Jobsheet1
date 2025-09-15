package praktikumdemo;

class KipasAngin {
    int kecepatan;
    String warna;

    KipasAngin(int kecepatan, String warna) {
        this.kecepatan = kecepatan;
        this.warna = warna;
    }

    void nyalakan() {
        System.out.println("Kipas angin dinyalakan.");
    }

    void matikan() {
        System.out.println("Kipas angin dimatikan.");
    }

    void aturKecepatan(int kecepatan) {
        this.kecepatan = kecepatan;
        System.out.println("Kecepatan kipas diatur ke level " + kecepatan);
    }

    void cetakInfo() {
        System.out.println("Warna: " + warna + "\nKecepatan: " + kecepatan);
    }
}