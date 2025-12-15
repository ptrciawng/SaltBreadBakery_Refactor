package bakery;

import bakery.util.EnumRoti;
import bakery.util.PesananInfo;
import bakery.util.SatuanBahan;
import bakery.util.PemasokA;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class TokoRotiMain {
    public static void main(String[] args) {
        
        // Data Clumps & Primitive Obsession diatasi: Menggunakan EnumRoti
        Map<EnumRoti, Integer> stokAwal = new HashMap<>();
        stokAwal.put(EnumRoti.SALT_BREAD, 100);
        stokAwal.put(EnumRoti.CROISSANT, 50);
        
        // TokoRoti menggantikan TokoRotiSuper
        TokoRoti toko = new TokoRoti("Roti Gila Asin", "Jalan Baking Soda No. 5", 600.0, stokAwal);
        
        // Leaky Encapsulation diatasi dengan LocalDate (Immutable)
        // Deficient Encapsulation diatasi dengan field private
        BahanBaku garam = new BahanBaku("Garam Laut", 50.0, SatuanBahan.KILOGRAM, LocalDate.now().plusMonths(6));
        
        // SIMULASI Leaky Encapsulation (sekarang tidak mungkin jika menggunakan LocalDate)
        // garam.getTanggalKedaluwarsa().setTime(...) -> TIDAK BISA DILAKUKAN LAGI
        
        System.out.println("Tanggal Kadaluarsa Garam (Fixed): " + garam.getTanggalKedaluwarsa());
        
        // Long Parameter List diatasi dengan Parameter Object (PesananInfo)
        PesananInfo infoAni = new PesananInfo(
                "Ibu Ani", 
                10, 
                5, 
                "MEMBER_V", 
                true, 
                "Online", 
                "Gojek"
        );
        
        // Long Method & Shotgun Surgery diatasi oleh PemrosesPesanan dan Inventaris
        toko.prosesPesanan(infoAni);
        
        // Feature Envy & Inappropriate Intimacy diatasi dengan komposisi TokoRoti
        KaryawanPemasok kp = new KaryawanPemasok("Andi", "Jalan Baking Soda No. 5", toko);
        PemasokA pemasok = new PemasokA();
        kp.pesanStokViaPemasok(pemasok);

        // Middle Man dipertahankan, PricerRoti kini ada di kelas terpisah.
        PricerRoti pricer = new PricerRoti();
        System.out.println("Harga Salt Bread via Karyawan: " + kp.dapatkanHargaSaltBread(pricer));
        
        // Lazy Class/Hub-like Modularization diatasi oleh LoggerSistem
        LoggerSistem.logAktivitas("Pesanan telah selesai diproses.");

        // Message Chain diatasi dengan Hide Delegate (di LoggerSistem)
        LoggerSistem.updateLogistik(toko);

        // Deficient Encapsulation: Akses langsung ke field publik tidak mungkin lagi
        // garam.jenisBahan = "Garam Dapur Murah"; // Error: jenisBahan has private access

        // Cycle-dependent Modularization: Cek karyawan menggunakan kelas Karyawan base
        LoggerSistem.cekKinerjaKaryawan(kp);
        
        System.out.println("\nSaldo Akhir Toko: " + String.format("%.2f", toko.getSaldoKas()));
    }
}