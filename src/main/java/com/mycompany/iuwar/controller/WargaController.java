package com.mycompany.iuwar.controller;

import com.mycompany.iuwar.model.Warga;
import com.mycompany.iuwar.model.WargaModel;
import com.mycompany.iuwar.view.FormatRupiah;
import com.mycompany.iuwar.view.WargaView;
import javafx.scene.control.Alert.AlertType;

/**
 * Controller: menerima aksi pengguna dari View, meneruskannya ke Model,
 * lalu memperbarui tampilan dengan hasilnya. Aturan validasi data berada
 * di Model; Controller hanya menampilkan pesan kesalahannya.
 */
public class WargaController {

    private final WargaModel model;
    private final WargaView view;

    /**
     * Menghubungkan Model dan View, merakit kolom tabel, memasang aksi
     * tombol, dan menampilkan data awal.
     *
     * @param model model data warga dan iuran
     * @param view  tampilan aplikasi
     */
    public WargaController(WargaModel model, WargaView view) {
        this.model = model;
        this.view = view;
        siapkanTampilan();
        pasangEvent();
        perbaruiRingkasan();
    }

    private void siapkanTampilan() {
        view.setDataTabel(model.getDaftarWarga());
        view.setInfoTarif("Tarif: Kebersihan " + FormatRupiah.format(model.getTarifKebersihan())
                + " / orang  |  Keamanan " + FormatRupiah.format(model.getTarifKeamanan())
                + " / rumah");

        view.tambahKolom("ID", Warga::getIdWarga);
        view.tambahKolom("Nama", Warga::getNama);
        view.tambahKolom("No Rumah", Warga::getNoRumah);
        view.tambahKolom("Penghuni", w -> String.valueOf(w.getJumlahPenghuni()));
        view.tambahKolom("Kebersihan", w -> FormatRupiah.format(model.hitungIuranKebersihan(w)));
        view.tambahKolom("Keamanan", w -> FormatRupiah.format(model.hitungIuranKeamanan(w)));
        view.tambahKolom("Total Iuran", w -> FormatRupiah.format(model.hitungTotalIuran(w)));
    }

    private void pasangEvent() {
        view.getBtnTambah().setOnAction(e -> tambahWarga());
        view.getBtnHapus().setOnAction(e -> hapusWarga());
        view.getBtnReset().setOnAction(e -> view.kosongkanForm());
    }

    private void tambahWarga() {
        String nama = view.getNama();
        String noRumah = view.getNoRumah();
        String penghuniText = view.getPenghuniText();

        if (nama.isEmpty() || noRumah.isEmpty() || penghuniText.isEmpty()) {
            view.tampilAlert(AlertType.WARNING, "Data Belum Lengkap",
                    "Semua kolom (Nama, No Rumah, Jumlah Penghuni) wajib diisi!");
            return;
        }

        int penghuni;
        try {
            penghuni = Integer.parseInt(penghuniText);
        } catch (NumberFormatException ex) {
            view.tampilAlert(AlertType.ERROR, "Format Salah",
                    "Jumlah Penghuni harus berupa angka bulat, contoh: 4");
            return;
        }

        Warga warga;
        try {
            warga = model.tambahWarga(nama, noRumah, penghuni);
        } catch (IllegalArgumentException ex) {
            view.tampilAlert(AlertType.WARNING, "Data Tidak Valid", ex.getMessage());
            return;
        }

        view.tampilAlert(AlertType.INFORMATION, "Berhasil",
                "Data warga berhasil ditambahkan!\n\n" + warga.getNama()
                + " (" + warga.getIdWarga() + ")\n"
                + "No Rumah: " + warga.getNoRumah() + "\n"
                + "Total iuran: " + FormatRupiah.format(model.hitungTotalIuran(warga)));
        view.kosongkanForm();
        perbaruiRingkasan();
    }

    private void hapusWarga() {
        Warga terpilih = view.getWargaTerpilih();
        if (terpilih == null) {
            view.tampilAlert(AlertType.WARNING, "Tidak Ada Pilihan",
                    "Pilih dulu baris warga yang ingin dihapus.");
            return;
        }
        model.hapusWarga(terpilih);
        perbaruiRingkasan();
    }

    private void perbaruiRingkasan() {
        view.setRingkasan("Jumlah warga: " + model.getDaftarWarga().size()
                + "   |   Total seluruh iuran: "
                + FormatRupiah.format(model.hitungTotalSemuaIuran()));
    }
}