import java.io.*;
import java.util.ArrayList;

public class Menu {
    private ArrayList<MenuItem> daftarMenu;

    public Menu() {
        daftarMenu = new ArrayList<>();
    }

    public void tambahItem(MenuItem item) {
        daftarMenu.add(item);
    }

    public void tampilkanSemuaMenu() {
        System.out.println("\n--- DAFTAR MENU RESTORAN ---");
        if (daftarMenu.isEmpty()) {
            System.out.println("Menu masih kosong.");
            return;
        }
        for (MenuItem item : daftarMenu) {
            item.tampilMenu(); // Polymorphism beraksi di sini
        }
    }

    public MenuItem cariItem(String nama) throws ItemNotFoundException {
        for (MenuItem item : daftarMenu) {
            if (item.getNama().equalsIgnoreCase(nama)) {
                return item;
            }
        }
        throw new ItemNotFoundException("Error: Item '" + nama + "' tidak ditemukan di daftar menu!");
    }

    // Operasi I/O (Poin 9) - Menyimpan Menu
    public void simpanMenuKeFile(String fileName) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (MenuItem item : daftarMenu) {
                if (item instanceof Makanan) {
                    writer.println("Makanan," + item.getNama() + "," + item.getHarga() + "," + item.getKategori() + "," + ((Makanan) item).getJenisMakanan());
                } else if (item instanceof Minuman) {
                    writer.println("Minuman," + item.getNama() + "," + item.getHarga() + "," + item.getKategori() + "," + ((Minuman) item).getJenisMinuman());
                } else if (item instanceof Diskon) {
                    writer.println("Diskon," + item.getNama() + "," + item.getHarga() + "," + item.getKategori() + "," + ((Diskon) item).getDiskon());
                }
            }
            System.out.println("Daftar menu berhasil disimpan ke " + fileName);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan file menu: " + e.getMessage());
        }
    }

    // Operasi I/O (Poin 9) - Memuat Menu
    public void muatMenuDariFile(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            daftarMenu.clear();
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals("Makanan")) {
                    tambahItem(new Makanan(parts[1], Double.parseDouble(parts[2]), parts[3], parts[4]));
                } else if (parts[0].equals("Minuman")) {
                    tambahItem(new Minuman(parts[1], Double.parseDouble(parts[2]), parts[3], parts[4]));
                } else if (parts[0].equals("Diskon")) {
                    tambahItem(new Diskon(parts[1], parts[3], Double.parseDouble(parts[4])));
                }
            }
            System.out.println("Daftar menu berhasil dimuat dari " + fileName);
        } catch (IOException e) {
            System.out.println("Gagal memuat file menu: " + e.getMessage());
        }
    }
}