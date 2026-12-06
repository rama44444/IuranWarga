package com.mycompany.iuwar.view;

import com.mycompany.iuwar.model.Warga;
import java.util.function.Function;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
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

/**
 * Tampilan (View) aplikasi IUWAR. Kelas ini hanya membangun komponen
 * antarmuka dan menyediakan akses ke komponen tersebut. Tidak ada logika
 * bisnis di sini; semua aksi pengguna diteruskan ke Controller.
 */
public class WargaView {

    /** Nama aplikasi yang tampil di judul jendela dan judul halaman. */
    public static final String JUDUL_APLIKASI = "IUWAR - Iuran Warga";

    private static final String STYLE_JUDUL = "-fx-font-size: 22px; -fx-font-weight: bold;";
    private static final String STYLE_RINGKASAN = "-fx-font-weight: bold;";
    private static final double JARAK_ANTAR_BAGIAN = 12;
    private static final double JARAK_FORM = 10;
    private static final double PADDING_ROOT = 20;
    private static final double TINGGI_TABEL = 260;
    private static final double LEBAR_KOLOM_TARIF = 90;

    private final VBox root;
    private final TextField tfNama = new TextField();
    private final TextField tfNoRumah = new TextField();
    private final TextField tfPenghuni = new TextField();
    private final Button btnTambah = new Button("Tambah Warga");
    private final Button btnHapus = new Button("Hapus Terpilih");
    private final Button btnReset = new Button("Reset Form");
    private final TextField tfTarifKebersihan = new TextField();
    private final TextField tfTarifKeamanan = new TextField();
    private final Button btnSimpanTarif = new Button("Simpan Tarif");
    private final TableView<Warga> tabel = new TableView<>();
    private final Label lblTarif = new Label();
    private final Label lblRingkasan = new Label();

    /**
     * Membangun seluruh komponen tampilan dan merakitnya ke dalam satu
     * layout utama.
     */
    public WargaView() {
        Label judul = new Label(JUDUL_APLIKASI);
        judul.setStyle(STYLE_JUDUL);

        siapkanTabel();
        lblRingkasan.setStyle(STYLE_RINGKASAN);

        root = new VBox(JARAK_ANTAR_BAGIAN,
                judul, lblTarif, buatPengaturanTarif(), buatForm(), buatBarisTombol(), tabel, lblRingkasan);
        root.setPadding(new Insets(PADDING_ROOT));
        root.setAlignment(Pos.TOP_LEFT);
    }

    private HBox buatPengaturanTarif() {
        tfTarifKebersihan.setPrefWidth(LEBAR_KOLOM_TARIF);
        tfTarifKeamanan.setPrefWidth(LEBAR_KOLOM_TARIF);

        HBox baris = new HBox(JARAK_FORM,
                new Label("Tarif Kebersihan (Rp/orang)"), tfTarifKebersihan,
                new Label("Tarif Keamanan (Rp/rumah)"), tfTarifKeamanan,
                btnSimpanTarif);
        baris.setAlignment(Pos.CENTER_LEFT);
        return baris;
    }

    private GridPane buatForm() {
        tfNama.setPromptText("Contoh: Budi Santoso");
        tfNoRumah.setPromptText("Contoh: A-12");
        tfPenghuni.setPromptText("Contoh: 4");

        GridPane form = new GridPane();
        form.setHgap(JARAK_FORM);
        form.setVgap(JARAK_FORM);
        form.add(new Label("Nama Warga"), 0, 0);
        form.add(tfNama, 1, 0);
        form.add(new Label("No Rumah"), 0, 1);
        form.add(tfNoRumah, 1, 1);
        form.add(new Label("Jumlah Penghuni"), 0, 2);
        form.add(tfPenghuni, 1, 2);
        return form;
    }

    private HBox buatBarisTombol() {
        return new HBox(JARAK_FORM, btnTambah, btnHapus, btnReset);
    }

    private void siapkanTabel() {
        tabel.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tabel.setPlaceholder(new Label("Belum ada data warga."));
        tabel.setPrefHeight(TINGGI_TABEL);
    }

    /**
     * @return layout utama untuk dipasang ke Scene
     */
    public VBox getRoot() {
        return root;
    }

