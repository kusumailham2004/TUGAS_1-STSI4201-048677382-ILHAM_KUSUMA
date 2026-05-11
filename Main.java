import java.util.Scanner;

// 1. Membuat Kelas Menu sesuai instruksi
class Menu {
    String nama;
    double harga;
    String kategori; // "Makanan" atau "Minuman"

    public Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}

// 2. Membuat Kelas Utama
public class Main {

    public static void main(String[] args) {
        // Mengelola menu menggunakan Array
        Menu[] daftarMenu = new Menu[8];
        daftarMenu[0] = new Menu("Nasi Goreng", 25000, "Makanan");
        daftarMenu[1] = new Menu("Mie Goreng", 20000, "Makanan");
        daftarMenu[2] = new Menu("Ayam Bakar", 30000, "Makanan");
        daftarMenu[3] = new Menu("Sate Ayam", 35000, "Makanan");
        
        daftarMenu[4] = new Menu("Es Teh Manis", 5000, "Minuman");
        daftarMenu[5] = new Menu("Es Jeruk", 10000, "Minuman");
        daftarMenu[6] = new Menu("Kopi Hitam", 8000, "Minuman");
        daftarMenu[7] = new Menu("Jus Alpukat", 15000, "Minuman");

        // Memanggil method tanpa pengulangan
        tampilkanMenu(daftarMenu);
        prosesPesanan(daftarMenu);
    }

    // Method menampilkan menu
    public static void tampilkanMenu(Menu[] menu) {
        System.out.println("=========================================");
        System.out.println("           MENU RESTORAN KITA            ");
        System.out.println("=========================================");
        System.out.println("--- KATEGORI: MAKANAN ---");
        System.out.println("- " + menu[0].nama + " \tRp " + menu[0].harga);
        System.out.println("- " + menu[1].nama + " \tRp " + menu[1].harga);
        System.out.println("- " + menu[2].nama + " \tRp " + menu[2].harga);
        System.out.println("- " + menu[3].nama + " \tRp " + menu[3].harga);
        
        System.out.println("\n--- KATEGORI: MINUMAN ---");
        System.out.println("- " + menu[4].nama + " \tRp " + menu[4].harga);
        System.out.println("- " + menu[5].nama + " \tRp " + menu[5].harga);
        System.out.println("- " + menu[6].nama + " \tRp " + menu[6].harga);
        System.out.println("- " + menu[7].nama + " \tRp " + menu[7].harga);
        System.out.println("=========================================");
    }

    // Method mencari menu berdasarkan input string
    public static Menu cariMenu(String namaInput, Menu[] daftar) {
        if (namaInput.equalsIgnoreCase(daftar[0].nama)) return daftar[0];
        if (namaInput.equalsIgnoreCase(daftar[1].nama)) return daftar[1];
        if (namaInput.equalsIgnoreCase(daftar[2].nama)) return daftar[2];
        if (namaInput.equalsIgnoreCase(daftar[3].nama)) return daftar[3];
        if (namaInput.equalsIgnoreCase(daftar[4].nama)) return daftar[4];
        if (namaInput.equalsIgnoreCase(daftar[5].nama)) return daftar[5];
        if (namaInput.equalsIgnoreCase(daftar[6].nama)) return daftar[6];
        if (namaInput.equalsIgnoreCase(daftar[7].nama)) return daftar[7];
        return null; // Jika tidak ditemukan
    }

