package bakery.util;

// Refactor: Mengganti String konstanta dengan Enum untuk tipe roti.
public enum EnumRoti {
    SALT_BREAD(18.0),
    CROISSANT(22.0);

    private final double hargaDasar;

    EnumRoti(double hargaDasar) {
        this.hargaDasar = hargaDasar;
    }

    public double getHargaDasar() {
        return hargaDasar;
    }
}