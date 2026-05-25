# SafePay - Sistem Rekber / Middleman Online (Console-Based)

SafePay adalah aplikasi berbasis *Command Line Interface* (CLI) yang mensimulasikan sistem Rekening Bersama (Rekber) atau *middleman* online. Aplikasi ini dirancang untuk mengamankan transaksi antara pembeli (*Buyer*) dan penjual (*Seller*) dengan bantuan verifikasi dari pihak ketiga (*Admin*). 

Proyek ini dibangun menggunakan bahasa pemrograman **Java** dengan menerapkan prinsip-prinsip utama **Object-Oriented Programming (OOP)** secara menyeluruh tanpa pustaka pihak ketiga.

---

## 🛠️ Pemenuhan Kriteria Batasan OOP

Aplikasi ini memenuhi seluruh pilar dan ketentuan OOP sebagai berikut:

1. **Class dan Object**: Representasi entitas dunia nyata menjadi cetak biru kode (e.g., `Transaction`, `User`).
2. **Encapsulation**: Semua atribut diatur menggunakan *access modifier* `private`. Akses data dimediasi secara aman melalui metode *Getter* dan *Setter*.
3. **Inheritance**: Superclass abstrak `User` mewariskan atribut serta perilakunya ke subclass spesifik: `Buyer`, `Seller`, dan `Admin`.
4. **Abstract Class**: `User` dideklarasikan sebagai kelas abstrak dengan metode abstrak `tampilMenu()`, memastikan kelas ini tidak dapat diinstansiasi langsung melainkan harus diturunkan.
5. **Interface**: Interface `Payment` menyediakan kontrak metode abstrak `bayar()` yang wajib diimplementasikan oleh modul transaksi.
6. **Polymorphism**: Diterapkan pada pemanggilan metode `tampilMenu()` yang menghasilkan perilaku dan tampilan menu berbeda secara dinamis tergantung pada tipe objek `User` yang sedang aktif.
7. **Overloading**: Metode `login()` diimplementasikan dengan teknik *method overloading* (variasi parameter input) untuk memberikan fleksibilitas mekanisme otentikasi.
8. **ArrayList / Array of Objects**: Menggunakan koleksi dinamis `ArrayList<Transaction>` di dalam sistem untuk mengelola data transaksi secara *real-time* di memori.
9. **Scanner Input & Looping Menu**: Menggunakan `java.util.Scanner` untuk menangkap input terminal, dibungkus dalam blok perulangan `do-while` untuk menjaga siklus aplikasi tetap berjalan hingga pengguna memilih keluar.

---

## 👥 Peran Sistem & Alur Fitur

### 1. Buyer (Pembeli)
* **Login**: Masuk ke dasbor pembeli.
* **Membuat Transaksi**: Menginisiasi transaksi rekber baru dengan memasukkan nama barang dan harga. Status awal otomatis menjadi `MENUNGGU_PEMBAYARAN`.
* **Melihat Transaksi**: Memantau daftar transaksi pribadi beserta riwayat statusnya.
* **Konfirmasi Barang Diterima**: Mengubah status dari `DIKIRIM` menjadi `SELESAI` setelah fisik barang sampai dengan aman.

### 2. Seller (Penjual)
* **Login**: Masuk ke dasbor penjual.
* **Melihat Pesanan**: Memantau daftar barang milik penjual yang telah dibeli atau dilelang lewat rekber.
* **Input Nomor Resi**: Memasukkan bukti pengiriman logistik setelah barang diserahkan ke kurir.
* **Mengubah Status Pengiriman**: Memperbarui status transaksi menjadi `DIKIRIM` setelah nomor resi diinput.

### 3. Admin (Pengawas)
* **Login**: Masuk ke dasbor sistem konsol admin.
* **Verifikasi Pembayaran**: Memvalidasi dana yang dikirim oleh Buyer ke rekening penampungan SafePay. Mengubah status transaksi dari `MENUNGGU_PEMBAYARAN` menjadi `SUDAH_DIBAYAR`.
* **Lepas Dana ke Seller**: Mentransfer dana dari SafePay ke dompet Seller setelah transaksi berstatus `SELESAI`.
* **Melihat Semua Transaksi**: Memantau seluruh aktivitas log data transaksi global yang terjadi di dalam sistem.

---

## 🔄 Alur Siklus Status Transaksi (`enum Status`)

Proses pengamanan dana menggunakan mesin status (*state machine*) terikat melalui data koleksi `enum`:
```text
[MENUNGGU_PEMBAYARAN] ──(Admin Verifikasi)──> [SUDAH_DIBAYAR] ──(Seller Input Resi)──> [DIKIRIM] ──(Buyer Konfirmasi)──> [SELESAI]