    // Method untuk menerima pesanan
    public static void prosesPesanan(Menu[] daftarMenu) {
        Scanner scanner = new Scanner(System.in);
        Menu[] pesananMenu = new Menu[4];
        int[] pesananQty = new int[4];

        System.out.println("\nSilakan pesan maksimal 4 menu.");
        System.out.println("Format: Nama Menu = Jumlah (Contoh: Nasi Goreng = 2)");
        System.out.println("Kosongkan dan tekan Enter langsung jika sudah selesai memesan.\n");

        // Input 1
        System.out.print("Pesanan 1: ");
        String input1 = scanner.nextLine();
        if (!input1.isEmpty() && input1.contains("=")) {
            String[] parts = input1.split("=");
            pesananMenu[0] = cariMenu(parts[0].trim(), daftarMenu);
            if (pesananMenu[0] != null) pesananQty[0] = Integer.parseInt(parts[1].trim());
        }

        // Input 2
        System.out.print("Pesanan 2: ");
        String input2 = scanner.nextLine();
        if (!input2.isEmpty() && input2.contains("=")) {
            String[] parts = input2.split("=");
            pesananMenu[1] = cariMenu(parts[0].trim(), daftarMenu);
            if (pesananMenu[1] != null) pesananQty[1] = Integer.parseInt(parts[1].trim());
        }

        // Input 3
        System.out.print("Pesanan 3: ");
        String input3 = scanner.nextLine();
        if (!input3.isEmpty() && input3.contains("=")) {
            String[] parts = input3.split("=");
            pesananMenu[2] = cariMenu(parts[0].trim(), daftarMenu);
            if (pesananMenu[2] != null) pesananQty[2] = Integer.parseInt(parts[1].trim());
        }

        // Input 4
        System.out.print("Pesanan 4: ");
        String input4 = scanner.nextLine();
        if (!input4.isEmpty() && input4.contains("=")) {
            String[] parts = input4.split("=");
            pesananMenu[3] = cariMenu(parts[0].trim(), daftarMenu);
            if (pesananMenu[3] != null) pesananQty[3] = Integer.parseInt(parts[1].trim());
        }

        // Cetak struk
        hitungDanCetakStruk(pesananMenu, pesananQty);
        scanner.close();
    }

    // menghitung biaya dan mencetak struk
    public static void hitungDanCetakStruk(Menu[] pMenu, int[] pQty) {
        double subtotal = 0;

        System.out.println("\n=========================================");
        System.out.println("              STRUK PESANAN              ");
        System.out.println("=========================================");

        // Cetak detail per item dan tambahkan ke subtotal
        if (pMenu[0] != null) {
            double totalItem = pMenu[0].harga * pQty[0];
            subtotal += totalItem;
            System.out.println(pMenu[0].nama + " x" + pQty[0] + " \tRp " + totalItem);
        }
        if (pMenu[1] != null) {
            double totalItem = pMenu[1].harga * pQty[1];
            subtotal += totalItem;
            System.out.println(pMenu[1].nama + " x" + pQty[1] + " \tRp " + totalItem);
        }
        if (pMenu[2] != null) {
            double totalItem = pMenu[2].harga * pQty[2];
            subtotal += totalItem;
            System.out.println(pMenu[2].nama + " x" + pQty[2] + " \tRp " + totalItem);
        }
        if (pMenu[3] != null) {
            double totalItem = pMenu[3].harga * pQty[3];
            subtotal += totalItem;
            System.out.println(pMenu[3].nama + " x" + pQty[3] + " \tRp " + totalItem);
        }

        System.out.println("-----------------------------------------");
        System.out.println("Subtotal (Sebelum Pajak): \tRp " + subtotal);

        // Struktur Keputusan: Cek Promo Beli 1 Gratis 1 Minuman
        String minumanGratis = "";
        if (subtotal > 50000) {
            if (pMenu[0] != null && pMenu[0].kategori.equals("Minuman")) {
                minumanGratis = pMenu[0].nama;
            } else if (pMenu[1] != null && pMenu[1].kategori.equals("Minuman")) {
                minumanGratis = pMenu[1].nama;
            } else if (pMenu[2] != null && pMenu[2].kategori.equals("Minuman")) {
                minumanGratis = pMenu[2].nama;
            } else if (pMenu[3] != null && pMenu[3].kategori.equals("Minuman")) {
                minumanGratis = pMenu[3].nama;
            }
        }

        // Struktur Keputusan: Cek Diskon 10% (Jika subtotal > 100.000)
        double diskon = 0;
        if (subtotal > 100000) {
            diskon = subtotal * 0.10; // Diskon 10%
        }

        // Hitung Total setelah diskon, pajak, dan pelayanan
        double setelahDiskon = subtotal - diskon;
        double pajak = setelahDiskon * 0.10; // Pajak 10%
        double pelayanan = 20000;
        double grandTotal = setelahDiskon + pajak + pelayanan;

        // Cetak Info Diskon dan Promo
        if (diskon > 0) {
            System.out.println("Diskon 10%: \t\t-Rp " + diskon);
        }
        if (!minumanGratis.equals("")) {
            System.out.println("Promo Khusus: \t\tBeli 1 Gratis 1 (" + minumanGratis + ")");
        }

        // Cetak Pajak, Layanan, dan Total Akhir
        System.out.println("Pajak (10%): \t\t+Rp " + pajak);
        System.out.println("Biaya Pelayanan: \t+Rp " + pelayanan);
        System.out.println("=========================================");
        System.out.println("TOTAL KESELURUHAN: \tRp " + grandTotal);
        System.out.println("=========================================");
    }
}