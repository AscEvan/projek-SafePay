package projekUTS;

import java.util.ArrayList;
import java.util.Scanner;

// ============================================================
//  ABSTRACT CLASS: User
//  Superclass dari semua role (Buyer, Seller, Admin).
// ============================================================
public abstract class User {

    // ENCAPSULATION: atribut disembunyikan (private)
    private String username;
    private String password;
    private String namaLengkap;

    // Constructor
    public User(String username, String password, String namaLengkap) {
        this.username = username;
        this.password = password;
        this.namaLengkap = namaLengkap;
    }

    // GETTER & SETTER (Encapsulation)
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }

    // METHOD ABSTRACT: setiap subclass WAJIB implementasi ini
    public abstract void tampilMenu(ArrayList<Transaction> daftarTransaksi, Scanner moon);

    // OVERLOADING: login() versi 1 parameter
    public boolean login(String inputPassword) {
        return this.password.equals(inputPassword);
    }

    // OVERLOADING: login() versi 2 parameter
    public boolean login(String inputUsername, String inputPassword) {
        return this.username.equals(inputUsername) && this.password.equals(inputPassword);
    }
}
