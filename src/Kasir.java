public class Kasir {
    private final int idKasir;
    private final String username;
    private final String namaLengkap;
    private final String password; // Untuk simulasi login

    public Kasir(int idKasir, String username, String namaLengkap, String password) {
        this.idKasir = idKasir;
        this.username = username;
        this.namaLengkap = namaLengkap;
        this.password = password;
    }

    // Getters
    public int getIdKasir() {
        return idKasir;
    }

    public String getUsername() {
        return username;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public String getPassword() {
        return password;
    }
}