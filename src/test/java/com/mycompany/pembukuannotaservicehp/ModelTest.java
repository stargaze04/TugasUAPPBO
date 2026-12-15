/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pembukuannotaservicehp;

import com.mycompany.pembukuannotaservicehp.model.*;
import java.time.LocalDate;
/**
 *
 * @author Bintang
 */
public class ModelTest {
    public static void main(String[] args) {
        System.out.println("=== MENJALANKAN UNIT & INTEGRATION TEST LAPISAN MODEL ===");

        try {
            LayananService hw = new ServiceHardware("Budi Santoso", "081234567890", "Samsung",
                    50000, LocalDate.now(), "Ganti Baterai", true, "Baterai Ori", 150000);
            if (hw.hitungTotalBiaya() == 200000) {
                System.out.println("[PASS] TC-01: Instansiasi & kalkulasi biaya ServiceHardware valid.");
            }
        } catch (Exception e) {
            System.out.println("[FAIL] TC-01: " + e.getMessage());
        }

        try {
            new ServiceSoftware("Al", "081234567890", "iPhone (Apple)",
                    100000, LocalDate.now(), "Bootloop", false, "Flashing", "iOS 17");
            System.out.println("[FAIL] TC-02: Seharusnya menolak nama < 3 karakter.");
        } catch (IllegalArgumentException e) {
            System.out.println("[PASS] TC-02: Validasi Model menolak input nama tidak valid (" + e.getMessage() + ").");
        }

        try {
            PembukuanModel modelSimpan = new PembukuanModel();
            modelSimpan.tambahNota(new ServicePembersihan("Citra Dewi", "089876543210", "Xiaomi / Redmi",
                    30000, LocalDate.now(), "Speaker kotor", false, "Port & Speaker", 15000));

            PembukuanModel modelMuat = new PembukuanModel();
            modelMuat.muatDariFile();
            boolean ada = modelMuat.getDaftarNota().stream()
                    .anyMatch(n -> n.getNamaPelanggan().equals("Citra Dewi"));
            if (ada) {
                System.out.println("[PASS] TC-03: Integrasi File I/O (Simpan & Muat data_nota.dat) berhasil.");
            }
        } catch (Exception e) {
            System.out.println("[FAIL] TC-03: " + e.getMessage());
        }
    }
}