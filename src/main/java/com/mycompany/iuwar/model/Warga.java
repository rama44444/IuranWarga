package com.mycompany.iuwar.model;

/**
 * Data seorang warga yang membayar iuran. Kelas ini hanya menyimpan data,
 * tanpa kode tampilan.
 */
public class Warga {

    private String idWarga;
    private String nama;
    private String noRumah;
    private int jumlahPenghuni;

    /**
     * @param idWarga        kode unik warga, contoh "W001"
     * @param nama           nama warga
     * @param noRumah        nomor rumah warga
     * @param jumlahPenghuni jumlah orang yang tinggal di rumah tersebut
     */
    public Warga(String idWarga, String nama, String noRumah, int jumlahPenghuni) {
        this.idWarga = idWarga;
        this.nama = nama;
        this.noRumah = noRumah;
        this.jumlahPenghuni = jumlahPenghuni;
    }

    /**
     * @return kode unik warga
     */
    public String getIdWarga() {
        return idWarga;
    }

    /**
     * @param idWarga kode unik warga yang baru
     */
    public void setIdWarga(String idWarga) {
        this.idWarga = idWarga;
    }

    /**
     * @return nama warga
     */
    public String getNama() {
        return nama;
    }

    /**
     * @param nama nama warga yang baru
     */
    public void setNama(String nama) {
        this.nama = nama;
    }

    /**
     * @return nomor rumah warga
     */
    public String getNoRumah() {
        return noRumah;
    }

    /**
     * @param noRumah nomor rumah yang baru
     */
    public void setNoRumah(String noRumah) {
        this.noRumah = noRumah;
    }

    /**
     * @return jumlah penghuni rumah
     */
    public int getJumlahPenghuni() {
        return jumlahPenghuni;
    }

    /**
     * @param jumlahPenghuni jumlah penghuni yang baru
     */
    public void setJumlahPenghuni(int jumlahPenghuni) {
        this.jumlahPenghuni = jumlahPenghuni;
    }
}
