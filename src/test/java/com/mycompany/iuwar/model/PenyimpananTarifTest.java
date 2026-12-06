package com.mycompany.iuwar.model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Pengujian penyimpanan tarif ke file. Folder sementara (TempDir) dihapus
 * otomatis setelah tes selesai, jadi tidak mengotori project.
 */
public class PenyimpananTarifTest {

    @TempDir
    Path folder;

    private String lokasi(String namaFile) {
        return folder.resolve(namaFile).toString();
    }

    @Test
    void testSimpanLaluMuatMengembalikanNilaiSama() throws IOException {
        PenyimpananTarif penyimpanan = new PenyimpananTarif(lokasi("tarif.txt"));
        penyimpanan.simpan(4000, 30000);
        assertArrayEquals(new double[] {4000, 30000}, penyimpanan.muat(), 0.001);
    }

    @Test
    void testSimpanKeduaKaliMenggantiIsiLama() throws IOException {
        PenyimpananTarif penyimpanan = new PenyimpananTarif(lokasi("tarif.txt"));
        penyimpanan.simpan(4000, 30000);
        penyimpanan.simpan(5000, 20000);
        assertArrayEquals(new double[] {5000, 20000}, penyimpanan.muat(), 0.001);
    }

    @Test
    void testMuatFileBelumAdaMengembalikanNull() {
        assertNull(new PenyimpananTarif(lokasi("belum-ada.txt")).muat());
    }

    @Test
    void testMuatFileBerisiHurufMengembalikanNull() throws IOException {
        Files.writeString(folder.resolve("rusak.txt"), "abc\nxyz\n");
        assertNull(new PenyimpananTarif(lokasi("rusak.txt")).muat());
    }

    @Test
    void testMuatFileTidakLengkapMengembalikanNull() throws IOException {
        Files.writeString(folder.resolve("setengah.txt"), "4000\n");
        assertNull(new PenyimpananTarif(lokasi("setengah.txt")).muat());
    }

    @Test
    void testMuatFileKosongMengembalikanNull() throws IOException {
        Files.writeString(folder.resolve("kosong.txt"), "");
        assertNull(new PenyimpananTarif(lokasi("kosong.txt")).muat());
    }

    @Test
    void testSimpanKeFolderYangTidakAdaMelemparIOException() {
        PenyimpananTarif penyimpanan = new PenyimpananTarif(lokasi("tidak-ada/tarif.txt"));
        assertThrows(IOException.class, () -> penyimpanan.simpan(3000, 25000));
    }
}