package bakery;

// Refactor: Abstract Class dasar untuk Karyawan (Missing Hierarchy)
public abstract class Karyawan {
    protected final String idKaryawan;
    protected String nama;
    protected String alamat;

    public Karyawan(String nama, String alamat) {
        this.nama = nama;
        this.alamat = alamat;
        // Penentuan ID
        this.idKaryawan = "K-" + System.nanoTime(); 
    }
    
    // Unfactored Hierarchy: Metode umum dipindahkan ke sini (Push Up Method)
    public String dapatkanID() {
        return this.idKaryawan;
    }
    
    public String getNama() { return nama; }
    public String getAlamat() { return alamat; }
}