package com.mycompany.iuwar.controller;

import com.mycompany.iuwar.model.PenyimpananTarif;
import com.mycompany.iuwar.model.PenyimpananWarga;
import com.mycompany.iuwar.model.Warga;
import com.mycompany.iuwar.model.WargaModel;
import com.mycompany.iuwar.view.FormatRupiah;
import com.mycompany.iuwar.view.WargaView;
import java.io.IOException;
import javafx.scene.control.Alert.AlertType;

/**
 * Controller: menerima aksi pengguna dari View, meneruskannya ke Model,
 * lalu memperbarui tampilan dengan hasilnya. Aturan validasi data berada
 * di Model; Controller hanya menampilkan pesan kesalahannya.
 */
public class WargaController {

    private final WargaModel model;
    private final WargaView view;
    private final PenyimpananTarif penyimpanan;
    private final PenyimpananWarga penyimpananWarga;

    /**
     * Menghubungkan Model dan View, memuat data tersimpan, merakit kolom
     * tabel, memasang aksi tombol, dan menampilkan data awal.
     *
     * @param model            model data warga dan iuran
     * @param view             tampilan aplikasi
     * @param penyimpanan      penyimpanan tarif ke file
     * @param penyimpananWarga penyimpanan daftar warga ke file
     */
    public WargaController(WargaModel model, WargaView view,
            PenyimpananTarif penyimpanan, PenyimpananWarga penyimpananWarga) {
        this.model = model;
        this.view = view;
        this.penyimpanan = penyimpanan;
        this.penyimpananWarga = penyimpananWarga;
        muatTarifTersimpan();
        model.pulihkanDaftarWarga(penyimpananWarga.muat());
        siapkanTampilan();
        pasangEvent();
        perbaruiRingkasan();
    }

    private void siapkanTampilan() {
        view.setDataTabel(model.getDaftarWarga());
        tampilkanTarif();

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
        view.getBtnSimpanTarif().setOnAction(e -> simpanTarif());
    }

    private void muatTarifTersimpan() {
        double[] tarif = penyimpanan.muat();
        if (tarif == null) {
            return; // belum ada file tarif: pakai tarif awal
        }
        try {
            model.ubahTarif(tarif[0], tarif[1]);
        } catch (IllegalArgumentException ex) {
            view.tampilAlert(AlertType.WARNING, "Tarif Tersimpan Tidak Valid",
                    ex.getMessage() + "\nAplikasi memakai tarif awal.");
        }
    }

    private void tampilkanTarif() {
        view.setInfoTarif("Tarif: Kebersihan " + FormatRupiah.format(model.getTarifKebersihan())
                + " / orang  |  Keamanan " + FormatRupiah.format(model.getTarifKeamanan())
                + " / rumah");
        view.setIsianTarif(String.valueOf((long) model.getTarifKebersihan()),
                String.valueOf((long) model.getTarifKeamanan()));
    }

    private void simpanTarif() {
        String kebersihanText = view.getTarifKebersihanText();
        String keamananText = view.getTarifKeamananText();

        if (kebersihanText.isEmpty() || keamananText.isEmpty()) {
            view.tampilAlert(AlertType.WARNING, "Data Belum Lengkap",
                    "Kedua kolom tarif wajib diisi!");
            return;
        }

        int tarifKebersihan;
        int tarifKeamanan;
        try {
            tarifKebersihan = Integer.parseInt(kebersihanText);
            tarifKeamanan = Integer.parseInt(keamananText);
        } catch (NumberFormatException ex) {
            view.tampilAlert(AlertType.ERROR, "Format Salah",
                    "Tarif harus berupa angka bulat tanpa titik atau huruf, contoh: 3000");
            return;
        }

        try {
            model.ubahTarif(tarifKebersihan, tarifKeamanan);
        } catch (IllegalArgumentException ex) {
            view.tampilAlert(AlertType.WARNING, "Tarif Tidak Valid", ex.getMessage());
            return;
        }

        tampilkanTarif();
        view.segarkanTabel();
        perbaruiRingkasan();
        simpanTarifKeFile();
    }

    private void simpanTarifKeFile() {
        try {
            penyimpanan.simpan(model.getTarifKebersihan(), model.getTarifKeamanan());
            view.tampilAlert(AlertType.INFORMATION, "Berhasil",
                    "Tarif berhasil diperbarui dan disimpan.");
        } catch (IOException ex) {
            view.tampilAlert(AlertType.ERROR, "Gagal Menyimpan",
                    "Tarif sudah berlaku, tetapi gagal disimpan ke file:\n" + ex.getMessage());
        }
    }

    private void simpanWargaKeFile() {
        try {
            penyimpananWarga.simpan(model.getDaftarWarga());
        } catch (IOException ex) {
            view.tampilAlert(AlertType.ERROR, "Gagal Menyimpan",
                    "Perubahan sudah berlaku, tetapi data warga gagal disimpan ke file:\n"
                    + ex.getMessage());
        }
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

        simpanWargaKeFile();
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
        simpanWargaKeFile();
        perbaruiRingkasan();
    }

    private void perbaruiRingkasan() {
        view.setRingkasan("Jumlah warga: " + model.getDaftarWarga().size()
                + "   |   Total seluruh iuran: "
                + FormatRupiah.format(model.hitungTotalSemuaIuran()));
    }
}