package com.mycompany.iuwar.model;

/**
 *
 * @author Ramadian
 */
public class Warga {
    private String idWarga;
    private String nama;
    private String noRumah;
    private int jumlahPenghuni;
    
    public Warga(String idWarga, String nama, String noRumah, int jumlahPenghuni) {
        this.idWarga = idWarga;
        this.nama = nama;
        this.noRumah = noRumah;
        this.jumlahPenghuni = jumlahPenghuni;
    }
    
    public String getIdWarga() {
        return idWarga;
    }
    public void setIdWarga(String idWarga) {
        this.idWarga = idWarga;
    }
    public String getNama() {
        return nama;
    }
    public void setNama(String nama) {
    this.nama = nama;
    }
    public String getNoRumah() {
        return noRumah;
    }
    public void setNoRumah(String noRumah) {
    this.noRumah = noRumah;
    }
    public int getJumlahPenghuni() {
        return jumlahPenghuni;
    }
    public void setJumlahPenghuni(int jumlahPenghuni) {
        this.jumlahPenghuni = jumlahPenghuni;
    }
    
    public void tampilkanDataWarga() {
        System.out.println("ID Warga: "  + idWarga);
        System.out.println("Nama Warga: " + nama);
        System.out.println("No. Rumah: " + noRumah);
        System.out.println("Jumlah Penghuni: " + jumlahPenghuni + " orang");
    }
    
}
