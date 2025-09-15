package praktikumdemo;

class Laptop {
    String merk;
    int ram;

    Laptop(String merk, int ram) {
        this.merk = merk;
        this.ram = ram;
    }

    void hidupkan() {
        System.out.println("Laptop " + merk + " dinyalakan.");
    }

    void matikan() {
        System.out.println("Laptop " + merk + " dimatikan.");
    }

    void cetakInfo() {
        System.out.println("Merk: " + merk + "\nRAM: " + ram + "GB");
    }
}