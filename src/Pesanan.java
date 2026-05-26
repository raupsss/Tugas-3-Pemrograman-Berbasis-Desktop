import java.io.*;
import java.util.ArrayList;

public class Pesanan {
    private ArrayList<MenuItem> daftarPesanan;

    public Pesanan() {
        daftarPesanan = new ArrayList<>();
    }

    public void tambahPesanan(MenuItem item) {
        daftarPesanan.add(item);
        System.out.println(item.getNama() + " berhasil ditambahkan ke pesanan.");
    }

    public double hitungTotal() {
        double total = 0;
        double totalDiskonPersen = 0;

        // Hitung total harga dasar dan kumpulkan persentase diskon
        for (MenuItem item : daftarPesanan) {
            total += item.getHarga();
            if (item instanceof Diskon) {
                totalDiskonPersen += ((Diskon) item).getDiskon();
            }
        }

        // Terapkan diskon
        double potongan = total * totalDiskonPersen;
        return total - potongan;
    }

    public void cetakStruk() {
        System.out.println("\n==================================");
        System.out.println("          STRUK PESANAN");
        System.out.println("==================================");
        for (MenuItem item : daftarPesanan) {
            if (!(item instanceof Diskon)) {
                System.out.println(item.getNama() + "\t\tRp" + item.getHarga());
            } else {
                System.out.println("PROMO: " + item.getNama() + "\t\t-" + (((Diskon)item).getDiskon()*100) + "%");
            }
        }
        System.out.println("----------------------------------");
        System.out.println("TOTAL BAYAR \t\tRp" + hitungTotal());
        System.out.println("==================================");
    }

    // Operasi I/O (Poin 9) - Menyimpan Struk
    public void simpanStrukKeFile(String fileName) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName, true))) { // Append mode
            writer.println("\n=== STRUK PESANAN ===");
            for (MenuItem item : daftarPesanan) {
                if (!(item instanceof Diskon)) {
                    writer.println(item.getNama() + " - Rp" + item.getHarga());
                } else {
                    writer.println("PROMO: " + item.getNama() + " (-" + (((Diskon)item).getDiskon()*100) + "%)");
                }
            }
            writer.println("TOTAL BAYAR: Rp" + hitungTotal());
            writer.println("=====================");
            System.out.println("Struk berhasil dicetak ke file " + fileName);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan struk: " + e.getMessage());
        }
    }
}