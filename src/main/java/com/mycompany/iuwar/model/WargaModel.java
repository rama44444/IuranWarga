package com.mycompany.iuwar.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Model utama aplikasi: menyimpan daftar warga, tarif iuran, dan semua
 * perhitungan iuran. Kelas ini tidak mengenal tampilan.
 */
public class WargaModel {

    private static final double TARIF_KEBERSIHAN_PER_ORANG = 3000;
    private static final double TARIF_KEAMANAN_PER_RUMAH = 25000;
    private static final String FORMAT_ID_WARGA = "W%03d";

    private final ObservableList<Warga> daftarWarga = FXCollections.observableArrayList();
    private final IuranKebersihan kebersihan = new IuranKebersihan(TARIF_KEBERSIHAN_PER_ORANG);
    private final IuranKeamanan keamanan = new IuranKeamanan(TARIF_KEAMANAN_PER_RUMAH);
    private int counterId = 1;

    /**
     * @return daftar warga yang dapat diamati tabel pada View
     */
    public ObservableList<Warga> getDaftarWarga() {
        return daftarWarga;
    }

    /**
     * Menambahkan warga baru dan membuatkan ID otomatis (W001, W002, ...).
     *
     * @param nama           nama warga
     * @param noRumah        nomor rumah warga
     * @param jumlahPenghuni jumlah penghuni rumah
     * @return objek Warga yang baru ditambahkan
     */
    public Warga tambahWarga(String nama, String noRumah, int jumlahPenghuni) {
        String id = String.format(FORMAT_ID_WARGA, counterId++);
        Warga warga = new Warga(id, nama, noRumah, jumlahPenghuni);
        daftarWarga.add(warga);
        return warga;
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