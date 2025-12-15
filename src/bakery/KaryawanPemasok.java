package bakery;

import bakery.util.Pemasok;
import bakery.util.EnumRoti;

// Refactor: Mewarisi Karyawan (Speculative Hierarchy diatasi)
public class KaryawanPemasok extends Karyawan { 

    private String vendorSpesialisasi;
    
    // TokoRoti sekarang dimasukkan sebagai komposisi jika diperlukan
    private final TokoRoti tokoKerja; 

    public KaryawanPemasok(String nama, String alamat, TokoRoti toko) {
        super(nama, alamat);
        this.vendorSpesialisasi = "Tepung Jaya";
        this.tokoKerja = toko;
    }

    // Refactor: Mengurangi Feature Envy & Inappropriate Intimacy (Menggunakan Interface Pemasok)
    public void pesanStokViaPemasok(Pemasok pemasok) { 
        // Hide Delegate: Pemasok harus tahu cara kerjanya sendiri.
        if (pemasok.isAktif()) { 
            // Menggunakan data Toko yang didapat dari Composition
            pemasok.lakukanPemesanan(tokoKerja.getNamaToko(), tokoKerja.getAlamat(), "Tepung", 50.0);
        }
    }

    // Middle Man dipertahankan, tetapi pricernya kini ada di kelas terpisah.
    public double dapatkanHargaSaltBread(PricerRoti pricer) {
        return pricer.getHarga(EnumRoti.SALT_BREAD);
    }
    
    // dapatkanID() dipindah ke Karyawan
}