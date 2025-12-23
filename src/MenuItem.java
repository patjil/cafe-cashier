public class MenuItem {
  private String nama;
  private int harga;

  // Konstruktor dipanggil pas membuat menu baru
  public MenuItem(String nama, int harga) {
    this.nama = nama;
    this.harga = harga;
  }
  public String getNama() {
    return nama;
  }
  public int getHarga() {
    return harga;
  }
}
