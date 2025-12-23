import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Transaksi {
    private String namaPelanggan;
    private ArrayList<ItemPesanan> keranjang;
    private int totalAkhir;
    private LocalDateTime timestamp;
    private int idKasir;

    // Konstruktor untuk transaksi baru (pakai waktu sekarang)
    public Transaksi(String namaPelanggan, ArrayList<ItemPesanan> keranjang, int totalAkhir, int idKasir) {
        this.namaPelanggan = namaPelanggan;
        this.keranjang = new ArrayList<>(keranjang);
        this.totalAkhir = totalAkhir;
        this.timestamp = LocalDateTime.now();   // <-- waktu baru
        this.idKasir = idKasir;
    }

    // Konstruktor untuk load dari file (pakai timestamp lama)
    public Transaksi(String namaPelanggan, ArrayList<ItemPesanan> keranjang,
                     int totalAkhir, int idKasir, LocalDateTime timestamp) {

        this.namaPelanggan = namaPelanggan;
        this.keranjang = new ArrayList<>(keranjang);
        this.totalAkhir = totalAkhir;
        this.idKasir = idKasir;
        this.timestamp = timestamp;  // <-- gunakan timestamp dari file
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public ArrayList<ItemPesanan> getKeranjang() {
        return keranjang;
    }

    public int getTotalAkhir() {
        return totalAkhir;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public int getIdKasir() {
        return idKasir;
    }

    public String getFormattedTimestamp() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return timestamp.format(formatter);
    }
}
