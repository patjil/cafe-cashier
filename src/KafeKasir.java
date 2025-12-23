// Kode KafeKasir.java yang Anda berikan (diasumsikan sudah digabungkan dengan perubahan dari Kasir/SesiKasir)

import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;

public class KafeKasir {
    //Input Scanner
    static Scanner scanner = new Scanner(System.in); 
    //Menyimpan daftar menu
    static ArrayList<MenuItem> daftarMenu = new ArrayList<>();
    //Menyimpan history transaksi
    static ArrayList<Transaksi> historyTransaksi = new ArrayList<>();
    // Daftar Kasir
    static ArrayList<Kasir> daftarKasir = new ArrayList<>(); 

    
    // Program Utama
    public static void main(String[] args) {
        
        //Isi daftar menu awal
        isiMenu();
        // Isi daftar kasir
        isiKasir();
        daftarKasir.add(new Kasir(1, "asep", "Asep Setiadi", "123"));
        daftarKasir.add(new Kasir(2, "maman", "Maman Sudirman", "456")); 
        
        // Load history transaksi dari file
        loadHistory();

        // --- PROSES LOGIN ---
        if (!prosesLogin()) { 
            System.out.println("Aplikasi ditutup karena gagal login.");
            scanner.close();
            return; 
        }
        
        int pilihan = 0;
        
       // Loop daftar menu utama
        do {
            tampilkanMenuUtama(); 
            System.out.print("Pilih opsi (1-6): ");
            try {
                pilihan = scanner.nextInt();
                scanner.nextLine(); // Membersihkan newline
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka!");
                scanner.nextLine(); // Membersihkan input yang salah
                pilihan = 0;
            }


            // Percabangan pilihan menu
            switch (pilihan) {
                case 1:
                    lihatSemuaMenu();break;
                case 2:
                    prosesTransaksi();break;
                case 3:
                    TambahkanMenu();break;
                case 4:
                    hapusMenu();break;
                case 5:
                    lihatHistory();break; 
                case 6:
                    System.out.println("Terima kasih, program ditutup.");
                    SesiKasir.logout(); // Logout
                    break;
                    default:
                    System.out.println("Pilihan tidak valid!");
            }
            System.out.println();

        } while (pilihan != 6);
        
        scanner.close();
    }
    
    // --- METODE BARU: INISIALISASI KASIR ---
    public static void isiKasir() {
        // Contoh: Kasir 1 (Asep) dan Kasir 2 (Maman)
        daftarKasir.add(new Kasir(1, "asep", "Asep Setiadi", "123"));
        daftarKasir.add(new Kasir(2, "maman", "Maman Sudirman", "456"));
    }

    // --- METODE BARU: PROSES LOGIN ---
    public static boolean prosesLogin() {
        System.out.println("========================");
        System.out.println("        LOGIN KASIR     ");
        System.out.println("========================");
        
        // Pastikan scanner.nextLine() digunakan untuk input String
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        // Cari kasir yang cocok
        for (Kasir kasir : daftarKasir) {
            if (kasir.getUsername().equals(username) && kasir.getPassword().equals(password)) {
                // Login BERHASIL
                SesiKasir.setKasirAktif(kasir);
                System.out.println("Login sukses! Selamat datang, " + kasir.getNamaLengkap() + "!");
                return true;
            }
        }

        // Login GAGAL
        System.out.println("Login gagal! Username atau password salah.");
        return false;
    }


    //Jika pilihan 1
    public static void tampilkanMenuUtama() {
        System.out.println("========================");
        System.out.println("   KASIR KAFE SULTAN!   ");
        System.out.println("========================");
        System.out.println("Kasir Aktif: " + SesiKasir.getKasirAktif().getNamaLengkap()); // <-- Tampilkan kasir aktif
        System.out.println("------------------------");
        System.out.println("1. Lihat Semua Menu");
        System.out.println("2. Proses Transaksi Baru");
        System.out.println("3. Tambah Menu Baru");
        System.out.println("4. Hapus Menu");
        System.out.println("5. Lihat History Pembelian");
        System.out.println("6. Keluar");
        System.out.println("========================");
    }
    // ... (Metode isiMenu, lihatSemuaMenu, TambahkanMenu, hapusMenu tidak berubah)

