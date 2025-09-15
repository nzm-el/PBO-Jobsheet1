package praktikumdemo;

class Lampu {
    int watt;
    String warna;

    Lampu(int watt, String warna) {
        this.watt = watt;
        this.warna = warna;
    }

    void nyalakan() {
        System.out.println("Lampu dinyalakan.");
    }

    void matikan() {
        System.out.println("Lampu dimatikan.");
    }

    void cetakInfo() {
        System.out.println("Watt: " + watt + ", Warna: " + warna);
    }
}