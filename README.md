# 🍔 FoodGo

**FoodGo** adalah aplikasi sistem manajemen dan pemesanan makanan berbasis desktop yang dikembangkan menggunakan Java. Project ini dibuat secara kolaboratif sebagai pemenuhan tugas perkuliahan di **Universitas Pamulang (UNPAM)**.

## 🔗 Repositori

GitHub Repository:
https://github.com/ridho11-ikhsan/foodgo

---

## 👥 Anggota Kelompok

Project ini dikerjakan oleh:

1. **Deden Jamaludin**
2. **Intan Maharani**
3. **Maya Cintia Olivierra**
4. **Ridho Iksan**

---

## 🛠️ Teknologi & Tools yang Digunakan

* **Java** — Bahasa pemrograman utama dalam pengembangan aplikasi.
* **NetBeans IDE** — Digunakan untuk merancang antarmuka pengguna (GUI) dan menulis logika aplikasi.
* **MySQL (phpMyAdmin)** — Digunakan sebagai sistem manajemen basis data relasional.
* **MySQL JDBC Driver (Connector/J)** — Digunakan sebagai penghubung antara aplikasi Java dan database MySQL.

---

## 🗄️ Struktur Database

Aplikasi menggunakan database dengan nama **`db_foodgo`** yang terdiri dari beberapa tabel berikut:

| Tabel               | Deskripsi                                                             |
| ------------------- | --------------------------------------------------------------------- |
| `tb_detail_pesanan` | Menyimpan rincian setiap item atau menu yang dipesan.                 |
| `tb_menu`           | Menyimpan daftar makanan dan minuman beserta informasi seperti harga. |
| `tb_pengguna`       | Menyimpan data pengguna atau admin yang dapat mengakses sistem.       |
| `tb_pesanan`        | Menyimpan data transaksi dan informasi pesanan secara keseluruhan.    |

---

## 🚀 Cara Menjalankan Project

### 1. Clone Repository

Jalankan perintah berikut melalui Terminal atau Command Prompt:

```bash
git clone https://github.com/ridho11-ikhsan/foodgo.git
```

### 2. Siapkan Database

1. Buka **XAMPP** dan jalankan modul **Apache** serta **MySQL**.
2. Buka **phpMyAdmin** melalui browser:

```
http://localhost/phpmyadmin/
```

3. Buat database baru dengan nama:

```
db_foodgo
```

4. Import file database SQL yang tersedia di dalam project ke database tersebut.

---

### 3. Buka Project di NetBeans

1. Jalankan **NetBeans IDE**.
2. Pilih menu:

```
File → Open Project
```

3. Pilih folder project **foodgo** yang sudah di-clone.

---

### 4. Konfigurasi Database dan Library

* Pastikan **MySQL JDBC Driver (Connector/J)** telah ditambahkan ke bagian **Libraries** pada NetBeans.
* Periksa file koneksi database pada source code dan sesuaikan konfigurasi berikut:

  * Database: `db_foodgo`
  * Username: `root`
  * Password: *(kosongkan jika menggunakan konfigurasi default XAMPP)*

---

### 5. Jalankan Aplikasi

* Klik kanan pada **Main Class** aplikasi.
* Pilih **Run File** atau gunakan shortcut:

```
Shift + F6
```

Aplikasi **FoodGo** akan berjalan apabila seluruh konfigurasi database dan library telah sesuai.

---

## 📌 Catatan

Dokumentasi ini dibuat sebagai bagian dari pemenuhan **tugas perkuliahan Universitas Pamulang (UNPAM)**.
