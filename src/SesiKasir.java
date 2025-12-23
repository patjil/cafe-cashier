public class SesiKasir {
    private static Kasir kasirAktif = null;

    // Set kasir aktif setelah berhasil login
    public static void setKasirAktif(Kasir kasir) {
        kasirAktif = kasir;
    }

    // Ambil objek kasir yang sedang aktif
    public static Kasir getKasirAktif() {
        return kasirAktif;
    }

    // Cek apakah ada kasir yang sudah login
    public static boolean isLogin() {
        return kasirAktif != null;
    }

    public static void logout() {
        kasirAktif = null;
    }
}