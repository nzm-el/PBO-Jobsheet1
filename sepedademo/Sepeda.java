public class Sepeda {
    private String merek;
    private int gear, kecepatan;

    public Sepeda() {
    }

    public Sepeda(String merek, int gear) {
        this.merek = merek;
        this.gear = gear;
        this.kecepatan = 0;
    }

    public void setMerek(String newValue) {
        this.merek = newValue;
    }

    public void gantiGear(int newValue) {
        this.gear = newValue;
    }

    public void tambahKecepatan(int increment) {
        this.kecepatan += increment;
    }

    public void rem(int decrement) {
        this.kecepatan -= decrement;
    }

    public void cetakStatus(){
        System.out.println("Merek: " + merek);
        System.out.println("Kecepatan: " + kecepatan);
        System.out.println("Gear: " + gear);
    }

}