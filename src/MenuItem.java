// Kelas Abstrak (Poin 1)
public abstract class MenuItem {
    // Encapsulation (Poin 6): Atribut dibuat private
    private String nama;
    private double harga;
    private String kategori;

    public MenuItem(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // Abstract method yang harus diimplementasikan subclass
    public abstract void tampilMenu();

    // Getter dan Setter untuk Encapsulation
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }

    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }
}