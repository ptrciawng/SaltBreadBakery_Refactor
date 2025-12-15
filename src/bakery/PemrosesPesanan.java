package bakery;

import bakery.util.EnumRoti;
import bakery.util.PesananInfo;

// Refactor: Kelas baru untuk menghandle logika perhitungan pesanan
public class PemrosesPesanan {
    
    public double hitungHargaAkhir(PesananInfo info) {
        double totalHarga = hitungTotalHarga(info);
        double diskon = hitungDiskon(totalHarga, info);

        return totalHarga - diskon;
    }

    private double hitungTotalHarga(PesananInfo info) {
        // Menggunakan EnumRoti untuk harga
        return (info.getJumlahSaltBread() * EnumRoti.SALT_BREAD.getHargaDasar()) + 
               (info.getJumlahCroissant() * EnumRoti.CROISSANT.getHargaDasar());
    }
    
    // Refactor: Extract Method untuk diskon utama
    private double hitungDiskonPromo(double total, PesananInfo info) {
        switch (info.getKodePromo()) {
            case "WEEKEND":
                return total * 0.15;
            case "MEMBER_V":
                return info.isMember() ? total * 0.25 : 0.0;
            default:
                return 0.0;
        }
    }
    
    // Refactor: Extract Method untuk diskon berdasarkan tipe pesanan (mengatasi Duplicate Code)
    private double hitungDiskonTipePesanan(PesananInfo info) {
        if (info.getTipePesanan().equals("Online")) {
            return 5.0; 
        }
        return 0.0;
    }
    
    private double hitungDiskon(double totalHarga, PesananInfo info) {
        double diskon = hitungDiskonPromo(totalHarga, info);
        diskon += hitungDiskonTipePesanan(info);
        return diskon;
    }
}