package com.mycompany.iuwar.model;

import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Model utama aplikasi: menyimpan daftar warga, tarif iuran, aturan
 * validasi data warga, dan semua perhitungan iuran. Kelas ini tidak
 * mengenal tampilan.
 */
public class WargaModel {

    private static final double TARIF_KEBERSIHAN_AWAL = 3000;
    private static final double TARIF_KEAMANAN_AWAL = 25000;
    private static final int TARIF_MIN = 0;
    private static final int TARIF_MAKS = 1_000_000;
    private static final String FORMAT_ID_WARGA = "W%03d";
    private static final int MAKS_DIGIT_ID = 9;

    private static final int PANJANG_NAMA_MIN = 2;
    private static final int PANJANG_NAMA_MAKS = 50;
    private static final int PENGHUNI_MIN = 1;
    private static final int PENGHUNI_MAKS = 20;
    private static final Pattern POLA_NAMA = Pattern.compile("\\p{L}[\\p{L} .']*");
    private static final Pattern POLA_NO_RUMAH = Pattern.compile("[A-Z]-\\d{1,3}");

    private final ObservableList<Warga> daftarWarga = FXCollections.observableArrayList();
    private IuranKebersihan kebersihan = new IuranKebersihan(TARIF_KEBERSIHAN_AWAL);
    private IuranKeamanan keamanan = new IuranKeamanan(TARIF_KEAMANAN_AWAL);
    private int counterId = 1;

    /**
     * @return daftar warga yang dapat diamati tabel pada View
     */
    public ObservableList<Warga> getDaftarWarga() {
        return daftarWarga;
    }

    /**
     * Memvalidasi data lalu menambahkan warga baru dengan ID otomatis
     * (W001, W002, ...). Nama dirapikan (spasi berlebih dibuang) dan nomor
     * rumah diubah menjadi huruf kapital. Jika data tidak valid, tidak ada
     * warga yang ditambahkan dan ID tidak terpakai.
     *
     * @param nama           nama warga (2-50 karakter; huruf, spasi, titik, apostrof)
     * @param noRumah        nomor rumah dengan format huruf-angka, contoh "A-12"
     * @param jumlahPenghuni jumlah penghuni rumah (1-20)
     * @return objek Warga yang baru ditambahkan
     * @throws IllegalArgumentException jika nama, nomor rumah, atau jumlah
     *                                  penghuni tidak valid, atau nomor rumah sudah terdaftar
     */
    public Warga tambahWarga(String nama, String noRumah, int jumlahPenghuni) {
        String namaBersih = validasiNama(nama);
        String noRumahBersih = validasiNoRumah(noRumah);
        validasiJumlahPenghuni(jumlahPenghuni);

        String id = String.format(FORMAT_ID_WARGA, counterId++);
        Warga warga = new Warga(id, namaBersih, noRumahBersih, jumlahPenghuni);
        daftarWarga.add(warga);
        return warga;
    }

