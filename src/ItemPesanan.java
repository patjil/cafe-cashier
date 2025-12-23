public class ItemPesanan {
  MenuItem menu; //Menu Yg dipesan
  int jumlah; //Jumlah yg dipesan

  public ItemPesanan(MenuItem menu, int jumlah) {
    this.menu = menu;
    this.jumlah = jumlah;
  }
  //Ngitung Total Harga
  public int getTotalHarga() {
    return menu.getHarga() * jumlah;
  }
  //Getter
  public MenuItem getMenu() {
    return menu;
  }
  public int getJumlah() {
    return jumlah;
  }
}