    public static void isiMenu() {
        daftarMenu.add(new MenuItem("Coffe Milk", 18000));
        daftarMenu.add(new MenuItem("Americano", 15000));
        daftarMenu.add(new MenuItem("Coffe Latte", 20000));
        daftarMenu.add(new MenuItem("Matcha", 12000));
        daftarMenu.add(new MenuItem("Ice Tea", 7500));
        daftarMenu.add(new MenuItem("Nasi Lemak", 30000));
        daftarMenu.add(new MenuItem("Nasi Goreng", 20000));
    }

    public static void lihatSemuaMenu() {
        System.out.println("========================");
        System.out.println("    DAFTAR MENU KAFE    ");
        System.out.println("========================");
        System.out.println("No. | Nama Menu     | Harga");
        System.out.println("--------------------------");

        for (int i = 0; i < daftarMenu.size(); i++) {

            MenuItem menu = daftarMenu.get(i);

            System.out.printf("%-3d | %-13s | Rp %d\n", (i + 1), menu.getNama(), menu.getHarga());
        }
        }
        public static void TambahkanMenu() {
        System.out.println("========================");
        System.out.println("    TAMBAH MENU KAFE    ");
        System.out.println("========================");
        System.out.print("Masukkan Nama Menu: ");
        String namaMenu = scanner.nextLine();
        System.out.print("Masukkan Harga Menu: ");
        int hargaMenu = scanner.nextInt();
        scanner.nextLine(); // Membersihkan newline
        daftarMenu.add(new MenuItem(namaMenu, hargaMenu));
        System.out.println("Menu berhasil ditambahkan.");
    }
    public static void hapusMenu() {
        System.out.println("========================");
        System.out.println("     HAPUS MENU KAFE    ");
        System.out.println("========================");
        lihatSemuaMenu();
        System.out.print("Masukkan nomor menu yang akan dihapus: ");
        int nomorMenu = scanner.nextInt();
        scanner.nextLine(); // Membersihkan newline

        if (nomorMenu > 0 && nomorMenu <= daftarMenu.size()) {
            daftarMenu.remove(nomorMenu - 1);
            System.out.println("Menu berhasil dihapus.");
        } else {
            System.out.println("Nomor menu tidak valid!");
        }
    
    }

    //Jika pilihan 2
    public static void prosesTransaksi() {
        System.out.println("==========================");
        System.out.println("   PROSES TRANSAKSI BARU  ");
        System.out.println("==========================");
        
        // Nama Pelanggan
        System.out.print("Masukkan Nama Pelanggan: ");
        String namaPelanggan = scanner.nextLine();

        // Keranjang Pesanan
        ArrayList<ItemPesanan> transaksi = new ArrayList<>();

        int pilihanMenu = 0;
        
        // Loop pemesanan
        while (true) {
            // Tampilkan menu agar user bisa memilih
            lihatSemuaMenu();
            System.out.println("\n0. Selesai Memesan");
            System.out.print("Masukkan nomor menu yang dipesan (0 untuk selesai): ");
            try {
                pilihanMenu = scanner.nextInt();
                scanner.nextLine(); // clear newline
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka!");
                scanner.nextLine(); // Membersihkan input yang salah
                continue;
            }


            // Periksa apakah user selesai memesan
            if (pilihanMenu == 0) {
                break; // Keluar dari loop while
            }
            if (pilihanMenu > 0 && pilihanMenu <= daftarMenu.size()) {
                // Ambil menu yang dipilih
                MenuItem menuPilihan = daftarMenu.get(pilihanMenu - 1);
                
                System.out.print("Masukkan jumlah: ");
                int jumlah = 0;
                try {
                    jumlah = scanner.nextInt();
                    scanner.nextLine(); // clear newline
                } catch (InputMismatchException e) {
                    System.out.println("Input jumlah harus berupa angka!");
                    scanner.nextLine(); // Membersihkan input yang salah
                    continue;
                }
                
                if (jumlah <= 0) {
                    System.out.println("Jumlah harus lebih dari 0.");
                    continue; // Ulangi loop
                }
                ItemPesanan pesanan = new ItemPesanan(menuPilihan, jumlah);
                
                // Masukkan ke keranjang
                transaksi.add(pesanan);
                System.out.println(menuPilihan.getNama() + " (x" + jumlah + ") berhasil ditambahkan.");
            } else {
                System.out.println("Nomor menu tidak valid!");
            }
            System.out.println(); // spasi
        }
        
        // Cek apakah ada pesanan
        if (transaksi.isEmpty()) {
            System.out.println("Transaksi dibatalkan karena tidak ada pesanan.");
        } else {

            tampilkanRingkasan(namaPelanggan, transaksi); 
        }
    }

