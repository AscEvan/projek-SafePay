package projekUTS;
//  CLASS: Transaction (implements Payment)
//  Menyimpan semua data satu transaksi.
// ============================================================

public class Transaction implements Payment {

    // Counter statis untuk membuat ID unik otomatis
    private static int counter = 1;

    // ENCAPSULATION: semua atribut private
    private String idTransaksi;
    private String namaBarang;
    private double harga;
    private Status status;        // Menggunakan class Status, bukan enum
    private String nomorResi;
    private String usernameBuyer;
    private String usernameSeller;

    // Constructor
    public Transaction(String namaBarang, double harga,
            String usernameBuyer, String usernameSeller) {
        this.idTransaksi = "TRX" + String.format("%03d", counter++);
        this.namaBarang = namaBarang;
        this.harga = harga;
        this.status = new Status(); // Default: MENUNGGU_PEMBAYARAN
        this.nomorResi = "-";
        this.usernameBuyer = usernameBuyer;
        this.usernameSeller = usernameSeller;
    }

    // GETTER & SETTER
    public String getIdTransaksi() {
        return idTransaksi;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public double getHarga() {
        return harga;
    }

    public Status getStatus() {
        return status;
    }

    public String getNomorResi() {
        return nomorResi;
    }

    public String getUsernameBuyer() {
        return usernameBuyer;
    }

    public String getUsernameSeller() {
        return usernameSeller;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setNomorResi(String nomorResi) {
        this.nomorResi = nomorResi;
    }

    // Implementasi method dari interface Payment
    @Override
    public void bayar() {
        if (this.status.equals(Status.MENUNGGU_PEMBAYARAN)) {
            this.status.setNilaiStatus(Status.SUDAH_DIBAYAR);
            System.out.println("    Pembayaran berhasil! Dana ditahan oleh SafePay.");
        } else {
            System.out.println("    Transaksi ini sudah dibayar atau sudah selesai.");
        }
    }

    // Menampilkan detail satu transaksi
    public void tampilDetail() {
        System.out.println("  =================================");
        System.out.printf("  =  ID          : %-26s │%n", idTransaksi);
        System.out.printf("  =  Barang      : %-26s │%n", namaBarang);
        System.out.printf("  =  Harga       : Rp %-23s │%n",String.format("%,.0f", harga));
        System.out.printf("  =  Status      : %-26s │%n", status);
        System.out.printf("  =  No. Resi    : %-26s │%n", nomorResi);
        System.out.printf("  =  Buyer       : %-26s │%n", usernameBuyer);
        System.out.printf("  =  Seller      : %-26s │%n", usernameSeller);
        System.out.println("  =================================");
    }
}
