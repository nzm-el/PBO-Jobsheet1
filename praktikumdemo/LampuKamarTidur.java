package praktikumdemo;

class LampuKamarTidur extends Lampu {
    String modeLampu;
    int tingkatKecerahan;

    LampuKamarTidur(int watt, String warna, String modeLampu, int tingkatKecerahan) {
        super(watt, warna);
        this.modeLampu = modeLampu;
        this.tingkatKecerahan = tingkatKecerahan;
    }

    void aturKecerahan(int tingkat) {
        this.tingkatKecerahan = tingkat;
        System.out.println("Kecerahan lampu kamar tidur diatur ke level " + tingkat);
    }

    void ubahMode(String mode) {
        this.modeLampu = mode;
        System.out.println("Mode lampu kamar tidur diubah menjadi " + mode);
    }

    void cetakInfo() {
        super.cetakInfo();
        System.out.println("Mode: " + modeLampu + "\nKecerahan: " + tingkatKecerahan);
    }
}