/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pembukuannotaservicehp.model;
import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Kelas pengelola koleksi data nota service HP (Repository Model).
 * Bertanggung jawab menegakkan aturan bisnis dan mengelola penyimpanan permanen
 * menggunakan mekanisme Object Serialization ({@code data_nota.dat}).
 *
 * @author Rahmat Bintang Ma'arij
 * @version 2.0 (MVC)
 */
public class PembukuanModel {
    private static final String FILE_DATABASE = "data_nota.dat";
    private ArrayList<LayananService> daftarNota = new ArrayList<>();

    /**
     * Menambahkan nota service baru ke dalam koleksi dan menyimpannya ke berkas persisten.
     *
     * @param notaBaru objek turunan {@link LayananService} yang akan dicatat
     * @throws IOException jika terjadi kegagalan penulisan ke berkas penyimpanan
     */
    public void tambahNota(LayananService notaBaru) throws IOException {
        if (notaBaru == null) {
            throw new IllegalArgumentException("Objek nota tidak boleh null.");
        }
        daftarNota.add(notaBaru);
        simpanKeFile();
    }

    /**
     * Memperbarui status pengerjaan nota tertentu dan menyinkronkan ke berkas.
     *
     * @param target     objek {@link LayananService} yang dipilih
     * @param statusBaru teks status pengerjaan terbaru
     * @throws IOException jika penyimpanan ke berkas gagal
     */
    public void ubahStatusNota(LayananService target, String statusBaru) throws IOException {
        if (target != null && daftarNota.contains(target)) {
            target.setStatusPengerjaan(statusBaru);
            simpanKeFile();
        }
    }

    /**
     * Menghapus nota dari koleksi dan memperbarui berkas penyimpanan.
     *
     * @param target objek {@link LayananService} yang akan dihapus
     * @throws IOException jika penyimpanan ke berkas gagal
     */
    public void hapusNota(LayananService target) throws IOException {
        if (target != null && daftarNota.remove(target)) {
            simpanKeFile();
        }
    }

    /**
     * Mencari daftar nota berdasarkan kata kunci nama pelanggan (case-insensitive).
     *
     * @param keyword kata kunci pencarian nama pelanggan
     * @return daftar nota yang sesuai dengan kriteria pencarian
     */
    public List<LayananService> cariByNama(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return getDaftarNota();
        }
        String kunci = keyword.trim().toLowerCase();
        return daftarNota.stream()
                .filter(n -> n.getNamaPelanggan().toLowerCase().contains(kunci))
                .collect(Collectors.toList());
    }

    /**
     * Mengembalikan salinan koleksi nota bersifat read-only untuk menjaga enkapsulasi.
     *
     * @return daftar {@link LayananService} yang tidak dapat dimodifikasi langsung dari luar Model
     */
    public List<LayananService> getDaftarNota() {
        return Collections.unmodifiableList(daftarNota);
    }

    public int getTotalNota() {
        return daftarNota.size();
    }

    /**
     * Menyimpan seluruh koleksi nota ke berkas {@code data_nota.dat} (Object Serialization).
     *
     * @throws IOException jika gagal membuka atau menulis stream berkas
     */
    public void simpanKeFile() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_DATABASE))) {
            oos.writeObject(daftarNota);
        }
    }

    /**
     * Memuat ulang koleksi nota dari berkas {@code data_nota.dat} saat aplikasi dimulai.
     *
     * @throws IOException            jika terjadi kesalahan pembacaan berkas
     * @throws ClassNotFoundException jika definisi kelas serialisasi tidak ditemukan
     */
    @SuppressWarnings("unchecked")
    public void muatDariFile() throws IOException, ClassNotFoundException {
        File file = new File(FILE_DATABASE);
        if (!file.exists()) {
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            daftarNota = (ArrayList<LayananService>) ois.readObject();
        }
    }
}