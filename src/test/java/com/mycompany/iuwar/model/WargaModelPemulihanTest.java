package com.mycompany.iuwar.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Pengujian pemulihan daftar warga dari penyimpanan pada WargaModel,
 * terutama kelanjutan penomoran ID.
 */
public class WargaModelPemulihanTest {

    @Test
    void testPulihkanDaftarMelanjutkanNomorId() {
        WargaModel model = new WargaModel();
        model.pulihkanDaftarWarga(List.of(
                new Warga("W001", "Budi", "A-1", 2),
                new Warga("W005", "Ani", "A-2", 3)));

        assertEquals(2, model.getDaftarWarga().size());
        Warga baru = model.tambahWarga("Siti", "A-3", 1);
        assertEquals("W006", baru.getIdWarga());
    }

    @Test
    void testPulihkanDaftarKosongMulaiDariW001() {
        WargaModel model = new WargaModel();
        model.pulihkanDaftarWarga(List.of());

        Warga baru = model.tambahWarga("Budi", "A-1", 2);
        assertEquals("W001", baru.getIdWarga());
    }

    @Test
    void testPulihkanDaftarMenggantiIsiLama() {
        WargaModel model = new WargaModel();
        model.tambahWarga("Lama", "Z-9", 2);

        model.pulihkanDaftarWarga(List.of(new Warga("W010", "Baru", "A-1", 1)));

        assertEquals(1, model.getDaftarWarga().size());
        assertEquals("Baru", model.getDaftarWarga().get(0).getNama());
    }

    @Test
    void testNoRumahHasilPemulihanTidakBolehDuplikat() {
        WargaModel model = new WargaModel();
        model.pulihkanDaftarWarga(List.of(new Warga("W001", "Budi", "A-12", 2)));

        assertThrows(IllegalArgumentException.class, () -> model.tambahWarga("Ani", "A-12", 3));
    }
}