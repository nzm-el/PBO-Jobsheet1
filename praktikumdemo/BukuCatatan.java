package praktikumdemo;

class BukuCatatan extends Buku {
    int jumlahHalaman;
    String warnaSampul;

    BukuCatatan(String judul, String penulis, int jumlahHalaman, String warnaSampul) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
        this.warnaSampul = warnaSampul;
    }

    void tulisCatatan(String isi) {
        System.out.println("Menulis catatan: " + isi);
    }

    void hapusCatatan() {
        System.out.println("Catatan dihapus.");
    }

    @Override
    void cetakInfo() {
        super.cetakInfo();
        System.out.println("Halaman: " + jumlahHalaman + "\nSampul: " + warnaSampul);
    }
}