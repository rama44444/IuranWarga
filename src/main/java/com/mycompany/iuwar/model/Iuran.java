package com.mycompany.iuwar.model;

/**
 * Kerangka umum sebuah jenis iuran. Cara menghitung total iuran
 * ditentukan oleh masing-masing kelas turunan.
 */



public abstract class Iuran {

    private final String namaIuran;
    private final double tarifDasar;

    /**
     * @param namaIuran  nama jenis iuran, contoh "Kebersihan"
     * @param tarifDasar tarif dasar dalam rupiah
     */
    public Iuran(String namaIuran, double tarifDasar) {
        this.namaIuran = namaIuran;
        this.tarifDasar = tarifDasar;
    }

    /**
     * @return nama jenis iuran
     */
    public String getNamaIuran() {
        return namaIuran;
    }

    /**
     * @return tarif dasar dalam rupiah
     */
    public double getTarifDasar() {
        return tarifDasar;
    }

    /**
     * Menghitung total iuran untuk satu rumah.
     *
     * @param jumlahPenghuni jumlah orang yang tinggal di rumah tersebut
     * @return total iuran dalam rupiah
     */
    public abstract double hitungTotalIuran(int jumlahPenghuni);
}