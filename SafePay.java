package projekUTS;
import java.util.ArrayList;
import java.util.Scanner;



public class SafePay {

    static ArrayList<Buyer>  daftarBuyer  = new ArrayList<>();
    static ArrayList<Seller> daftarSeller = new ArrayList<>();
    static ArrayList<Admin>  daftarAdmin  = new ArrayList<>();
    static ArrayList<Transaction> daftarTransaksi = new ArrayList<>();

    public static void main(String[] args) {
        Scanner moon = new Scanner(System.in);
        initData();
        tampilHeader();

        int pilihan;
        do {
            System.out.println("\n  -----------------------------");
            System.out.println("  -         MENU UTAMA SAFEPAY         -");
            System.out.println("  --------------------------------");
            System.out.println("  -  1. Login sebagai Buyer            -");
            System.out.println("  -  2. Login sebagai Seller           -");
            System.out.println("  -  3. Login sebagai Admin            -");
            System.out.println("  -  0. Keluar                         -");
            System.out.println("  -------------------------------");
            System.out.print("  Pilih menu : ");
            pilihan = moon.nextInt();
            moon.nextLine();

            switch (pilihan) {
                case 1 -> prosesLoginBuyer(moon);
                case 2 -> prosesLoginSeller(moon);
                case 3 -> prosesLoginAdmin(moon);
                case 0 -> System.out.println("\n  Terima kasih telah menggunakan SafePay! 🛡️\n");
                default -> System.out.println("    Pilihan tidak valid. Coba lagi.");
            }
        } while (pilihan != 0);

        moon.close();
    }

    static void initData() {
        daftarBuyer.add(new Buyer("budi",   "budi123",   "Budi Santoso"));
        daftarBuyer.add(new Buyer("ani",    "ani123",    "Ani Rahayu"));
        daftarSeller.add(new Seller("toko_baju",  "toko123",  "Toko Baju Murah"));
        daftarSeller.add(new Seller("toko_hp",    "hp123",    "Toko HP Official"));
        daftarAdmin.add(new Admin("admin",  "admin123",  "Super Admin"));
    }

    static void tampilHeader() {
        System.out.println();
        System.out.println("  -----------------------------------");
        System.out.println("  -                                          -");
        System.out.println("  -    🛡️   S A F E P A Y   🛡️                -");
        System.out.println("  -    Sistem Rekber / Middleman Online      -");
        System.out.println("  -    Transaksi Aman, Terpercaya            -");
        System.out.println("  -                                          -");
        System.out.println("  -----------------------------------");
        System.out.println();
        System.out.println("  Akun tersedia untuk demo:");
        System.out.println("  Buyer  : budi / budi123  |  ani / ani123");
        System.out.println("  Seller : toko_baju / toko123  |  toko_hp / hp123");
        System.out.println("  Admin  : admin / admin123");
    }

    static void prosesLoginBuyer(Scanner sc) {
        System.out.println("\n  ─── LOGIN BUYER ───");
        System.out.print("  Username : ");
        String user = sc.nextLine();
        System.out.print("  Password : ");
        String pass = sc.nextLine();

        for (Buyer b : daftarBuyer) {
            if (b.login(user, pass)) {
                System.out.println("  ✔  Selamat datang, " + b.getNamaLengkap() + "!");
                b.tampilMenu(daftarTransaksi, sc);
                return;
            }
        }
        System.out.println("    Username atau password salah.");
    }

    static void prosesLoginSeller(Scanner sc) {
        System.out.println("\n  ─── LOGIN SELLER ───");
        System.out.print("  Username : ");
        String user = sc.nextLine();
        System.out.print("  Password : ");
        String pass = sc.nextLine();

        for (Seller s : daftarSeller) {
            if (s.login(user, pass)) {
                System.out.println("    Selamat datang, " + s.getNamaLengkap() + "!");
                s.tampilMenu(daftarTransaksi, sc);
                return;
            }
        }
        System.out.println("    Username atau password salah.");
    }

    static void prosesLoginAdmin(Scanner sc) {
        System.out.println("\n  ─── LOGIN ADMIN ───");
        System.out.print("  Username : ");
        String user = sc.nextLine();
        System.out.print("  Password : ");
        String pass = sc.nextLine();

        for (Admin a : daftarAdmin) {
            if (a.login(user, pass)) {
                System.out.println("    Selamat datang, " + a.getNamaLengkap() + "!");
                a.tampilMenu(daftarTransaksi, sc);
                return;
            }
        }
        System.out.println("    Username atau password salah.");
    }
}