    //Hitung Diskon
    public static double hitungDiskon(int subtotal) {
        double diskon = 0.0;

        if (subtotal >= 100000) {
            diskon = 0.10; // Diskon 10%
            System.out.println("Info: Mendapat diskon 10% (belanja > Rp 100.000)");
        } else if (subtotal >= 50000) {
            diskon = 0.05; // Diskon 5%
            System.out.println("Info: Mendapat diskon 5% (belanja > Rp 50.000)");
        }
        
        return diskon; // Kembalikan nilai diskonnya (misal 0.10 atau 0.05)
    }

    /**
     * Method 5: Method untuk menampilkan ringkasan transaksi
     */
    public static void tampilkanRingkasan(String namaPelanggan, ArrayList<ItemPesanan> keranjang) {
        System.out.println("\n==========================");
        System.out.println("      RINGKASAN TRANSAKSI   ");
        System.out.println("==========================");
        System.out.println("Pelanggan: " + namaPelanggan);
        System.out.println("Kasir: " + SesiKasir.getKasirAktif().getNamaLengkap()); // <-- BARU
        System.out.println("--------------------------");
        
        int subtotal = 0;
        System.out.println("Daftar Pesanan:");
        
        // Loop isi keranjang
        for (ItemPesanan item : keranjang) {
            MenuItem menu = item.getMenu();
            int totalItem = item.getTotalHarga(); // Harga * Jumlah
            System.out.printf("- %-13s x%d | Rp %d\n", menu.getNama(), item.getJumlah(), totalItem);
            
            // Akumulasi subtotal
            subtotal += totalItem;
        }
        
        System.out.println("--------------------------");
        System.out.printf("Subtotal        : Rp %d\n", subtotal);
        
        // Proses Transaksi (Hitung Diskon, Pajak, Total)
        
        // Hitung Diskon
        double nilaiDiskon = hitungDiskon(subtotal);
        int totalDiskon = (int) (subtotal * nilaiDiskon);
        System.out.printf("Diskon          : Rp %d\n", totalDiskon);
        
        // Hitung Pajak 
        final double PAJAK = 0.11; // 'final' untuk konstanta
        int totalPajak = (int) ((subtotal - totalDiskon) * PAJAK); // Pajak setelah diskon
        System.out.printf("Pajak (11%%)     : Rp %d\n", totalPajak);
        
        // Hitung Total Akhir
        int totalAkhir = (subtotal - totalDiskon) + totalPajak;
        System.out.println("--------------------------");
        System.out.printf("TOTAL BAYAR     : Rp %d\n", totalAkhir);

        int uangBayar = 0;
        while (uangBayar < totalAkhir) {
            System.out.print("Masukkan jumlah uang bayar: Rp ");
            try {
                uangBayar = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Input uang bayar harus berupa angka!");
                scanner.nextLine(); // Membersihkan input yang salah
                uangBayar = 0;
                continue;
            }


            if (uangBayar < totalAkhir) {
                System.out.println("Uang bayar kurang! Silakan masukkan kembali.");
                System.out.printf("Masih Kurang: Rp %d\n", (totalAkhir - uangBayar));
            }
        }
        int kembalian = uangBayar - totalAkhir;

        System.out.printf("Uang Bayar       : Rp %d\n", uangBayar);
        System.out.printf("Kembalian        : Rp %d\n", kembalian);

        System.out.println("==========================");
        System.out.println("Tekan Enter untuk kembali ke menu utama...");
        scanner.nextLine();

        // Simpan transaksi ke history
        int idKasirAktif = SesiKasir.getKasirAktif().getIdKasir(); // <-- Ambil ID Kasir

        // Gunakan konstruktor baru Transaksi dengan 4 parameter
        Transaksi transaksiBaru = new Transaksi(namaPelanggan, keranjang, totalAkhir, idKasirAktif); // <-- BARU
        historyTransaksi.add(transaksiBaru);
        saveHistory();
    }

