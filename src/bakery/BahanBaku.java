package bakery;

import bakery.util.SatuanBahan;
import java.time.LocalDate;
import java.util.Date; // Digunakan hanya untuk simulasi di main

// Refactor: Lebih fokus, mengatasi masalah enkapsulasi dan duplikasi.
public class BahanBaku {

    // Deficient Encapsulation: jenisBahan sekarang private.
    private final String jenisBahan; 
    private double kuantitas;
    private final SatuanBahan satuan;
    // Incomplete Library Classes: Menggunakan LocalDate.
    private final LocalDate tanggalKedaluwarsa; 

    public BahanBaku(String jenisBahan, double kuantitas, SatuanBahan satuan, LocalDate tglKadaluarsa) {
        this.jenisBahan = jenisBahan;
        this.kuantitas = kuantitas;
        this.satuan = satuan;
        this.tanggalKedaluwarsa = tglKadaluarsa;
    }

    // Leaky Encapsulation: Menggunakan LocalDate (immutable) untuk mencegah kebocoran.
    public LocalDate getTanggalKedaluwarsa() {
        return tanggalKedaluwarsa;
    }

    public void prosesBahanUntukAdonan(double jumlahDiambil, boolean saring) {
        if (this.kuantitas >= jumlahDiambil) {
            this.kuantitas -= jumlahDiambil;
            if (saring) {
                System.out.println("Bahan disaring...");
            }
        }
    }

    // Duplicate Abstraction: cekKualitasTanggal dihapus.
    public boolean cekApakahMasihSegar() {
        return tanggalKedaluwarsa.isAfter(LocalDate.now());
    }
    
    // Unutilized Abstraction: rotasiStokFIFO dihapus.
    
    public String getJenisBahan() { return jenisBahan; }
}