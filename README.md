# POS Application

Aplikasi Kasir (Point of Sales) berbasis Java dengan implementasi Strategy Pattern untuk memudahkan manajemen transaksi.

## Struktur Proyek
- `entity`: Berisi model data (Product, User, Customer, Transaction).
- `repository`: Bertanggung jawab atas akses ke database (CRUD).
- `service`: Berisi logika bisnis dan validasi sebelum data diproses.
- `controller`: Menjadi jembatan komunikasi antara view dan service.
- `strategy`: Implementasi Design Pattern untuk metode pembayaran (Cash, dll).
- `util`: Berisi konfigurasi koneksi database.
- `view`: Berisi antarmuka pengguna (JFrame).

## Fitur Utama
- Implementasi Strategy Pattern untuk metode pembayaran.
- Arsitektur berlapis (Layered Architecture) untuk memudahkan pemeliharaan kode.
- Validasi input pada setiap lapisan service.
- Penggunaan Git untuk kontrol versi dengan alur kerja branch feature.

## Cara Menjalankan
1. Pastikan MySQL terinstall dan buat database dengan menjalankan script di `database.sql`.
2. Tambahkan JDBC Driver MySQL ke dalam *libraries* proyek Anda.
3. Jalankan aplikasi melalui kelas utama (Main).

---
*Dibuat untuk memenuhi tugas praktikum POS.*