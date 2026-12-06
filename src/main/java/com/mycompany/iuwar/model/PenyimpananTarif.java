package com.mycompany.iuwar.model;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * Menyimpan dan membaca tarif iuran dari file teks supaya tarif yang sudah
 * diatur tidak hilang saat aplikasi ditutup. Isi file terdiri dari dua baris:
 * tarif kebersihan, lalu tarif keamanan.
 */
public class PenyimpananTarif {
    private final File file;

    /**
     * @param namaFile nama atau lokasi file penyimpanan, contoh "tarif.txt"
     */
    public PenyimpananTarif(String namaFile) {
        this.file = new File(namaFile);
    }

    /**
     * Menulis kedua tarif ke file. Isi file lama akan diganti.
     *
     * @param tarifKebersihan tarif kebersihan per orang
     * @param tarifKeamanan   tarif keamanan per rumah
     * @throws IOException jika file gagal ditulis
     */
    public void simpan(double tarifKebersihan, double tarifKeamanan) throws IOException {
        // try-with-resources: file otomatis ditutup setelah blok selesai
        try (FileWriter penulis = new FileWriter(file)) {
            penulis.write((long) tarifKebersihan + "\n");
            penulis.write((long) tarifKeamanan + "\n");
        }
    }

    /**
     * Membaca kedua tarif dari file.
     *
     * @return array berisi {tarif kebersihan, tarif keamanan}, atau null jika
     *         file belum ada, tidak bisa dibaca, atau isinya tidak lengkap/rusak
     */
    public double[] muat() {
        if (!file.exists()) {
            return null;
        }
        try (Scanner pembaca = new Scanner(file)) {
            double tarifKebersihan = Double.parseDouble(pembaca.nextLine().trim());
            double tarifKeamanan = Double.parseDouble(pembaca.nextLine().trim());
            return new double[] {tarifKebersihan, tarifKeamanan};
        } catch (Exception e) {
            // File rusak atau tidak lengkap: dianggap belum ada tarif tersimpan
            return null;
        }
    }
}