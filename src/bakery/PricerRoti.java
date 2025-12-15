package bakery;

import bakery.util.EnumRoti;

// Kelas Harga Roti
public class PricerRoti {
    public double getHarga(EnumRoti item) {
        return item.getHargaDasar();
    }
}