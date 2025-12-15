package bakery.util;

// Kelas pembantu untuk membuat Message Chain
public class Logistik {
    
    // Hide Delegate: Menyediakan metode yang menyembunyikan rantai panggilan
    public String getAlamatKonfigurasi(String baseAddress) {
        // Rantai panggilan tersembunyi di dalam Logistik
        return getManager().getShippingInfo().getAddress(baseAddress);
    }
    
    // Metode lama dipertahankan sebagai delegate
    public LogistikManager getManager() { 
        return new LogistikManager(); 
    }
}

class LogistikManager {
    public ShippingInfo getShippingInfo() { 
        return new ShippingInfo(); 
    }
}

class ShippingInfo {
    public String getAddress(String baseAddress) {
        return "Pengiriman ke: " + baseAddress;
    }
}