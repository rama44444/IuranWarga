package com.mycompany.iuwar.model;

/**
 * Iuran kebersihan: tarif per orang dikalikan jumlah penghuni.
 */
public class IuranKebersihan extends Iuran {

    /**
     * @param tarifPerOrang tarif kebersihan per orang dalam rupiah
     */
    public IuranKebersihan(double tarifPerOrang) {
        super("Kebersihan", tarifPerOrang);
    }

    /**
     * @param jumlahPenghuni jumlah orang yang tinggal di rumah tersebut
     * @return tarif per orang dikalikan jumlah penghuni
     */
    @Override
    public double hitungTotalIuran(int jumlahPenghuni) {
        return getTarifDasar() * jumlahPenghuni;
    }
}