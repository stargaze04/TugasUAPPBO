/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pembukuannotaservicehp.model;
 import java.io.Serializable;
import java.time.LocalDate;
/**
 * Kelas abstrak yang merepresentasikan entitas dasar layanan service HP.
 * Mengimplementasikan {@link Serializable} untuk mendukung penyimpanan persisten berbasis File I/O.
 *
 * @author Rahmat Bintang Ma'arij
 * @version 2.0 (MVC)
 */
public abstract class LayananService implements Serializable {
    private static final long serialVersionUID = 1L;

    private String namaPelanggan;
    private String nomorHp;
    private String merekHp;
    private double biayaJasa;
    private LocalDate tanggalMasuk;
    private String keluhan;
    private boolean prioritas;
    private String statusPengerjaan;

    public LayananService(String namaPelanggan, String nomorHp, String merekHp,
                          double biayaJasa, LocalDate tanggalMasuk, String keluhan, boolean prioritas) {
        if (namaPelanggan == null || namaPelanggan.trim().length() < 3) {
            throw new IllegalArgumentException("Nama pelanggan minimal 3 karakter.");
        }
        if (biayaJasa < 0) {
            throw new IllegalArgumentException("Biaya jasa tidak boleh bernilai negatif.");
        }
        this.namaPelanggan = namaPelanggan.trim();
        this.nomorHp = nomorHp.trim();
        this.merekHp = merekHp;
        this.biayaJasa = biayaJasa;
        this.tanggalMasuk = tanggalMasuk;
        this.keluhan = keluhan;
        this.prioritas = prioritas;
        this.statusPengerjaan = "Menunggu Pengerjaan";
    }

    public String getNamaPelanggan() { return namaPelanggan; }
    public String getNomorHp() { return nomorHp; }
    public String getMerekHp() { return merekHp; }
    public double getBiayaJasa() { return biayaJasa; }
    public LocalDate getTanggalMasuk() { return tanggalMasuk; }
    public String getKeluhan() { return keluhan; }
    public boolean isPrioritas() { return prioritas; }
    public String getStatusPengerjaan() { return statusPengerjaan; }

    public void setStatusPengerjaan(String statusPengerjaan) {
        if (statusPengerjaan != null && !statusPengerjaan.isBlank()) {
            this.statusPengerjaan = statusPengerjaan;
        }
    }

    public abstract String getKategori();
    public abstract double hitungTotalBiaya();
    public abstract String getDetailKhusus();

    @Override
    public String toString() {
        String tagPrioritas = prioritas ? " [EXPRESS]" : "";
        return String.format("[%s]%s %s - %s | Total: Rp%,.0f | Status: %s",
                getKategori(), tagPrioritas, namaPelanggan, merekHp, hitungTotalBiaya(), statusPengerjaan);
    }
}