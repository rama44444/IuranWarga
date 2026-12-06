package com.mycompany.iuwar.view;

/**
 *
 * @author Ramadian
 */

import java.text.NumberFormat;
import java.util.Locale;

public final class FormatRupiah {

    private FormatRupiah() { }

    public static String format(double nilai) {
        return "Rp" + NumberFormat.getInstance(new Locale("id", "ID")).format((long) nilai);
    }
}