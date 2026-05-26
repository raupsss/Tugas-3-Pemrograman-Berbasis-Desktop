import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Menu pengelolaMenu = new Menu();
        Pesanan pesananPelanggan = new Pesanan();

        // Memuat data dari file saat aplikasi dimulai
        pengelolaMenu.muatMenuDariFile("menu.txt");

        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n=== SISTEM MANAJEMEN RESTORAN ===");
            System.out.println("1. Tambah Item Menu");
            System.out.println("2. Tampilkan Menu Restoran");
            System.out.println("3. Terima Pesanan");
            System.out.println("4. Hitung & Tampilkan Struk");
            System.out.println("5. Keluar Aplikasi");
            System.out.print("Pilih menu (1-5): ");

            String pilihan = scanner.nextLine();

            switch (pilihan) {
                case "1":
                    System.out.print("Tipe Item (1=Makanan, 2=Minuman, 3=Diskon): ");
                    String tipe = scanner.nextLine();
                    System.out.print("Nama Item: ");
                    String nama = scanner.nextLine();
                    System.out.print("Kategori (Utama/Penutup/Promo dsb): ");
                    String kategori = scanner.nextLine();

                    if (tipe.equals("1") || tipe.equals("2")) {
                        System.out.print("Harga: Rp");
                        double harga = Double.parseDouble(scanner.nextLine());
                        if (tipe.equals("1")) {
                            System.out.print("Jenis Makanan (Goreng/Kuah dsb): ");
                            String jenis = scanner.nextLine();
                            pengelolaMenu.tambahItem(new Makanan(nama, harga, kategori, jenis));
                        } else {
                            System.out.print("Jenis Minuman (Panas/Dingin dsb): ");
                            String jenis = scanner.nextLine();
                            pengelolaMenu.tambahItem(new Minuman(nama, harga, kategori, jenis));
                        }
                    } else if (tipe.equals("3")) {
                        System.out.print("Persentase Diskon (Contoh 0.1 untuk 10%): ");
                        double diskon = Double.parseDouble(scanner.nextLine());
                        pengelolaMenu.tambahItem(new Diskon(nama, kategori, diskon));
                    } else {
                        System.out.println("Tipe tidak valid!");
                    }
                    // Simpan otomatis ke file setiap ada perubahan
                    pengelolaMenu.simpanMenuKeFile("menu.txt");
                    break;

                case "2":
                    pengelolaMenu.tampilkanSemuaMenu();
                    break;

                case "3":
                    pengelolaMenu.tampilkanSemuaMenu();
                    System.out.print("Ketik nama menu yang ingin dipesan: ");
                    String namaPesanan = scanner.nextLine();
                    try {
                        // Exception Handling (Poin 7) beraksi di sini
                        MenuItem itemDipesan = pengelolaMenu.cariItem(namaPesanan);
                        pesananPelanggan.tambahPesanan(itemDipesan);
                    } catch (ItemNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case "4":
                    pesananPelanggan.cetakStruk();
                    pesananPelanggan.simpanStrukKeFile("struk_pesanan.txt");
                    // Reset pesanan setelah struk dicetak
                    pesananPelanggan = new Pesanan();
                    break;

                case "5":
                    System.out.println("Menyimpan data dan keluar dari program. Terima kasih!");
                    pengelolaMenu.simpanMenuKeFile("menu.txt");
                    isRunning = false;
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia, coba lagi.");
            }
        }
        scanner.close();
    }
}