package com.mycompany.iuwar.model;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Menyimpan dan membaca daftar warga dari file teks supaya data tidak
 * hilang saat aplikasi ditutup. Satu warga satu baris dengan format
 * "id;nama;noRumah;jumlahPenghuni".
 */
public class PenyimpananWarga {

    private static final String PEMISAH = ";";
    private static final int JUMLAH_KOLOM = 4;

    private final Path file;

    /**
     * @param namaFile nama atau lokasi file penyimpanan, contoh "warga.txt"
     */
    public PenyimpananWarga(String namaFile) {
        this.file = Path.of(namaFile);
    }

    /**
     * Menulis seluruh daftar warga ke file. Isi file lama akan diganti.
     *
     * @param daftarWarga warga yang akan disimpan
     * @throws IOException jika file gagal ditulis
     */
    public void simpan(List<Warga> daftarWarga) throws IOException {
        List<String> baris = new ArrayList<>();
        for (Warga warga : daftarWarga) {
            baris.add(String.join(PEMISAH, warga.getIdWarga(), warga.getNama(),
                    warga.getNoRumah(), String.valueOf(warga.getJumlahPenghuni())));
        }
        Files.write(file, baris, StandardCharsets.UTF_8);
    }

    /**
     * Membaca daftar warga dari file. Baris yang rusak dilewati.
     *
     * @return daftar warga; kosong jika file belum ada atau tidak bisa dibaca
     */
    public List<Warga> muat() {
        List<Warga> hasil = new ArrayList<>();
        if (!Files.exists(file)) {
            return hasil;
        }
        List<String> baris;
        try {
            baris = Files.readAllLines(file, StandardCharsets.UTF_8);
        } catch (IOException e) {
            return hasil; // file tidak bisa dibaca: dianggap belum ada data
        }
        for (String isi : baris) {
            Warga warga = uraiBaris(isi);
            if (warga != null) {
                hasil.add(warga);
            }
        }
        return hasil;
    }

    private Warga uraiBaris(String baris) {
        String[] kolom = baris.split(PEMISAH, -1);
        if (kolom.length != JUMLAH_KOLOM) {
            return null;
        }
        try {
            return new Warga(kolom[0], kolom[1], kolom[2], Integer.parseInt(kolom[3]));
        } catch (NumberFormatException e) {
            return null; // jumlah penghuni bukan angka: baris dilewati
        }
    }
}