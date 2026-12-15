/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pembukuannotaservicehp.model;
import java.time.LocalDate;

/**
 *
 * @author Bintang
 */
public class ServiceHardware extends LayananService {
    private static final long serialVersionUID = 1L;
    private String namaSparepart;
    private double biayaSparepart;

    public ServiceHardware(String namaPelanggan, String nomorHp, String merekHp, double biayaJasa,
                           LocalDate tanggalMasuk, String keluhan, boolean prioritas,
                           String namaSparepart, double biayaSparepart) {
        super(namaPelanggan, nomorHp, merekHp, biayaJasa, tanggalMasuk, keluhan, prioritas);
        if (namaSparepart == null || namaSparepart.isBlank()) {
            throw new IllegalArgumentException("Nama sparepart wajib diisi untuk layanan Hardware.");
        }
        if (biayaSparepart < 0) {
            throw new IllegalArgumentException("Biaya sparepart tidak boleh negatif.");
        }
        this.namaSparepart = namaSparepart.trim();
        this.biayaSparepart = biayaSparepart;
    }

    @Override
    public String getKategori() { return "HARDWARE"; }

    @Override
    public double hitungTotalBiaya() { return getBiayaJasa() + biayaSparepart; }

    @Override
    public String getDetailKhusus() {
        return String.format("Sparepart: %s (Rp%,.0f)", namaSparepart, biayaSparepart);
    }
}