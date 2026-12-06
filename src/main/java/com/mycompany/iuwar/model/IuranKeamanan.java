package com.mycompany.iuwar.model;

/**
 * Iuran keamanan: tarif tetap per rumah, tidak bergantung jumlah penghuni.
 */
public class IuranKeamanan extends Iuran {

    /**
     * @param tarifTetap tarif keamanan per rumah dalam rupiah
     */
    public IuranKeamanan(double tarifTetap) {
        super("Keamanan", tarifTetap);
    }

    /**
     * @param jumlahPenghuni jumlah penghuni (tidak mempengaruhi hasil)
     * @return tarif tetap per rumah
     */
    @Override
    public double hitungTotalIuran(int jumlahPenghuni) {
        return getTarifDasar();
    }
}