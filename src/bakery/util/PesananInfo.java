package bakery.util;

// Refactor: Parameter Object untuk mengelompokkan data pesanan
public class PesananInfo {
    private final String namaPelanggan;
    private final int jumlahSaltBread;
    private final int jumlahCroissant;
    private final String kodePromo;
    private final boolean isMember;
    private final String tipePesanan;
    private final String metodePengiriman;

    // Speculative Generality (ratingKualitas) dihilangkan dari konstruktor.
    public PesananInfo(String namaPelanggan, int jumlahSaltBread, int jumlahCroissant, String kodePromo, boolean isMember, String tipePesanan, String metodePengiriman) {
        this.namaPelanggan = namaPelanggan;
        this.jumlahSaltBread = jumlahSaltBread;
        this.jumlahCroissant = jumlahCroissant;
        this.kodePromo = kodePromo;
        this.isMember = isMember;
        this.tipePesanan = tipePesanan;
        this.metodePengiriman = metodePengiriman;
    }
    
    // Getters
    public String getNamaPelanggan() { return namaPelanggan; }
    public int getJumlahSaltBread() { return jumlahSaltBread; }
    public int getJumlahCroissant() { return jumlahCroissant; }
    public String getKodePromo() { return kodePromo; }
    public boolean isMember() { return isMember; }
    public String getTipePesanan() { return tipePesanan; }
    public String getMetodePengiriman() { return metodePengiriman; }
}