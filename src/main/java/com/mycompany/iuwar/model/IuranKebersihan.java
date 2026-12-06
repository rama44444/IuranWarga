package com.mycompany.iuwar.model;

import com.mycompany.iuwar.model.Iuran;

/**
 *
 * @author Ramadian
 */
public class IuranKebersihan extends Iuran {
    
    public IuranKebersihan(double tarifPerOrang) {
        super("Kebersihan", tarifPerOrang);
    }
    
    @Override
    public double hitungTotalIuran(int jumlahPenghuni) {
        return getTarifDasar() * jumlahPenghuni;
    }
}
