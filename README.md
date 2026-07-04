# Kost Manager

Kost Manager adalah aplikasi Android sederhana untuk membantu pemilik kost mengelola informasi dasar kost. Aplikasi ini dibuat menggunakan Kotlin dan XML layout, dengan alur utama berupa halaman login dan dashboard pemilik kost.

## Fitur

- Login pemilik kost dengan validasi email dan password.
- Dashboard sederhana untuk menampilkan sapaan pemilik kost.
- Ringkasan jumlah kamar dan kamar yang tersedia.
- Tombol menu utama untuk:
  - Manajemen Kamar
  - Data Penyewa
  - Pembayaran
- Navigasi bawah sederhana untuk Home, Kamar, Bayar, dan Profil.

## Akun Demo

Gunakan akun berikut untuk masuk ke aplikasi:

```text
Email    : owner@gmail.com
Password : 123456
```

Jika email atau password kosong, aplikasi akan menampilkan pesan error pada kolom input. Jika data login salah, aplikasi akan menampilkan pesan bahwa email atau password tidak sesuai.

## Struktur File

```text
.
├── android_manifest.xml
├── activity_login.xml
├── activity_home.xml
├── loginActivity.kt
└── homeActivity.kt
```

Keterangan file:

- `loginActivity.kt` berisi logika halaman login, validasi input, dan perpindahan ke halaman utama.
- `homeActivity.kt` berisi logika dashboard, data ringkasan kamar, dan aksi tombol menu.
- `activity_login.xml` berisi tampilan halaman login.
- `activity_home.xml` berisi tampilan dashboard dan navigasi bawah.
- `android_manifest.xml` berisi konfigurasi Activity aplikasi.

## Alur Aplikasi

1. Aplikasi dibuka melalui `LoginActivity`.
2. Pengguna memasukkan email dan password.
3. Jika login berhasil, aplikasi berpindah ke `HomeActivity`.
4. Dashboard menampilkan total kamar, jumlah kamar tersedia, dan menu utama.
5. Tombol menu saat ini masih menampilkan pesan `Toast` sebagai penanda fitur.

## Cara Menjalankan

1. Buka proyek menggunakan Android Studio.
2. Pastikan file Kotlin berada pada package:

```text
com.example.kostmanager
```

3. Pastikan layout XML terhubung dengan nama resource berikut:

```text
activity_login.xml
activity_home.xml
```

4. Jalankan aplikasi pada emulator atau perangkat Android.
5. Login menggunakan akun demo yang tersedia di bagian "Akun Demo".

## Teknologi

- Kotlin
- Android XML Layout
- Android AppCompat
- Toast untuk pesan singkat
- Intent untuk perpindahan halaman

## Status Pengembangan

Aplikasi saat ini masih berupa prototipe dasar. Beberapa fitur belum memiliki halaman atau penyimpanan data, seperti:

- Registrasi akun.
- Manajemen data kamar.
- Manajemen data penyewa.
- Pencatatan pembayaran.
- Database lokal atau online.
- Halaman profil.

## Rencana Pengembangan

Pengembangan berikutnya dapat difokuskan pada:

- Menambahkan database menggunakan Room atau Firebase.
- Membuat halaman CRUD untuk kamar.
- Membuat halaman data penyewa.
- Membuat fitur status pembayaran bulanan.
- Menambahkan autentikasi yang lebih aman.
- Menambahkan desain UI yang lebih konsisten.

## Catatan

Data dashboard saat ini masih bersifat statis:

```text
Total Kamar      : 20
Kamar Tersedia   : 5
```

Nilai tersebut dapat dikembangkan agar berasal dari database ketika fitur penyimpanan data sudah ditambahkan.
