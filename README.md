# IuWar - Aplikasi Iuran Warga

Aplikasi desktop berbasis JavaFX untuk mencatat data warga dan menghitung
iuran bulanan (kebersihan dan keamanan). Dibuat untuk project akhir mata kuliah
Pemrograman Berorientasi Objek.

## Fitur

- Tambah dan hapus data warga melalui form dan tabel.
- Perhitungan iuran kebersihan, iuran keamanan, dan total per warga.
- Ringkasan jumlah warga dan total seluruh iuran.
- Validasi input dengan pesan kesalahan.
- Tarif iuran dapat diubah dari aplikasi.
- Data disimpan ke file (`tarif.txt` dan `warga.txt`) dan dimuat kembali saat
  aplikasi dibuka.

## Aturan Iuran

| Iuran | Aturan | Tarif awal |
|---|---|---|
| Kebersihan | tarif x jumlah penghuni | Rp3.000 / orang |
| Keamanan | tarif tetap per rumah | Rp25.000 / rumah |

## Struktur MVC

```
com.mycompany.iuwar
├── Main.java
├── model/
│   ├── Warga.java
│   ├── Iuran.java
│   ├── IuranKebersihan.java
│   ├── IuranKeamanan.java
│   ├── WargaModel.java
│   ├── PenyimpananTarif.java
│   └── PenyimpananWarga.java
├── view/
│   ├── WargaView.java
│   └── FormatRupiah.java
└── controller/
    └── WargaController.java
```

- **Model**: data, validasi, perhitungan iuran, dan penyimpanan ke file.
- **View**: tampilan JavaFX, tanpa logika bisnis.
- **Controller**: menangani aksi tombol dan menghubungkan Model dengan View.

## Cara Menjalankan Program

Prasyarat: JDK 17 atau lebih baru dan Maven (atau NetBeans).

```bash
mvn clean javafx:run
```

Di NetBeans: klik kanan project, pilih **Run**.

## Cara Menjalankan Pengujian

```bash
mvn test
```

Di NetBeans: klik kanan project, pilih **Test**. Pengujian memakai JUnit 5.