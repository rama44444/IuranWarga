package com.mycompany.iuwar.model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Pengujian penyimpanan daftar warga ke file. Folder sementara (TempDir)
 * dihapus otomatis setelah tes selesai.
 */
public class PenyimpananWargaTest {

    @TempDir
    Path folder;

    private String lokasi(String namaFile) {
        return folder.resolve(namaFile).toString();
    }

    @Test
    void testSimpanLaluMuatMengembalikanDataSama() throws IOException {
        PenyimpananWarga penyimpanan = new PenyimpananWarga(lokasi("warga.txt"));
        penyimpanan.simpan(List.of(
                new Warga("W001", "Budi Santoso", "A-12", 4),
                new Warga("W002", "O'Brian", "B-3", 1)));

        List<Warga> hasil = penyimpanan.muat();

        assertEquals(2, hasil.size());
        assertEquals("W001", hasil.get(0).getIdWarga());
        assertEquals("Budi Santoso", hasil.get(0).getNama());
        assertEquals("A-12", hasil.get(0).getNoRumah());
        assertEquals(4, hasil.get(0).getJumlahPenghuni());
        assertEquals("O'Brian", hasil.get(1).getNama());
    }

    @Test
    void testMuatFileBelumAdaMengembalikanDaftarKosong() {
        assertTrue(new PenyimpananWarga(lokasi("belum-ada.txt")).muat().isEmpty());
    }

    @Test
    void testBarisRusakDilewati() throws IOException {
        Files.writeString(folder.resolve("campur.txt"),
                "W001;Budi;A-1;2\nrusak\nW002;Ani;A-2;abc\nW003;Siti;A-3;4\n");

        List<Warga> hasil = new PenyimpananWarga(lokasi("campur.txt")).muat();

        assertEquals(2, hasil.size());
        assertEquals("W001", hasil.get(0).getIdWarga());
        assertEquals("W003", hasil.get(1).getIdWarga());
    }

    @Test
    void testSimpanDaftarKosongLaluMuatKosong() throws IOException {
        PenyimpananWarga penyimpanan = new PenyimpananWarga(lokasi("kosong.txt"));
        penyimpanan.simpan(List.of());
        assertTrue(penyimpanan.muat().isEmpty());
    }

    @Test
    void testSimpanKeFolderYangTidakAdaMelemparIOException() {
        PenyimpananWarga penyimpanan = new PenyimpananWarga(lokasi("tidak-ada/warga.txt"));
        assertThrows(IOException.class, () -> penyimpanan.simpan(List.of()));
    }
}