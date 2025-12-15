package bakery.util;

// Refactor: Antarmuka yang seragam untuk semua jenis pemasok
public interface Pemasok {
    boolean isAktif();
    void lakukanPemesanan(String namaToko, String alamatToko, String item, double qty);
}