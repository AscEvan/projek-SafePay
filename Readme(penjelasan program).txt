program Java berbasis Object Oriented Programming (OOP) dengan tema “SafePay - Sistem Rekber / Middleman Online”.

Program berjalan di terminal/console menggunakan Scanner dan looping menu.

Program menerapkan konsep berikut:
- Class dan Object
- Encapsulation
- Inheritance
- Polymorphism
- Overloading
- Abstract Class
- Interface
- ArrayList / Array of Objects
- Scanner input
- Looping menu

Deskripsi sistem:
Sistem rekber digunakan sebagai perantara transaksi online antara buyer dan seller agar transaksi lebih aman.

Role dalam sistem:
1. Buyer
2. Seller
3. Admin

Fitur Buyer:
- Login
- Membuat transaksi
- Melihat transaksi
- Konfirmasi barang diterima

Fitur Seller:
- Login
- Melihat pesanan
- Input nomor resi
- Mengubah status pengiriman

Fitur Admin:
- Login
- Verifikasi pembayaran
- Lepas dana ke seller
- Melihat semua transaksi

Ketentuan OOP:
1. Buat abstract class User
   - atribut username dan password
   - method abstract tampilMenu()

2. Buyer, Seller, dan Admin harus extends User

3. Buat interface Payment
   - method bayar()

4. Class Transaction implements Payment

5. Gunakan polymorphism pada method tampilMenu()

6. Gunakan overloading pada method login()

7. Gunakan encapsulation dengan private attribute dan getter setter

8. Gunakan ArrayList untuk menyimpan transaksi

9. Gunakan Scanner untuk input user

10. Gunakan looping do-while untuk menu

Data transaksi minimal memiliki:
- ID transaksi otomatis
- Nama barang
- Harga
- Status transaksi
- Nomor resi

Tambahkan enum Status:
- MENUNGGU_PEMBAYARAN
- SUDAH_DIBAYAR
- DIKIRIM
- SELESAI

Struktur menu:
Menu utama:
1. Login Buyer
2. Login Seller
3. Login Admin
4. Exit

