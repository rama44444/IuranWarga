package com.mycompany.iuwar.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 *
 * @author Ramadian
 */

public class WargaModel {

    private static final double TARIF_KEBERSIHAN_PER_ORANG = 3000;
    private static final double TARIF_KEAMANAN_PER_RUMAH = 25000;
    private static final String FORMAT_ID_WARGA = "W%03d";

    private final ObservableList<Warga> daftarWarga = FXCollections.observableArrayList();
    private final IuranKebersihan kebersihan = new IuranKebersihan(TARIF_KEBERSIHAN_PER_ORANG);
    private final IuranKeamanan keamanan = new IuranKeamanan(TARIF_KEAMANAN_PER_RUMAH);
    private int counterId = 1;

    public ObservableList<Warga> getDaftarWarga() {
        return daftarWarga;
    }

    public Warga tambahWarga(String nama, String noRumah, int jumlahPenghuni) {
        String id = String.format(FORMAT_ID_WARGA, counterId++);
        Warga warga = new Warga(id, nama, noRumah, jumlahPenghuni);
        daftarWarga.add(warga);
        return warga;
    }

    public void hapusWarga(Warga warga) {
        daftarWarga.remove(warga);
    }

    public double hitungIuranKebersihan(Warga warga) {
        return kebersihan.hitungTotalIuran(warga.getJumlahPenghuni());
    }

    public double hitungIuranKeamanan(Warga warga) {
        return keamanan.hitungTotalIuran(warga.getJumlahPenghuni());
    }

    public double hitungTotalIuran(Warga warga) {
        return hitungIuranKebersihan(warga) + hitungIuranKeamanan(warga);
    }

    public double hitungTotalSemuaIuran() {
        double total = 0;
        for (Warga warga : daftarWarga) {
            total += hitungTotalIuran(warga);
        }
        return total;
    }

    public double getTarifKebersihan() {
        return kebersihan.getTarifDasar();
    }

    public double getTarifKeamanan() {
        return keamanan.getTarifDasar();
    }
}