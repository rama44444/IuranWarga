package com.mycompany.iuwar.view;

import java.text.NumberFormat;
import java.util.Locale;

/**
 * Pembantu pemformatan angka menjadi teks rupiah.
 */
public final class FormatRupiah {

    private FormatRupiah() {
    }

    /**
     * Mengubah angka menjadi teks rupiah, contoh 37000 menjadi "Rp37.000".
     *
     * @param nilai nilai dalam rupiah
     * @return teks rupiah dengan pemisah ribuan
     */
    public static String format(double nilai) {
        return "Rp" + NumberFormat.getInstance(Locale.forLanguageTag("id-ID")).format((long) nilai);
    }
}