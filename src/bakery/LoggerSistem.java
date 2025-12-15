package bakery;

// Import Logistik lama hanya untuk simulasi Message Chain (asumsi Logistik.java tidak diubah)
import bakery.util.Logistik; 

// Refactor: Nama kelas lebih spesifik (LoggerSistem, bukan ManajerSistem)
public class LoggerSistem {
    
    // Missing Encapsulation: Field private dan final.
    private static final int DEFAULT_BATCH_SIZE = 10; 
    
    // Hub-like Modularization: Bertanggung jawab untuk logging
    public static void logAktivitas(String pesan) {
        // Comments yang tidak perlu dihapus
        System.out.println("LOG: " + pesan);
    }
    
    // Cycle-dependent Modularization: Bergantung pada Karyawan base (DIP)
    public static void cekKinerjaKaryawan(Karyawan kp) {
        System.out.println("ID Karyawan yang dicek: " + kp.dapatkanID()); 
    }
    
    // Refactor: Message Chain diatasi dengan Hide Delegate pada Logistik (Logistik.java harus diubah!)
    public static void updateLogistik(TokoRoti toko) {
        // Asumsi Logistik.java sudah diubah agar TokoRoti.alamat tidak digunakan
        // Jika Logistik.java tidak dapat diubah:
        // Message Chain: log.getManager().getShippingInfo().getAddress(toko.alamat); 
        
        // Hide Delegate (mengasumsikan Logistik.java sudah dimodifikasi menjadi lebih ringkas):
        Logistik log = new Logistik();
        // Misalnya, Logistik memiliki metode baru yang menyembunyikan rantai
        String alamatPengiriman = log.getAlamatKonfigurasi(toko.getAlamat()); 
        System.out.println("Alamat Logistik Dikonfigurasi: " + alamatPengiriman);
    }
    
    // Getter untuk Missing Encapsulation
    public static int getDefaultBatchSize() {
        return DEFAULT_BATCH_SIZE;
    }
}
// Note: Karena Logistik.java tidak saya refactor di sini, Message Chain tetap ada secara konseptual