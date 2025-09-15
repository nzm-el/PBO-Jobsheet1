package praktikumdemo;

public class PraktikumDemo {
    public static void main(String[] args) {
        Laptop laptop1 = new Laptop("Asus", 16);
        LampuKamarTidur lampuKamarTidur1 = new LampuKamarTidur(40, "Kuning", "Tidur", 5);
        BukuCatatan bukuCatatan1 = new BukuCatatan("Catatan Harian", "Siti", 100, "Biru");
        KipasAngin kipas1 = new KipasAngin(3, "Merah");

        laptop1.hidupkan();
        laptop1.cetakInfo();
        laptop1.matikan();
        System.out.println("\n");

        lampuKamarTidur1.nyalakan();
        lampuKamarTidur1.cetakInfo();
        lampuKamarTidur1.aturKecerahan(7);
        lampuKamarTidur1.ubahMode("Baca");
        lampuKamarTidur1.matikan();
        System.out.println("\n");

        bukuCatatan1.buka();
        bukuCatatan1.cetakInfo();
        bukuCatatan1.tulisCatatan("Belajar Polimorfisme");
        bukuCatatan1.hapusCatatan();
        bukuCatatan1.tutup();
        System.out.println("\n");

        kipas1.nyalakan();
        kipas1.cetakInfo();
        kipas1.aturKecepatan(2);
        kipas1.matikan();

    }
}