package projekUTS;


public class Status {

    // KONSTANTA STATIC FINAL — menggantikan nilai enum
    public static final String MENUNGGU_PEMBAYARAN = "MENUNGGU_PEMBAYARAN";
    public static final String SUDAH_DIBAYAR       = "SUDAH_DIBAYAR";
    public static final String DIKIRIM             = "DIKIRIM";
    public static final String SELESAI             = "SELESAI";

    // Atribut instance untuk menyimpan status transaksi
    private String nilaiStatus;

    // Constructor default
    public Status() {
        this.nilaiStatus = MENUNGGU_PEMBAYARAN;
    }

    // Constructor dengan parameter
    public Status(String nilaiStatus) {
        this.nilaiStatus = nilaiStatus;
    }

    // Getter
    public String getNilaiStatus() {
        return nilaiStatus;
    }

    // Setter dengan validasi
    public void setNilaiStatus(String nilaiStatus) {
        if (nilaiStatus.equals(MENUNGGU_PEMBAYARAN) || 
            nilaiStatus.equals(SUDAH_DIBAYAR) || 
            nilaiStatus.equals(DIKIRIM) || 
            nilaiStatus.equals(SELESAI)) {
            this.nilaiStatus = nilaiStatus;
        } else {
            System.out.println("  ✘  Status tidak valid!");
        }
    }

    // Method untuk cek apakah status sama
    public boolean equals(String statusLain) {
        return this.nilaiStatus.equals(statusLain);
    }

    // Override toString
    @Override
    public String toString() {
        return nilaiStatus;
    }
}
