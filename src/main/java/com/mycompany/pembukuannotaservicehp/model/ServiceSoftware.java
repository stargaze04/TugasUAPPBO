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
public class ServiceSoftware extends LayananService {
    private static final long serialVersionUID = 1L;
    private String jenisTindakan;
    private String versiOs;

    public ServiceSoftware(String namaPelanggan, String nomorHp, String merekHp, double biayaJasa,
                           LocalDate tanggalMasuk, String keluhan, boolean prioritas,
                           String jenisTindakan, String versiOs) {
        super(namaPelanggan, nomorHp, merekHp, biayaJasa, tanggalMasuk, keluhan, prioritas);
        if (jenisTindakan == null || jenisTindakan.isBlank()) {
            throw new IllegalArgumentException("Jenis tindakan software wajib diisi.");
        }
        this.jenisTindakan = jenisTindakan.trim();
        this.versiOs = (versiOs == null || versiOs.isBlank()) ? "Default OS" : versiOs.trim();
    }

    @Override
    public String getKategori() { return "SOFTWARE"; }

    @Override
    public double hitungTotalBiaya() { return getBiayaJasa(); }

    @Override
    public String getDetailKhusus() {
        return "Tindakan: " + jenisTindakan + " | Target OS: " + versiOs;
    }
}