    private String validasiNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama wajib diisi.");
        }
        String bersih = nama.trim().replaceAll("\\s+", " ");
        if (bersih.length() < PANJANG_NAMA_MIN || bersih.length() > PANJANG_NAMA_MAKS) {
            throw new IllegalArgumentException(String.format(
                    "Nama harus terdiri dari %d-%d karakter.", PANJANG_NAMA_MIN, PANJANG_NAMA_MAKS));
        }
        if (!POLA_NAMA.matcher(bersih).matches()) {
            throw new IllegalArgumentException(
                    "Nama hanya boleh berisi huruf, spasi, titik, dan apostrof.");
        }
        return bersih;
    }

    private String validasiNoRumah(String noRumah) {
        if (noRumah == null || noRumah.trim().isEmpty()) {
            throw new IllegalArgumentException("No Rumah wajib diisi.");
        }
        String bersih = noRumah.trim().toUpperCase(Locale.ROOT);
        if (!POLA_NO_RUMAH.matcher(bersih).matches()) {
            throw new IllegalArgumentException(
                    "Format No Rumah harus satu huruf, tanda '-', lalu 1-3 angka. Contoh: A-12");
        }
        if (sudahTerdaftar(bersih)) {
            throw new IllegalArgumentException("No Rumah " + bersih + " sudah terdaftar.");
        }
        return bersih;
    }

    private void validasiJumlahPenghuni(int jumlahPenghuni) {
        if (jumlahPenghuni < PENGHUNI_MIN || jumlahPenghuni > PENGHUNI_MAKS) {
            throw new IllegalArgumentException(String.format(
                    "Jumlah Penghuni harus antara %d dan %d.", PENGHUNI_MIN, PENGHUNI_MAKS));
        }
    }

    private boolean sudahTerdaftar(String noRumah) {
        for (Warga warga : daftarWarga) {
            if (warga.getNoRumah().equals(noRumah)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Menghapus warga dari daftar.
     *
     * @param warga warga yang akan dihapus
     */
    public void hapusWarga(Warga warga) {
        daftarWarga.remove(warga);
    }

    /**
     * Mengganti isi daftar warga dengan data yang dimuat dari penyimpanan,
     * lalu menyesuaikan penomoran ID agar warga baru melanjutkan nomor
     * terakhir (tidak menimpa ID yang sudah ada).
     *
     * @param data daftar warga hasil pemuatan
     */
    public void pulihkanDaftarWarga(List<Warga> data) {
        daftarWarga.setAll(data);
        counterId = hitungIdBerikutnya(data);
    }

    private int hitungIdBerikutnya(List<Warga> data) {
        int terbesar = 0;
        for (Warga warga : data) {
            String angka = warga.getIdWarga().replaceAll("\\D", "");
            if (!angka.isEmpty() && angka.length() <= MAKS_DIGIT_ID) {
                terbesar = Math.max(terbesar, Integer.parseInt(angka));
            }
        }
        return terbesar + 1;
    }

    /**
     * @param warga warga yang dihitung
     * @return iuran kebersihan warga tersebut
     */
    public double hitungIuranKebersihan(Warga warga) {
        return kebersihan.hitungTotalIuran(warga.getJumlahPenghuni());
    }

    /**
     * @param warga warga yang dihitung
     * @return iuran keamanan warga tersebut
     */
    public double hitungIuranKeamanan(Warga warga) {
        return keamanan.hitungTotalIuran(warga.getJumlahPenghuni());
    }

    /**
     * @param warga warga yang dihitung
     * @return total iuran (kebersihan + keamanan) warga tersebut
     */
    public double hitungTotalIuran(Warga warga) {
        return hitungIuranKebersihan(warga) + hitungIuranKeamanan(warga);
    }

    /**
     * @return jumlah total iuran seluruh warga
     */
    public double hitungTotalSemuaIuran() {
        double total = 0;
        for (Warga warga : daftarWarga) {
            total += hitungTotalIuran(warga);
        }
        return total;
    }

    /**
     * Mengubah kedua tarif iuran. Tarif baru langsung dipakai untuk semua
     * perhitungan, termasuk warga yang sudah terdaftar. Jika salah satu tarif
     * tidak valid, tidak ada tarif yang berubah.
     *
     * @param tarifKebersihanBaru tarif kebersihan per orang (Rp0 - Rp1.000.000)
     * @param tarifKeamananBaru   tarif keamanan per rumah (Rp0 - Rp1.000.000)
     * @throws IllegalArgumentException jika salah satu tarif di luar rentang
     */
    public void ubahTarif(double tarifKebersihanBaru, double tarifKeamananBaru) {
        validasiTarif(tarifKebersihanBaru, "Tarif kebersihan");
        validasiTarif(tarifKeamananBaru, "Tarif keamanan");
        kebersihan = new IuranKebersihan(tarifKebersihanBaru);
        keamanan = new IuranKeamanan(tarifKeamananBaru);
    }

    private void validasiTarif(double tarif, String namaTarif) {
        // Ditulis dengan tanda "!" agar nilai bukan-angka (NaN) juga ditolak.
        if (!(tarif >= TARIF_MIN && tarif <= TARIF_MAKS)) {
            throw new IllegalArgumentException(String.format(Locale.forLanguageTag("id-ID"),
                    "%s harus antara Rp%,d dan Rp%,d.", namaTarif, TARIF_MIN, TARIF_MAKS));
        }
    }

    /**
     * @return tarif kebersihan per orang dalam rupiah
     */
    public double getTarifKebersihan() {
        return kebersihan.getTarifDasar();
    }

    /**
     * @return tarif keamanan per rumah dalam rupiah
     */
    public double getTarifKeamanan() {
        return keamanan.getTarifDasar();
    }
}