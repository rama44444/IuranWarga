package com.mycompany.iuwar.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Pengujian logika utama pada WargaModel: perhitungan iuran, ID otomatis,
 * dan validasi nama, nomor rumah, serta jumlah penghuni.
 */
public class WargaModelTest {

    private WargaModel model;

    @BeforeEach
    void siapkanModel() {
        model = new WargaModel();
    }

    // ---------- Perhitungan iuran ----------

    @Test
    void testTotalIuranNormal() {
        // Arrange
        Warga warga = model.tambahWarga("Budi Santoso", "A-12", 4);
        // Act
        double total = model.hitungTotalIuran(warga);
        // Assert: (4 x 3.000) + 25.000 = 37.000
        assertEquals(37000.0, total, 0.001);
    }

    @Test
    void testIuranBatasMinimumSatuPenghuni() {
        Warga warga = model.tambahWarga("Siti", "B-1", 1);
        assertEquals(3000.0, model.hitungIuranKebersihan(warga), 0.001);
        assertEquals(25000.0, model.hitungIuranKeamanan(warga), 0.001);
        assertEquals(28000.0, model.hitungTotalIuran(warga), 0.001);
    }

    @Test
    void testIuranBatasMaksimumDuaPuluhPenghuni() {
        Warga warga = model.tambahWarga("Rumah Besar", "C-3", 20);
        // (20 x 3.000) + 25.000 = 85.000
        assertEquals(85000.0, model.hitungTotalIuran(warga), 0.001);
    }

    @Test
    void testTotalSemuaIuran() {
        model.tambahWarga("Budi", "A-1", 4);   // 37.000
        model.tambahWarga("Ani", "A-2", 1);    // 28.000
        assertEquals(65000.0, model.hitungTotalSemuaIuran(), 0.001);
    }

    @Test
    void testTotalSemuaIuranKosong() {
        assertEquals(0.0, model.hitungTotalSemuaIuran(), 0.001);
    }

    // ---------- ID dan hapus ----------

    @Test
    void testIdWargaBerurutan() {
        Warga pertama = model.tambahWarga("Budi", "A-1", 2);
        Warga kedua = model.tambahWarga("Ani", "A-2", 3);
        assertEquals("W001", pertama.getIdWarga());
        assertEquals("W002", kedua.getIdWarga());
    }

    @Test
    void testHapusWarga() {
        Warga warga = model.tambahWarga("Budi", "A-1", 2);
        model.hapusWarga(warga);
        assertEquals(0, model.getDaftarWarga().size());
    }

    @Test
    void testIdTidakDipakaiUlangSetelahHapus() {
        Warga pertama = model.tambahWarga("Budi", "A-1", 2);
        model.hapusWarga(pertama);
        Warga berikutnya = model.tambahWarga("Ani", "A-2", 2);
        assertEquals("W002", berikutnya.getIdWarga());
    }

    @Test
    void testDataGagalTidakMenghabiskanId() {
        assertThrows(IllegalArgumentException.class, () -> model.tambahWarga("Budi", "XYZ", 2));
        Warga warga = model.tambahWarga("Budi", "A-1", 2);
        assertEquals("W001", warga.getIdWarga());
    }

    // ---------- Validasi jumlah penghuni ----------

    @ParameterizedTest
    @ValueSource(ints = {0, -3, 21, 100})
    void testJumlahPenghuniDiLuarRentangMelemparException(int penghuni) {
        assertThrows(IllegalArgumentException.class,
                () -> model.tambahWarga("Budi", "A-1", penghuni));
        assertEquals(0, model.getDaftarWarga().size());
    }

    // ---------- Validasi nama ----------

