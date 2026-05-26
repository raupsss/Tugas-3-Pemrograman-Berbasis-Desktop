public class Diskon extends MenuItem {
    private double diskon; // dalam bentuk persentase, misal 0.10 untuk 10%

    public Diskon(String nama, String kategori, double diskon) {
        super(nama, 0, kategori); // Harga diskon diset 0 sebagai base
        this.diskon = diskon;
    }

    public double getDiskon() { return diskon; }

    @Override
    public void tampilMenu() {
        System.out.println("[Diskon] " + getNama() + " | Kat: " + getKategori() + " | Potongan: " + (diskon * 100) + "%");
    }
}