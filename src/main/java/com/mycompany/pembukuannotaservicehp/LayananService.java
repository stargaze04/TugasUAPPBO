/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pembukuannotaservicehp;
   import java.time.LocalDate;
/**
 *
 * @author Bintang
 */
public abstract class LayananService implements BisaDites {
    private String namaPelanggan;
    private String tipeHp;
    private double biayaDasar;
    private String nomorHp = "-";
    private LocalDate tanggalMasuk = LocalDate.now();
    private String catatanKeluhan = "-";
    private boolean prioritas = false;

    public static int totalNotaDibuat = 0;

    public LayananService(String namaPelanggan, String tipeHp, double biayaDasar) {
        this.namaPelanggan = namaPelanggan;
        this.tipeHp = tipeHp;
        this.biayaDasar = biayaDasar;
        totalNotaDibuat++;
    }

    public String getNamaPelanggan() {
        return this.namaPelanggan;
    }

    public void setNamaPelanggan(String namaPelanggan) {
        this.namaPelanggan = namaPelanggan;
    }

    public String getTipeHp() {
        return this.tipeHp;
    }

    public void setTipeHp(String tipeHp) {
        this.tipeHp = tipeHp;
    }

    public double getBiayaDasar() {
        return this.biayaDasar;
    }

    public void setBiayaDasar(double biayaDasar) {
        if (biayaDasar >= 0) {
            this.biayaDasar = biayaDasar;
        }
    }

    public String getNomorHp() {
        return this.nomorHp;
    }

    public void setNomorHp(String nomorHp) {
        this.nomorHp = nomorHp;
    }

    public LocalDate getTanggalMasuk() {
        return this.tanggalMasuk;
    }

    public void setTanggalMasuk(LocalDate tanggalMasuk) {
        this.tanggalMasuk = tanggalMasuk;
    }

    public String getCatatanKeluhan() {
        return (catatanKeluhan == null || catatanKeluhan.isBlank()) ? "-" : catatanKeluhan;
    }

    public void setCatatanKeluhan(String catatanKeluhan) {
        this.catatanKeluhan = catatanKeluhan;
    }

    public boolean isPrioritas() {
        return this.prioritas;
    }

    public void setPrioritas(boolean prioritas) {
        this.prioritas = prioritas;
    }

    public abstract void cetakNota();
    public abstract void prosesService();

    public String getInfoTeks() {
        return "Pelanggan: " + namaPelanggan + " | Tipe HP: " + tipeHp + " | Biaya: Rp" + String.format("%,.2f", biayaDasar);
    }

    public String getRingkasanList() {
        String tagPrioritas = prioritas ? " [EXPRESS]" : "";
        return String.format("%s (%s) - %s | %s%s",
                namaPelanggan, tipeHp, nomorHp, getInfoTeks(), tagPrioritas);
    }

    public String getDetailLengkap() {
        return getInfoTeks()
                + "\nNo. HP       : " + nomorHp
                + "\nTanggal Masuk: " + tanggalMasuk
                + "\nStatus       : " + (prioritas ? "Service Express (Prioritas)" : "Reguler")
                + "\nKeluhan      : " + getCatatanKeluhan();
    }

    @Override
    public void jalankanDiagnostik() {
        System.out.println("-> [DIAGNOSTIK SISTEM] Mengecek kelayakan fungsi HP " + this.tipeHp);
    }
}