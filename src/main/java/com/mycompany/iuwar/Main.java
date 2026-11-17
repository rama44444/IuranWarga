package com.mycompany.iuwar;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.text.NumberFormat;
import java.util.Locale;

public class Main extends Application {

    // Data & tarif (dari base code tugas sebelumnya)
    private final ObservableList<warga> daftarWarga = FXCollections.observableArrayList();
    private final IuranKebersihan kebersihan = new IuranKebersihan(3000); // Rp3.000 / orang
    private final IuranKeamanan keamanan = new IuranKeamanan(25000);      // Rp25.000 flat
    private int counterID = 1;

    private TextField tfNama;
    private TextField tfNoRumah;
    private TextField tfPenghuni;
    private TableView<warga> tabel;
    private Label lblTotal;

    @Override
    public void start(Stage stage) {
        // ===== TAHAP 1: Desain antarmuka =====
        Label judul = new Label("IUWAR - Iuran Warga");
        judul.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        Label lblTarif = new Label("Tarif: Kebersihan " + rupiah(kebersihan.getTarifDasar())
                + " / orang  |  Keamanan " + rupiah(keamanan.getTarifDasar()) + " / rumah");

        tfNama = new TextField();
        tfNama.setPromptText("Contoh: Budi Santoso");
        tfNoRumah = new TextField();
        tfNoRumah.setPromptText("Contoh: A-12");
        tfPenghuni = new TextField();
        tfPenghuni.setPromptText("Contoh: 4");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.add(new Label("Nama Warga"), 0, 0);
        form.add(tfNama, 1, 0);
        form.add(new Label("No Rumah"), 0, 1);
        form.add(tfNoRumah, 1, 1);
        form.add(new Label("Jumlah Penghuni"), 0, 2);
        form.add(tfPenghuni, 1, 2);

        Button btnTambah = new Button("Tambah Warga");
        Button btnHapus = new Button("Hapus Terpilih");
        Button btnReset = new Button("Reset Form");
        HBox tombol = new HBox(10, btnTambah, btnHapus, btnReset);

        // Tabel
        tabel = new TableView<>(daftarWarga);
        tabel.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tabel.setPlaceholder(new Label("Belum ada data warga."));

        TableColumn<warga, String> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getIdWarga()));

        TableColumn<warga, String> colNama = new TableColumn<>("Nama");
        colNama.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNama()));

        TableColumn<warga, String> colRumah = new TableColumn<>("No Rumah");
        colRumah.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNoRumah()));

        TableColumn<warga, String> colPenghuni = new TableColumn<>("Penghuni");
        colPenghuni.setCellValueFactory(c -> new SimpleStringProperty(
                String.valueOf(c.getValue().getJumlahPenghuni())));

        TableColumn<warga, String> colBersih = new TableColumn<>("Kebersihan");
        colBersih.setCellValueFactory(c -> new SimpleStringProperty(
                rupiah(kebersihan.hitungTotalIuran(c.getValue().getJumlahPenghuni()))));

        TableColumn<warga, String> colAman = new TableColumn<>("Keamanan");
        colAman.setCellValueFactory(c -> new SimpleStringProperty(
                rupiah(keamanan.hitungTotalIuran(c.getValue().getJumlahPenghuni()))));

        TableColumn<warga, String> colTotal = new TableColumn<>("Total Iuran");
        colTotal.setCellValueFactory(c -> new SimpleStringProperty(
                rupiah(totalIuran(c.getValue()))));

        tabel.getColumns().addAll(colId, colNama, colRumah, colPenghuni, colBersih, colAman, colTotal);
        tabel.setPrefHeight(260);

        lblTotal = new Label();
        lblTotal.setStyle("-fx-font-weight: bold;");
        perbaruiTotal();

        // ===== TAHAP 2: Event handling =====
        btnTambah.setOnAction(e -> tambahWarga());
        btnHapus.setOnAction(e -> hapusWarga());
        btnReset.setOnAction(e -> kosongkanForm());

        VBox root = new VBox(12, judul, lblTarif, form, tombol, tabel, lblTotal);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.TOP_LEFT);

        stage.setTitle("IUWAR - Iuran Warga");
        stage.setScene(new Scene(root, 760, 620));
        stage.show();
    }

    private void tambahWarga() {
        String nama = tfNama.getText().trim();
        String noRumah = tfNoRumah.getText().trim();
        String penghuniText = tfPenghuni.getText().trim();

        // ===== TAHAP 3: Validasi & Alert =====
        if (nama.isEmpty() || noRumah.isEmpty() || penghuniText.isEmpty()) {
            tampilAlert(AlertType.WARNING, "Data Belum Lengkap",
                    "Semua kolom (Nama, No Rumah, Jumlah Penghuni) wajib diisi!");
            return;
        }

        int penghuni;
        try {
            penghuni = Integer.parseInt(penghuniText);
        } catch (NumberFormatException ex) {
            tampilAlert(AlertType.ERROR, "Format Salah",
                    "Jumlah Penghuni harus berupa angka bulat, contoh: 4");
            return;
        }

        if (penghuni <= 0) {
            tampilAlert(AlertType.WARNING, "Nilai Tidak Valid",
                    "Jumlah Penghuni harus lebih dari 0!");
            return;
        }

        String id = String.format("W%03d", counterID++);
        warga w = new warga(id, nama, noRumah, penghuni);
        daftarWarga.add(w);

        tampilAlert(AlertType.INFORMATION, "Berhasil",
                "Data warga berhasil ditambahkan!\n\n" + nama + " (" + id + ")\n"
                + "Total iuran: " + rupiah(totalIuran(w)));
        kosongkanForm();
        perbaruiTotal();
    }

    private void hapusWarga() {
        warga terpilih = tabel.getSelectionModel().getSelectedItem();
        if (terpilih == null) {
            tampilAlert(AlertType.WARNING, "Tidak Ada Pilihan",
                    "Pilih dulu baris warga yang ingin dihapus.");
            return;
        }
        daftarWarga.remove(terpilih);
        perbaruiTotal();
    }

    private void kosongkanForm() {
        tfNama.clear();
        tfNoRumah.clear();
        tfPenghuni.clear();
        tfNama.requestFocus();
    }

    private double totalIuran(warga w) {
        return kebersihan.hitungTotalIuran(w.getJumlahPenghuni())
                + keamanan.hitungTotalIuran(w.getJumlahPenghuni());
    }

    private void perbaruiTotal() {
        double semua = 0;
        for (warga w : daftarWarga) {
            semua += totalIuran(w);
        }
        lblTotal.setText("Jumlah warga: " + daftarWarga.size()
                + "   |   Total seluruh iuran: " + rupiah(semua));
    }

    private void tampilAlert(AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(judul);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    private String rupiah(double nilai) {
        return "Rp" + NumberFormat.getInstance(new Locale("id", "ID")).format((long) nilai);
    }

    public static void main(String[] args) {
        launch(args);
    }
}