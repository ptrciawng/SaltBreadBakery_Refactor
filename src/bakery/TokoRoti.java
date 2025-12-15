package bakery;

import bakery.util.EnumRoti;
import bakery.util.PesananInfo;
import java.util.Date;
import java.util.Map;

// Refactor: Lebih ramping dan fokus pada operasional toko & keuangan
public class TokoRoti {

    // Primitive Obsession & Dead Code: Semua konstanta dan field tidak terpakai dihapus
    private final String namaToko;
    private final String alamat;
    private final double biayaOperasional; // Data Clumps dipertahankan, idealnya di-Extract Class InfoLokasi
    private final Inventaris inventaris; // Composition over Inheritance
    private double saldoKas;
    private final Date tanggalMulaiOperasi;
    private String namaManajerSaatIni; // Temporary Field: Dipertahankan, idealnya di-Move Field
    
    // Unnecessary Abstraction (DiskonStrategi) tidak dipakai lagi

    // Refactor: Menggunakan kelas Inventaris dan EnumRoti
    public TokoRoti(String namaToko, String alamat, double biayaOperasional, Map<EnumRoti, Integer> stokAwal) {
        this.namaToko = namaToko;
        this.alamat = alamat;
        this.biayaOperasional = biayaOperasional;
        this.inventaris = new Inventaris(stokAwal); 
        this.saldoKas = 1500.0;
        this.tanggalMulaiOperasi = new Date();
        this.namaManajerSaatIni = "Bapak Ujang";
        // Dead Code: kapasitasMaksimalPelanggan dihapus
    }
    
    // Data Class (getter) dipertahankan sementara.
    public String getNamaManajerSaatIni() {
        return namaManajerSaatIni;
    }
    
    // Long Method (prosesPesananSuperPanjang) dipecah menjadi kelas PemrosesPesanan
    public boolean prosesPesanan(PesananInfo info) {
        if (!inventaris.cekStok(info)) {
            System.out.println("Stok tidak cukup.");
            return false;
        }
        
        PemrosesPesanan pemroses = new PemrosesPesanan();
        double hargaAkhir = pemroses.hitungHargaAkhir(info);

        // Shotgun Surgery diatasi karena kini hanya memanggil delegate:
        inventaris.kurangiStok(info);
        this.saldoKas += hargaAkhir;

        System.out.println("Pesanan " + info.getNamaPelanggan() + " diproses. Harga Akhir: " + String.format("%.2f", hargaAkhir));
        return true;
    }

    public String getNamaToko() { return namaToko; }
    public String getAlamat() { return alamat; }
    public double getSaldoKas() { return saldoKas; }
}