    // Method untuk load history dari file
    public static void loadHistory() {
        try (BufferedReader reader = new BufferedReader(new FileReader("history.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Format file baru: idKasir|namaPelanggan|totalAkhir|timestamp
                String[] parts = line.split("\\|");
                if (parts.length >= 4) { // Cek panjang array (harus 4)
                    int idKasir = Integer.parseInt(parts[0]); // <-- Baca ID Kasir
                    String namaPelanggan = parts[1];
                    int totalAkhir = Integer.parseInt(parts[2]);
                    LocalDateTime timestamp = LocalDateTime.parse(parts[3], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    
                    // Note: For simplicity, we don't load keranjang from file, just basic info
                    ArrayList<ItemPesanan> keranjang = new ArrayList<>();
                    
                    // Gunakan konstruktor baru dengan 4 parameter
                    Transaksi transaksi = new Transaksi(namaPelanggan, keranjang, totalAkhir, idKasir, timestamp);
 // <-- BARU
                    historyTransaksi.add(transaksi);
                }
            }
        } catch (IOException e) {
            // File tidak ada atau error, abaikan
        } catch (NumberFormatException e) {
            System.out.println("Error memuat history: Format ID Kasir atau Total Akhir salah di file history.txt.");
        }
    }

    // Method untuk save history ke file
    public static void saveHistory() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("history.txt"))) {
            for (Transaksi transaksi : historyTransaksi) {
                // Format file baru: idKasir|namaPelanggan|totalAkhir|timestamp
                writer.println(transaksi.getIdKasir() + "|" + transaksi.getNamaPelanggan() + "|" + transaksi.getTotalAkhir() + "|" + transaksi.getFormattedTimestamp()); // <-- BARU
            }
        } catch (IOException e) {
            System.out.println("Error saving history: " + e.getMessage());
        }
    }

    // Method untuk lihat history (Sudah difilter)
    public static void lihatHistory() {
        Kasir kasirAktif = SesiKasir.getKasirAktif();
        int idKasirAktif = kasirAktif.getIdKasir(); // ID kasir yang sedang login

        System.out.println("========================");
        System.out.println("  HISTORY PEMBELIAN ANDA");
        System.out.println("   (Kasir: " + kasirAktif.getNamaLengkap() + ")"); // Tampilkan nama kasir
        System.out.println("========================");
        
        // Buat list baru yang sudah difilter
        ArrayList<Transaksi> historyFiltered = new ArrayList<>();
        for (Transaksi transaksi : historyTransaksi) {
            if (transaksi.getIdKasir() == idKasirAktif) { // <-- FILTER UTAMA
                historyFiltered.add(transaksi);
            }
        }

        if (historyFiltered.isEmpty()) {
            System.out.println("Anda belum mencatat transaksi.");
        } else {
            System.out.println("No. | Nama Pelanggan | Total | Tanggal");
            System.out.println("---------------------------------------");
            for (int i = 0; i < historyFiltered.size(); i++) {
                Transaksi transaksi = historyFiltered.get(i);
                System.out.printf("%-3d | %-14s | Rp %-6d | %s\n",
                    (i + 1), transaksi.getNamaPelanggan(), transaksi.getTotalAkhir(), transaksi.getFormattedTimestamp());
            }
        }
        System.out.println("========================");
        System.out.println("Tekan Enter untuk kembali ke menu utama...");
        scanner.nextLine();
    }
}