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
public class ServicePembersihan extends LayananService {
    private static final long serialVersionUID = 1L;
    private String areaPembersihan;
    private double biayaBahan;

    public ServicePembersihan(String namaPelanggan, String nomorHp, String merekHp, double biayaJasa,
                              LocalDate tanggalMasuk, String keluhan, boolean prioritas,
                              String areaPembersihan, double biayaBahan) {
        super(namaPelanggan, nomorHp, merekHp, biayaJasa, tanggalMasuk, keluhan, prioritas);
        if (areaPembersihan == null || areaPembersihan.isBlank()) {
            throw new IllegalArgumentException("Area pembersihan wajib diisi.");
        }
        if (biayaBahan < 0) {
            throw new IllegalArgumentException("Biaya bahan cairan pembersih tidak boleh negatif.");
        }
        this.areaPembersihan = areaPembersihan.trim();
        this.biayaBahan = biayaBahan;
    }

    @Override
    public String getKategori() { return "PEMBERSIHAN"; }

    @Override
    public double hitungTotalBiaya() { return getBiayaJasa() + biayaBahan; }

    @Override
    public String getDetailKhusus() {
        return String.format("Area: %s | Biaya Bahan: Rp%,.0f", areaPembersihan, biayaBahan);
    }
}