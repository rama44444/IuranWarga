# IuWar - Aplikasi Iuran Warga

Aplikasi desktop berbasis **JavaFX** untuk mencatat data warga dan menghitung
iuran bulanan (kebersihan dan keamanan). Dibuat sebagai project akhir mata kuliah
Pemrograman Berorientasi Objek, S1 Sistem Informasi, Universitas Lampung.

## Fitur

- Menambah dan menghapus data warga melalui form dan tabel.
- Perhitungan otomatis iuran kebersihan, iuran keamanan, dan total per warga.
- Ringkasan jumlah warga dan total seluruh iuran.
- Validasi input dengan pesan kesalahan yang jelas (Alert).
- ID warga otomatis (W001, W002, dst) yang tetap berlanjut setelah aplikasi dibuka ulang.
- **Pengaturan tarif dari GUI**: tarif kebersihan dan keamanan dapat diubah,
  langsung berlaku untuk semua warga.
- **Penyimpanan data ke file (File I/O)**:
  - `tarif.txt` menyimpan tarif yang sudah diatur.
  - `warga.txt` menyimpan daftar warga; file diperbarui setiap kali warga
    ditambah atau dihapus.
  - Keduanya dimuat otomatis saat aplikasi dibuka, sehingga data tidak hilang
    ketika aplikasi ditutup.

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

Semua aturan validasi berada di lapisan Model sehingga dapat diuji dengan unit test.

## Format File Penyimpanan

File dibuat otomatis di folder tempat aplikasi dijalankan (folder project).

`tarif.txt` berisi dua baris: tarif kebersihan lalu tarif keamanan.

```
3000
25000
```

`warga.txt` berisi satu warga per baris dengan format `id;nama;noRumah;jumlahPenghuni`.

```
W001;Budi Santoso;A-12;4
W002;Siti Aminah;B-3;2
```

Jika file belum ada, aplikasi memakai tarif awal dan daftar warga kosong. Baris
yang rusak pada `warga.txt` dilewati tanpa membuat aplikasi berhenti. Kedua file
tidak ikut di-commit (lihat `.gitignore`) karena berisi data lokal.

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
│   ├── PenyimpananTarif.java    # simpan/muat tarif ke file teks
│   └── PenyimpananWarga.java    # simpan/muat daftar warga ke file teks
├── view/                        # tampilan JavaFX tanpa logika bisnis
│   ├── WargaView.java           # form, tombol, tabel, dialog
│   └── FormatRupiah.java        # pemformat angka ke rupiah
└── controller/
    └── WargaController.java     # menangani event, menghubungkan Model dan View
```

- **Model**: menyimpan data dan semua aturan (validasi dan hitung), serta
  membaca/menulis file penyimpanan. Tidak mengenal tampilan.
- **View**: hanya menampilkan komponen dan mengambil isian pengguna.
- **Controller**: menerima aksi tombol, memanggil Model, menampilkan hasil atau
  pesan error, dan memicu penyimpanan ke file.

Konsep OOP yang dipakai: encapsulation, inheritance, polymorphism (`Iuran` abstract
dengan dua turunan), abstraction, exception handling (try-catch, try-with-resources),
collection (`ObservableList`, `List`), dan File I/O.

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

## Cara Menjalankan Pengujian

```bash
mvn test
```

Atau di NetBeans: klik kanan project lalu pilih **Test** (Alt+F6).

Pengujian memakai **JUnit 5** dan mencakup skenario normal, kasus batas, dan exception:

| Berkas test | Yang diuji |
|---|---|
| `WargaModelTest` | perhitungan iuran, ID otomatis, validasi nama/no rumah/penghuni, ubah tarif |
| `WargaModelPemulihanTest` | pemulihan daftar warga dan kelanjutan penomoran ID |
| `IuranTest` | polymorphism kelas iuran |
| `PenyimpananTarifTest` | simpan/muat tarif, file rusak, file tidak ada |
| `PenyimpananWargaTest` | simpan/muat warga, baris rusak, folder tidak ada |

Semua test berstatus **Passed**. Test file memakai folder sementara (`@TempDir`)
sehingga tidak mengotori project.

## Debugging dan Code Review

- **Debugging**: alur tambah warga dan perhitungan iuran diverifikasi dengan debugger
  NetBeans (breakpoint pada `WargaModel.tambahWarga` dan `hitungTotalIuran`,
  Step Over/Step Into, panel Variables).
- **Bug yang ditemukan dan diperbaiki**:
  1. Setter `setNama()` dan `setNoRumah()` pada `Warga` tidak memiliki parameter sehingga
     tidak mengubah data (diperbaiki dengan menambah parameter).
  2. Pengecekan data hanya ada di Controller dan tidak lengkap; dipindah ke Model agar
     bisa diuji.
  3. Data warga hilang setiap aplikasi ditutup; diperbaiki dengan menambah
     `PenyimpananWarga` dan pemulihan penomoran ID.
- **Code review internal (code smell yang diperbaiki)**:
  God Class (`Main` menampung semua logika) dipecah menjadi MVC; magic number diganti
  konstanta bernama; duplikasi pemanggilan hitung iuran dipusatkan di `WargaModel`;
  dead code dan file FXML sisa template dihapus; `Iuran` dijadikan abstract.

## Dokumentasi Kode

Seluruh kelas dan method public dilengkapi Javadoc (`@param`, `@return`, `@throws`).

## Pengembang

Ramadian - 2517052034