    @Test
    void testNamaKosongMelemparException() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> model.tambahWarga("   ", "A-1", 2));
        assertEquals("Nama wajib diisi.", ex.getMessage());
    }

    @Test
    void testNamaNullMelemparException() {
        assertThrows(IllegalArgumentException.class, () -> model.tambahWarga(null, "A-1", 2));
    }

    @ParameterizedTest
    @ValueSource(strings = {"B", "Budi123", "Budi@", "123", "-Budi"})
    void testNamaTidakValidMelemparException(String nama) {
        assertThrows(IllegalArgumentException.class, () -> model.tambahWarga(nama, "A-1", 2));
    }

    @Test
    void testNamaTerlaluPanjangMelemparException() {
        String namaPanjang = "A".repeat(51);
        assertThrows(IllegalArgumentException.class,
                () -> model.tambahWarga(namaPanjang, "A-1", 2));
    }

    @Test
    void testNamaBatasPanjangDiterima() {
        assertDoesNotThrow(() -> model.tambahWarga("Bu", "A-1", 2));
        assertDoesNotThrow(() -> model.tambahWarga("A".repeat(50), "A-2", 2));
    }

    @Test
    void testNamaDenganApostrofDanTitikDiterima() {
        assertDoesNotThrow(() -> model.tambahWarga("O'Brian", "A-1", 2));
        assertDoesNotThrow(() -> model.tambahWarga("Dr. Budi", "A-2", 2));
    }

    @Test
    void testNamaDirapikanSpasinya() {
        Warga warga = model.tambahWarga("  Budi    Santoso ", "A-1", 2);
        assertEquals("Budi Santoso", warga.getNama());
    }

    // ---------- Validasi nomor rumah ----------

    @Test
    void testNoRumahKosongMelemparException() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> model.tambahWarga("Budi", "", 2));
        assertEquals("No Rumah wajib diisi.", ex.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"12", "AB-1", "A12", "A-1234", "A-", "-12", "A--1", "A-1B"})
    void testFormatNoRumahSalahMelemparException(String noRumah) {
        assertThrows(IllegalArgumentException.class,
                () -> model.tambahWarga("Budi", noRumah, 2));
    }

    @Test
    void testNoRumahHurufKecilDiubahMenjadiKapital() {
        Warga warga = model.tambahWarga("Budi", " a-12 ", 2);
        assertEquals("A-12", warga.getNoRumah());
    }

    @Test
    void testNoRumahDuplikatMelemparException() {
        model.tambahWarga("Budi", "A-12", 2);
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> model.tambahWarga("Ani", "a-12", 3));
        assertEquals("No Rumah A-12 sudah terdaftar.", ex.getMessage());
        assertEquals(1, model.getDaftarWarga().size());
    }

    @Test
    void testNoRumahBisaDipakaiLagiSetelahWargaDihapus() {
        Warga lama = model.tambahWarga("Budi", "A-12", 2);
        model.hapusWarga(lama);
        assertDoesNotThrow(() -> model.tambahWarga("Ani", "A-12", 3));
    }
    
    
    // ---------- Pengaturan tarif ----------

    @Test
    void testTarifAwal() {
        assertEquals(3000.0, model.getTarifKebersihan(), 0.001);
        assertEquals(25000.0, model.getTarifKeamanan(), 0.001);
    }

    @Test
    void testUbahTarifMengubahPerhitungan() {
        Warga warga = model.tambahWarga("Budi", "A-1", 4);
        model.ubahTarif(4000, 30000);
        // (4 x 4.000) + 30.000 = 46.000
        assertEquals(46000.0, model.hitungTotalIuran(warga), 0.001);
        assertEquals(4000.0, model.getTarifKebersihan(), 0.001);
        assertEquals(30000.0, model.getTarifKeamanan(), 0.001);
    }

    @Test
    void testUbahTarifBerlakuUntukSemuaWarga() {
        model.tambahWarga("Budi", "A-1", 4);
        model.tambahWarga("Ani", "A-2", 1);
        model.ubahTarif(2000, 10000);
        // (4 x 2.000 + 10.000) + (1 x 2.000 + 10.000) = 18.000 + 12.000
        assertEquals(30000.0, model.hitungTotalSemuaIuran(), 0.001);
    }

    @Test
    void testTarifBatasDiterima() {
        assertDoesNotThrow(() -> model.ubahTarif(0, 1_000_000));
    }

    @ParameterizedTest
    @ValueSource(doubles = {-1, 1_000_001, Double.NaN})
    void testTarifKebersihanDiLuarRentangMelemparException(double tarif) {
        assertThrows(IllegalArgumentException.class, () -> model.ubahTarif(tarif, 25000));
    }

    @ParameterizedTest
    @ValueSource(doubles = {-1, 1_000_001, Double.NaN})
    void testTarifKeamananDiLuarRentangMelemparException(double tarif) {
        assertThrows(IllegalArgumentException.class, () -> model.ubahTarif(3000, tarif));
    }

    @Test
    void testUbahTarifGagalTidakMengubahTarifLama() {
        assertThrows(IllegalArgumentException.class, () -> model.ubahTarif(5000, -1));
        assertEquals(3000.0, model.getTarifKebersihan(), 0.001);
        assertEquals(25000.0, model.getTarifKeamanan(), 0.001);
    }
}