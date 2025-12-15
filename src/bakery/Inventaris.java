package bakery;

import bakery.util.EnumRoti;
import bakery.util.PesananInfo;
import java.util.Map;
import java.util.HashMap;

// Refactor: Kelas baru untuk mengurus Stok
public class Inventaris {
    private final Map<EnumRoti, Integer> stokRoti;

    public Inventaris(Map<EnumRoti, Integer> stokAwal) {
        this.stokRoti = stokAwal != null ? stokAwal : new HashMap<>();
    }

    public boolean cekStok(PesananInfo info) {
        return stokRoti.getOrDefault(EnumRoti.SALT_BREAD, 0) >= info.getJumlahSaltBread() &&
               stokRoti.getOrDefault(EnumRoti.CROISSANT, 0) >= info.getJumlahCroissant();
    }

    // Mengatasi Shotgun Surgery (logika update stok kini terpusat di sini)
    public void kurangiStok(PesananInfo info) {
        stokRoti.put(EnumRoti.SALT_BREAD, stokRoti.get(EnumRoti.SALT_BREAD) - info.getJumlahSaltBread());
        stokRoti.put(EnumRoti.CROISSANT, stokRoti.get(EnumRoti.CROISSANT) - info.getJumlahCroissant());
    }
    
    // ... metode lain terkait stok
}