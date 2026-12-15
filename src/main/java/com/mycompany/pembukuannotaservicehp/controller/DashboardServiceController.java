/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pembukuannotaservicehp.controller;

import com.mycompany.pembukuannotaservicehp.model.*;
import com.mycompany.pembukuannotaservicehp.util.DialogHelper;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
/**
 *
 * @author Bintang
 */
public class DashboardServiceController {
    private static final int MIN_PANJANG_NAMA = 3;
    private static final String PREFIX_NOMOR_HP = "08";

    @FXML private Label lblNamaKonter;
    @FXML private RadioButton rbHardware, rbSoftware, rbPembersihan;
    @FXML private TextField tfNamaPelanggan, tfNomorHp, tfBiayaJasa, tfKhusus1, tfKhusus2, tfCariNota;
    @FXML private ComboBox<String> cbMerekHp;
    @FXML private DatePicker dpTanggalMasuk;
    @FXML private TextArea taKeluhan;
    @FXML private CheckBox chkPrioritas;
    @FXML private Label lblKhusus1, lblKhusus2;
    @FXML private Label lblErrorNama, lblErrorNomorHp, lblErrorMerek, lblErrorBiayaJasa,
                        lblErrorTanggal, lblErrorKhusus1, lblErrorKhusus2;
    @FXML private ListView<LayananService> lvDaftarNota;
    @FXML private Label lblStatusBar, lblTotalNota;
    @FXML private Button btnSimpanNota, btnResetForm;

    private PembukuanModel model;

    @FXML
    public void initialize() {
        cbMerekHp.getItems().addAll("Samsung", "iPhone (Apple)", "Xiaomi / Redmi", "OPPO", "Vivo", "Realme", "ASUS ROG");
        dpTanggalMasuk.setValue(LocalDate.now());
    }

    public void setModel(PembukuanModel model) {
        this.model = model;
        perbaruiView(model.getDaftarNota());
        lblStatusBar.setText("Data berhasil dimuat dari penyimpanan lokal (" + model.getTotalNota() + " nota).");
    }

    @FXML
    private void handlePilihJenis() {
        bersihkanLabelError();
        if (rbHardware.isSelected()) {
            lblKhusus1.setText("Nama Sparepart:");
            tfKhusus1.setPromptText("Contoh: Baterai Original");
            lblKhusus2.setText("Biaya Part (Rp):");
            tfKhusus2.setPromptText("Contoh: 150000");
        } else if (rbSoftware.isSelected()) {
            lblKhusus1.setText("Jenis Tindakan:");
            tfKhusus1.setPromptText("Contoh: Flashing ROM / Bypass");
            lblKhusus2.setText("Target Versi OS:");
            tfKhusus2.setPromptText("Contoh: Android 14 / iOS 17");
        } else {
            lblKhusus1.setText("Area Pembersihan:");
            tfKhusus1.setPromptText("Contoh: Konektor & Speaker");
            lblKhusus2.setText("Biaya Bahan (Rp):");
            tfKhusus2.setPromptText("Contoh: 25000");
        }
    }

    @FXML
    private void handleAksiForm(ActionEvent event) {
        if (event.getSource() == btnSimpanNota) {
            prosesSimpanNota();
        } else if (event.getSource() == btnResetForm) {
            resetForm();
            lblStatusBar.setText("Formulir berhasil dibersihkan.");
        }
    }

