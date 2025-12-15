package bakery.util;

// Refactor: Implementasi Pemasok A sesuai antarmuka
public class PemasokA implements Pemasok {
    @Override
    public boolean isAktif() {
        return true;
    }
    
    @Override
    public void lakukanPemesanan(String namaToko, String alamatToko, String item, double qty) {
        System.out.println("Pemasok A: Mengirim " + item + " sebanyak " + qty + " ke " + namaToko);
    }
}
// PemasokB juga harus mengimplementasikan Pemasok (diabaikan untuk singkatnya)