package com.mycompany.iuwar.model;

import com.mycompany.iuwar.model.Iuran;
import com.mycompany.iuwar.model.IuranKeamanan;
import com.mycompany.iuwar.model.IuranKebersihan;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Pengujian perhitungan pada kelas-kelas turunan Iuran (polymorphism).
 */
public class IuranTest {

    @Test
    void testIuranKebersihanDikalikanJumlahPenghuni() {
        Iuran iuran = new IuranKebersihan(3000);
        assertEquals(9000.0, iuran.hitungTotalIuran(3), 0.001);
    }

    @Test
    void testIuranKeamananTetapTidakPeduliJumlahPenghuni() {
        Iuran iuran = new IuranKeamanan(25000);
        assertEquals(25000.0, iuran.hitungTotalIuran(1), 0.001);
        assertEquals(25000.0, iuran.hitungTotalIuran(10), 0.001);
    }

    @Test
    void testNamaIuran() {
        assertEquals("Kebersihan", new IuranKebersihan(3000).getNamaIuran());
        assertEquals("Keamanan", new IuranKeamanan(25000).getNamaIuran());
    }

    @Test
    void testTarifDasarTersimpan() {
        assertEquals(3000.0, new IuranKebersihan(3000).getTarifDasar(), 0.001);
        assertEquals(25000.0, new IuranKeamanan(25000).getTarifDasar(), 0.001);
    }
}