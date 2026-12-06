# IuWar - Aplikasi Iuran Warga

Aplikasi desktop berbasis **JavaFX** untuk mencatat data warga dan menghitung
iuran bulanan (kebersihan dan keamanan). Dibuat sebagai project akhir mata kuliah
Pemrograman Berorientasi Objek, S1 Sistem Informasi, Universitas Lampung.

## Fitur

- Menambah dan menghapus data warga melalui form dan tabel.
- Perhitungan otomatis iuran kebersihan, iuran keamanan, dan total per warga.
- Ringkasan jumlah warga dan total seluruh iuran.
- Validasi input dengan pesan kesalahan yang jelas (Alert).
- ID warga otomatis (W001, W002, dst).
- **Pengaturan tarif dari GUI**: tarif kebersihan dan keamanan dapat diubah,
  langsung berlaku untuk semua warga.
- **Penyimpanan tarif ke file** (`tarif.txt`): tarif yang sudah diatur tetap
  tersimpan saat aplikasi ditutup dan dimuat kembali saat dibuka.

## Aturan Perhitungan

| Iuran | Aturan | Tarif awal |
|---|---|---|
| Kebersihan | tarif x jumlah penghuni | Rp3.000 / orang |
| Keamanan | tarif tetap per rumah | Rp25.000 / rumah |

Contoh (tarif awal): 4 penghuni = (4 x 3.000) + 25.000 = **Rp37.000**.

## Aturan Validasi

| Data | Aturan |
|---|---|
| Nama | 2-50 karakter; hanya huruf, spasi, titik, dan apostrof |
| No Rumah | format `huruf-angka` (contoh `A-12`); huruf kecil otomatis jadi kapital; tidak boleh duplikat |
| Jumlah Penghuni | bilangan bulat 1-20 |
| Tarif | bilangan bulat Rp0 - Rp1.000.000 |

## Arsitektur MVC

```
com.mycompany.iuwar
├── Main.java                    # titik masuk, merangkai Model-View-Controller
├── model/                       # data dan logika bisnis
│   ├── Warga.java               # data seorang warga
│   ├── Iuran.java               # kelas abstract jenis iuran
│   ├── IuranKebersihan.java     # turunan Iuran (per orang)
│   ├── IuranKeamanan.java       # turunan Iuran (tetap per rumah)
│   ├── WargaModel.java          # daftar warga, validasi, perhitungan, ubah tarif
│   └── PenyimpananTarif.java    # simpan/muat tarif ke file teks
├── view/                        # tampilan JavaFX tanpa logika bisnis
│   ├── WargaView.java           # form, tombol, tabel, dialog
│   └── FormatRupiah.java        # pemformat angka ke rupiah
└── controller/
    └── WargaController.java     # menangani event, menghubungkan Model dan View
```

- **Model**: menyimpan data dan semua aturan (validasi dan hitung). Tidak mengenal tampilan.
- **View**: hanya menampilkan komponen dan mengambil isian pengguna.
- **Controller**: menerima aksi tombol, memanggil Model, menampilkan hasil atau pesan error.

Konsep OOP yang dipakai: encapsulation, inheritance, polymorphism (`Iuran` abstract),
abstraction, exception handling (try-catch, try-with-resources), collection
(`ObservableList`), dan File I/O.

## Prasyarat

- JDK 17 atau lebih baru
- Apache Maven 3.8+ (atau NetBeans yang sudah menyertakan Maven)
- Koneksi internet saat build pertama (mengunduh JavaFX dan JUnit)

## Cara Menjalankan Program

Lewat terminal di folder project:

```bash
mvn clean javafx:run
```

Atau lewat NetBeans: buka project, klik kanan **IuWar**, pilih **Run**.
File `tarif.txt` dibuat otomatis di folder project saat tarif pertama kali disimpan.

## Cara Menjalankan Pengujian

```bash
mvn test
```

Atau di NetBeans: klik kanan project lalu pilih **Test** (Alt+F6).
Pengujian memakai **JUnit 5** dan mencakup skenario normal, kasus batas, dan exception:
`WargaModelTest` (perhitungan, ID, validasi, ubah tarif), `IuranTest` (polymorphism
kelas iuran), dan `PenyimpananTarifTest` (simpan/muat file, file rusak, folder tidak ada).
Semua test berstatus **Passed**.

## Debugging dan Code Review

- **Debugging**: alur tambah warga dan perhitungan iuran diverifikasi dengan debugger
  NetBeans (breakpoint pada `WargaModel.tambahWarga` dan `hitungTotalIuran`,
  Step Over/Step Into, panel Variables).
- **Bug yang ditemukan dan diperbaiki**:
  1. Setter `setNama()` dan `setNoRumah()` pada `Warga` tidak memiliki parameter sehingga
     tidak mengubah data (diperbaiki dengan menambah parameter).
  2. Pengecekan data hanya ada di Controller dan tidak lengkap; dipindah ke Model agar bisa diuji.
- **Code review internal (code smell yang diperbaiki)**:
  God Class (`Main` menampung semua logika) dipecah menjadi MVC; magic number diganti
  konstanta bernama; duplikasi pemanggilan hitung iuran dipusatkan di `WargaModel`;
  dead code dan file FXML sisa template dihapus; `Iuran` dijadikan abstract.

## Pengembang

RAMADIAN PASESA
2517052034