    @FXML
    private void handleKeyForm(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            prosesSimpanNota();
        }
    }

    private void prosesSimpanNota() {
        if (!validasiInputForm()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Gagal",
                    "Periksa Kembali Isian Formulir", "Beberapa kolom wajib belum sesuai format.");
            return;
        }

        try {
            String nama = tfNamaPelanggan.getText().trim();
            String hp = tfNomorHp.getText().trim();
            String merek = cbMerekHp.getValue();
            double biayaJasa = Double.parseDouble(tfBiayaJasa.getText().trim());
            LocalDate tanggal = dpTanggalMasuk.getValue();
            String keluhan = taKeluhan.getText().trim();
            boolean prioritas = chkPrioritas.isSelected();

            LayananService notaBaru;
            if (rbHardware.isSelected()) {
                double biayaPart = Double.parseDouble(tfKhusus2.getText().trim());
                notaBaru = new ServiceHardware(nama, hp, merek, biayaJasa, tanggal, keluhan, prioritas,
                        tfKhusus1.getText().trim(), biayaPart);
            } else if (rbSoftware.isSelected()) {
                notaBaru = new ServiceSoftware(nama, hp, merek, biayaJasa, tanggal, keluhan, prioritas,
                        tfKhusus1.getText().trim(), tfKhusus2.getText().trim());
            } else {
                double biayaBahan = Double.parseDouble(tfKhusus2.getText().trim());
                notaBaru = new ServicePembersihan(nama, hp, merek, biayaJasa, tanggal, keluhan, prioritas,
                        tfKhusus1.getText().trim(), biayaBahan);
            }

            model.tambahNota(notaBaru);
            perbaruiView(model.getDaftarNota());
            resetForm();

            lblStatusBar.setText("Nota atas nama " + nama + " tersimpan ke data_nota.dat.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Sukses",
                    "Nota Service Berhasil Dicatat", notaBaru.toString());
        } catch (NumberFormatException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Format Angka",
                    "Input Biaya Tidak Valid", "Kolom biaya wajib diisi dengan angka numerik.");
        } catch (IllegalArgumentException | IOException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Menyimpan Data",
                    "Terjadi Kesalahan Pemrosesan", e.getMessage());
        }
    }

    private boolean validasiInputForm() {
        bersihkanLabelError();
        boolean valid = true;

        if (tfNamaPelanggan.getText().trim().length() < MIN_PANJANG_NAMA) {
            lblErrorNama.setText("Nama minimal " + MIN_PANJANG_NAMA + " karakter.");
            valid = false;
        }
        String noHp = tfNomorHp.getText().trim();
        if (!noHp.startsWith(PREFIX_NOMOR_HP) || noHp.length() < 10 || !noHp.matches("\\d+")) {
            lblErrorNomorHp.setText("Nomor HP wajib diawali 08 dan terdiri dari 10-13 digit.");
            valid = false;
        }
        if (cbMerekHp.getValue() == null) {
            lblErrorMerek.setText("Pilih merek HP terlebih dahulu.");
            valid = false;
        }
        if (tfBiayaJasa.getText().trim().isEmpty()) {
            lblErrorBiayaJasa.setText("Biaya jasa wajib diisi.");
            valid = false;
        }
        if (dpTanggalMasuk.getValue() == null) {
            lblErrorTanggal.setText("Tanggal masuk wajib dipilih.");
            valid = false;
        }
        if (tfKhusus1.getText().trim().isEmpty()) {
            lblErrorKhusus1.setText("Kolom ini wajib diisi.");
            valid = false;
        }
        if (!rbSoftware.isSelected() && tfKhusus2.getText().trim().isEmpty()) {
            lblErrorKhusus2.setText("Nominal biaya wajib diisi.");
            valid = false;
        }
        return valid;
    }

    @FXML
    private void handleLiveSearch() {
        perbaruiView(model.cariByNama(tfCariNota.getText()));
    }

    @FXML
    private void handleKlikDaftar(MouseEvent event) {
        LayananService terpilih = lvDaftarNota.getSelectionModel().getSelectedItem();
        if (terpilih == null) return;

        if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
            String detail = String.format("Pelanggan : %s (%s)\nPerangkat : %s\nTanggal   : %s\n%s\nKeluhan   : %s\nTotal     : Rp%,.0f",
                    terpilih.getNamaPelanggan(), terpilih.getNomorHp(), terpilih.getMerekHp(),
                    terpilih.getTanggalMasuk(), terpilih.getDetailKhusus(),
                    terpilih.getKeluhan().isEmpty() ? "-" : terpilih.getKeluhan(),
                    terpilih.hitungTotalBiaya());
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Rincian Nota Service",
                    "Kategori: " + terpilih.getKategori(), detail);
        }
    }

    @FXML
    private void handleUbahNamaKonter() {
        Optional<String> hasil = DialogHelper.tampilkanTextInput(
                "Ubah Nama Konter", "Pengaturan Identitas Konter",
                "Masukkan nama konter service baru:", lblNamaKonter.getText());
        hasil.ifPresent(nama -> {
            if (!nama.trim().isEmpty()) {
                lblNamaKonter.setText(nama.trim().toUpperCase());
                lblStatusBar.setText("Nama konter diperbarui menjadi: " + nama.trim());
            }
        });
    }

    @FXML
    private void handleUpdateStatus() {
        LayananService terpilih = lvDaftarNota.getSelectionModel().getSelectedItem();
        if (terpilih == null) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Dipilih",
                    "Tidak Ada Nota Terpilih", "Pilih nota pada daftar terlebih dahulu.");
            return;
        }
        List<String> opsi = Arrays.asList("Menunggu Pengerjaan", "Sedang Dikerjakan", "Menunggu Sparepart", "Selesai - Siap Diambil");
        Optional<String> statusBaru = DialogHelper.tampilkanChoiceDialog(
                "Update Status Service", "Pelanggan: " + terpilih.getNamaPelanggan(),
                "Pilih status pengerjaan terbaru:", opsi, terpilih.getStatusPengerjaan());

        statusBaru.ifPresent(status -> {
            try {
                model.ubahStatusNota(terpilih, status);
                perbaruiView(model.getDaftarNota());
                lblStatusBar.setText("Status nota " + terpilih.getNamaPelanggan() + " diperbarui.");
            } catch (IOException e) {
                DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Simpan", "Error File I/O", e.getMessage());
            }
        });
    }

    @FXML
    private void handleHapusNota() {
        LayananService terpilih = lvDaftarNota.getSelectionModel().getSelectedItem();
        if (terpilih == null) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Dipilih",
                    "Tidak Ada Nota Terpilih", "Pilih nota yang ingin dihapus terlebih dahulu.");
            return;
        }
        boolean konfirmasi = DialogHelper.tampilkanKonfirmasi("Konfirmasi Hapus",
                "Hapus Nota " + terpilih.getNamaPelanggan() + "?",
                "Data yang dihapus akan diperbarui secara permanen di berkas penyimpanan.");
        if (konfirmasi) {
            try {
                model.hapusNota(terpilih);
                perbaruiView(model.getDaftarNota());
                lblStatusBar.setText("Nota berhasil dihapus.");
            } catch (IOException e) {
                DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Hapus", "Error File I/O", e.getMessage());
            }
        }
    }

    private void perbaruiView(List<LayananService> data) {
        lvDaftarNota.getItems().setAll(data);
        lblTotalNota.setText("Total Nota: " + model.getTotalNota());
    }

    private void resetForm() {
        tfNamaPelanggan.clear();
        tfNomorHp.clear();
        cbMerekHp.setValue(null);
        tfBiayaJasa.clear();
        dpTanggalMasuk.setValue(LocalDate.now());
        tfKhusus1.clear();
        tfKhusus2.clear();
        taKeluhan.clear();
        chkPrioritas.setSelected(false);
        bersihkanLabelError();
    }

    private void bersihkanLabelError() {
        lblErrorNama.setText("");
        lblErrorNomorHp.setText("");
        lblErrorMerek.setText("");
        lblErrorBiayaJasa.setText("");
        lblErrorTanggal.setText("");
        lblErrorKhusus1.setText("");
        lblErrorKhusus2.setText("");
    }
}