    /**
     * @return isi kolom nama tanpa spasi di awal dan akhir
     */
    public String getNama() {
        return tfNama.getText().trim();
    }

    /**
     * @return isi kolom nomor rumah tanpa spasi di awal dan akhir
     */
    public String getNoRumah() {
        return tfNoRumah.getText().trim();
    }

    /**
     * @return isi kolom jumlah penghuni (teks mentah, belum dikonversi)
     */
    public String getPenghuniText() {
        return tfPenghuni.getText().trim();
    }

    /**
     * @return warga yang sedang dipilih di tabel, atau null jika tidak ada
     */
    public Warga getWargaTerpilih() {
        return tabel.getSelectionModel().getSelectedItem();
    }

    /**
     * @return isi kolom tarif kebersihan tanpa spasi di awal dan akhir
     */
    public String getTarifKebersihanText() {
        return tfTarifKebersihan.getText().trim();
    }

    /**
     * @return isi kolom tarif keamanan tanpa spasi di awal dan akhir
     */
    public String getTarifKeamananText() {
        return tfTarifKeamanan.getText().trim();
    }

    /**
     * @return tombol Simpan Tarif (aksinya dipasang Controller)
     */
    public Button getBtnSimpanTarif() {
        return btnSimpanTarif;
    }

    /**
     * @return tombol Tambah Warga (aksinya dipasang Controller)
     */
    public Button getBtnTambah() {
        return btnTambah;
    }

    /**
     * @return tombol Hapus Terpilih (aksinya dipasang Controller)
     */
    public Button getBtnHapus() {
        return btnHapus;
    }

    /**
     * @return tombol Reset Form (aksinya dipasang Controller)
     */
    public Button getBtnReset() {
        return btnReset;
    }

    /**
     * Menghubungkan tabel dengan daftar data yang akan ditampilkan.
     *
     * @param data daftar warga milik Model
     */
    public void setDataTabel(ObservableList<Warga> data) {
        tabel.setItems(data);
    }

    /**
     * @param teks keterangan tarif yang ditampilkan di bawah judul
     */
    public void setInfoTarif(String teks) {
        lblTarif.setText(teks);
    }

    /**
     * Mengisi kolom pengaturan tarif dengan tarif yang sedang berlaku.
     *
     * @param tarifKebersihan teks tarif kebersihan
     * @param tarifKeamanan   teks tarif keamanan
     */
    public void setIsianTarif(String tarifKebersihan, String tarifKeamanan) {
        tfTarifKebersihan.setText(tarifKebersihan);
        tfTarifKeamanan.setText(tarifKeamanan);
    }

    /**
     * Menggambar ulang isi tabel agar angka iuran mengikuti tarif terbaru.
     */
    public void segarkanTabel() {
        tabel.refresh();
    }

    /**
     * @param teks ringkasan jumlah warga dan total iuran di bawah tabel
     */
    public void setRingkasan(String teks) {
        lblRingkasan.setText(teks);
    }

    /**
     * Menambah satu kolom teks ke tabel. Isi sel ditentukan oleh fungsi
     * yang diberikan Controller, sehingga View tidak berisi logika hitung.
     *
     * @param judul  judul kolom
     * @param isiSel fungsi pengambil teks sel dari satu objek warga
     */
    public void tambahKolom(String judul, Function<Warga, String> isiSel) {
        TableColumn<Warga, String> kolom = new TableColumn<>(judul);
        kolom.setCellValueFactory(c -> new SimpleStringProperty(isiSel.apply(c.getValue())));
        tabel.getColumns().add(kolom);
    }

    /**
     * Mengosongkan seluruh kolom input dan mengembalikan fokus ke kolom nama.
     */
    public void kosongkanForm() {
        tfNama.clear();
        tfNoRumah.clear();
        tfPenghuni.clear();
        tfNama.requestFocus();
    }

    /**
     * Menampilkan jendela dialog dan menunggu pengguna menutupnya.
     *
     * @param tipe  jenis alert (INFORMATION, WARNING, ERROR)
     * @param judul judul dan header dialog
     * @param pesan isi pesan dialog
     */
    public void tampilAlert(AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(judul);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}