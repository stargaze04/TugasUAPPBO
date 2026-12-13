/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pembukuannotaservicehp;
import java.time.LocalDate;
import java.util.ArrayList;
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

    private final List<LayananService> daftarNota = new ArrayList<>();
    private final List<Integer> indeksTampil = new ArrayList<>();

    @FXML private Label lblNamaKonter;
    @FXML private Label lblStatusBar;
    @FXML private Label lblTotalNota;

    @FXML private ToggleGroup tgJenisLayanan;
    @FXML private RadioButton rbHardware;
    @FXML private RadioButton rbSoftware;
    @FXML private RadioButton rbPembersihan;

    @FXML private TextField tfNamaPelanggan;
    @FXML private Label lblErrorNama;
    @FXML private TextField tfNomorHp;
    @FXML private Label lblErrorNomorHp;
    @FXML private ComboBox<String> cbMerekHp;
    @FXML private Label lblErrorMerek;
    @FXML private TextField tfBiayaJasa;
    @FXML private Label lblErrorBiayaJasa;
    @FXML private DatePicker dpTanggalMasuk;
    @FXML private Label lblErrorTanggal;

    @FXML private Label lblKhusus1;
    @FXML private TextField tfKhusus1;
    @FXML private Label lblErrorKhusus1;
    @FXML private Label lblKhusus2;
    @FXML private TextField tfKhusus2;
    @FXML private Label lblErrorKhusus2;

    @FXML private TextArea taKeluhan;
    @FXML private CheckBox chkPrioritas;

    @FXML private TextField tfCariNota;
    @FXML private ListView<String> lvDaftarNota;

    @FXML
    public void initialize() {
        cbMerekHp.getItems().addAll("Samsung", "Xiaomi", "iPhone", "Oppo", "Vivo", "Realme", "Asus ROG");
        dpTanggalMasuk.setValue(LocalDate.now());
    }

    @FXML
    private void handlePilihJenis(ActionEvent event) {
        bersihkanErrorForm();
        if (rbHardware.isSelected()) {
            lblKhusus1.setText("Nama Sparepart:");
            tfKhusus1.setPromptText("Contoh: Baterai Original");
            lblKhusus2.setVisible(true);
            tfKhusus2.setVisible(true);
        } else if (rbSoftware.isSelected()) {
            lblKhusus1.setText("Jenis Tindakan:");
            tfKhusus1.setPromptText("Contoh: Flashing ROM / Bypass");
            lblKhusus2.setVisible(false);
            tfKhusus2.setVisible(false);
        } else {
            lblKhusus1.setText("Area Pembersihan:");
            tfKhusus1.setPromptText("Contoh: Speaker / Mesin");
            lblKhusus2.setVisible(false);
            tfKhusus2.setVisible(false);
        }
    }

    @FXML
    private void handleAksiForm(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnSimpanNota".equals(sumber.getId())) {
            prosesSimpanNota();
        } else if ("btnResetForm".equals(sumber.getId())) {
            resetForm();
            lblStatusBar.setText("Form input dibersihkan.");
        }
    }

    @FXML
    private void handleKeyForm(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            prosesSimpanNota();
        }
    }

    private void prosesSimpanNota() {
        bersihkanErrorForm();
        boolean isValid = true;

        String nama = tfNamaPelanggan.getText().trim();
        String noHp = tfNomorHp.getText().trim();
        String merek = cbMerekHp.getValue();
        String teksBiayaJasa = tfBiayaJasa.getText().trim();
        LocalDate tanggal = dpTanggalMasuk.getValue();
        String khusus1 = tfKhusus1.getText().trim();
        String khusus2 = tfKhusus2.getText().trim();

        if (nama.isEmpty()) {
            setErrorField(tfNamaPelanggan, lblErrorNama, "Nama pelanggan wajib diisi.");
            isValid = false;
        } else if (nama.length() < 3) {
            setErrorField(tfNamaPelanggan, lblErrorNama, "Nama minimal 3 karakter.");
            isValid = false;
        }

        if (noHp.isEmpty()) {
            setErrorField(tfNomorHp, lblErrorNomorHp, "Nomor HP wajib diisi.");
            isValid = false;
        } else if (!noHp.matches("^08\\d{8,11}$")) {
            setErrorField(tfNomorHp, lblErrorNomorHp, "Format nomor HP harus diawali 08 (10-13 digit).");
            isValid = false;
        }

        if (merek == null) {
            cbMerekHp.setStyle("-fx-border-color: #dc2626;");
            lblErrorMerek.setText("Silakan pilih merek HP.");
            isValid = false;
        }

        if (teksBiayaJasa.isEmpty()) {
            setErrorField(tfBiayaJasa, lblErrorBiayaJasa, "Biaya jasa wajib diisi.");
            isValid = false;
        }

        if (tanggal == null) {
            dpTanggalMasuk.setStyle("-fx-border-color: #dc2626;");
            lblErrorTanggal.setText("Tanggal masuk wajib dipilih.");
            isValid = false;
        } else if (tanggal.isAfter(LocalDate.now())) {
            dpTanggalMasuk.setStyle("-fx-border-color: #dc2626;");
            lblErrorTanggal.setText("Tanggal masuk tidak boleh melebihi hari ini.");
            isValid = false;
        }

        if (khusus1.isEmpty()) {
            setErrorField(tfKhusus1, lblErrorKhusus1, "Kolom ini wajib diisi.");
            isValid = false;
        }

        if (rbHardware.isSelected() && khusus2.isEmpty()) {
            setErrorField(tfKhusus2, lblErrorKhusus2, "Biaya sparepart wajib diisi.");
            isValid = false;
        }

        if (!isValid) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Gagal",
                    "Data Formulir Belum Valid",
                    "Periksa kembali kolom yang bertanda merah sebelum menyimpan nota.");
            return;
        }

        try {
            double biayaJasa = Double.parseDouble(teksBiayaJasa);
            if (biayaJasa < 0) {
                throw new IllegalArgumentException("Biaya jasa tidak boleh bernilai negatif.");
            }

            LayananService notaBaru;
            if (rbHardware.isSelected()) {
                double biayaPart = Double.parseDouble(khusus2);
                if (biayaPart < 0) {
                    throw new IllegalArgumentException("Biaya sparepart tidak boleh bernilai negatif.");
                }
                notaBaru = new ServiceHardware(nama, merek, biayaJasa, khusus1, biayaPart);
            } else if (rbSoftware.isSelected()) {
                notaBaru = new ServiceSoftware(nama, merek, biayaJasa, khusus1);
            } else {
                notaBaru = new ServicePembersihan(nama, merek, biayaJasa, khusus1);
            }

            notaBaru.setNomorHp(noHp);
            notaBaru.setTanggalMasuk(tanggal);
            notaBaru.setCatatanKeluhan(taKeluhan.getText().trim());
            notaBaru.setPrioritas(chkPrioritas.isSelected());

            daftarNota.add(notaBaru);
            notaBaru.cetakNota();
            notaBaru.jalankanDiagnostik();

            resetForm();
            muatListNota(tfCariNota.getText());
            lblStatusBar.setText("Nota atas nama " + nama + " berhasil disimpan.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Sukses",
                    "Nota Service Berhasil Dicatat", notaBaru.getDetailLengkap());

        } catch (NumberFormatException e) {
            setErrorField(tfBiayaJasa, lblErrorBiayaJasa, "Biaya harus berupa angka valid.");
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Tipe Data",
                    "NumberFormatException Terdeteksi",
                    "Kolom Biaya Jasa / Sparepart hanya boleh diisi dengan angka.");
        } catch (IllegalArgumentException e) {
            setErrorField(tfBiayaJasa, lblErrorBiayaJasa, e.getMessage());
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Aturan Bisnis Dilanggar",
                    "Input Angka Tidak Valid", e.getMessage());
        } catch (Exception e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Sistem",
                    "Gagal Memproses Data", e.getMessage());
        }
    }

    @FXML
    private void handleLiveSearch(KeyEvent event) {
        muatListNota(tfCariNota.getText());
        lblStatusBar.setText("Pencarian aktif: \"" + tfCariNota.getText() + "\"");
    }

    @FXML
    private void handleKlikDaftar(MouseEvent event) {
        int idxList = lvDaftarNota.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) return;

        LayananService terpilih = daftarNota.get(indeksTampil.get(idxList));

        if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Detail Nota Service",
                    "Rincian Transaksi: " + terpilih.getNamaPelanggan(),
                    terpilih.getDetailLengkap());
        } else if (event.getButton() == MouseButton.SECONDARY) {
            lblStatusBar.setText(String.format("Klik kanan pada nota '%s' di koordinat (%.0f, %.0f)",
                    terpilih.getNamaPelanggan(), event.getX(), event.getY()));
        }
    }

    @FXML
    private void handleUpdateStatus(ActionEvent event) {
        try {
            int idxList = lvDaftarNota.getSelectionModel().getSelectedIndex();
            if (idxList < 0) {
                throw new NullPointerException("Pilih salah satu nota dari daftar terlebih dahulu.");
            }

            LayananService terpilih = daftarNota.get(indeksTampil.get(idxList));
            List<String> opsiStatus = List.of("Sedang Dicek Teknisi", "Menunggu Sparepart", "Selesai Dikerjakan", "Sudah Diambil Pelanggan");

            Optional<String> hasilStatus = DialogHelper.tampilkanPilihan(
                    "Update Progres Service",
                    "Pelanggan: " + terpilih.getNamaPelanggan() + " (" + terpilih.getTipeHp() + ")",
                    "Pilih status pengerjaan terbaru:",
                    "Sedang Dicek Teknisi",
                    opsiStatus);

            hasilStatus.ifPresent(statusBaru -> {
                lblStatusBar.setText("Status nota " + terpilih.getNamaPelanggan() + " diubah menjadi: " + statusBaru);
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Status Diperbarui",
                        "Progres service berhasil diperbarui menjadi: " + statusBaru);
            });
        } catch (NullPointerException e) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Ada Pilihan", e.getMessage());
        }
    }

    @FXML
    private void handleHapusNota(ActionEvent event) {
        int idxList = lvDaftarNota.getSelectionModel().getSelectedIndex();
        if (idxList < 0) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Dipilih",
                    "Pilih nota service yang ingin dihapus terlebih dahulu.");
            return;
        }

        int idxAsli = indeksTampil.get(idxList);
        LayananService target = daftarNota.get(idxAsli);

        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Penghapusan",
                "Hapus Nota: " + target.getNamaPelanggan(),
                "Apakah Anda yakin ingin menghapus catatan nota ini secara permanen?");

        if (setuju) {
            daftarNota.remove(idxAsli);
            muatListNota(tfCariNota.getText());
            lblStatusBar.setText("Nota milik " + target.getNamaPelanggan() + " telah dihapus.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Terhapus", "Data nota berhasil dihapus.");
        }
    }

    @FXML
    private void handleUbahNamaKonter(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Ubah Identitas Konter",
                "Pengaturan Nama Usaha Service HP",
                "Masukkan nama konter baru:",
                lblNamaKonter.getText());

        hasil.ifPresent(namaBaru -> {
            if (namaBaru.trim().length() < 3) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Nama Terlalu Pendek",
                        "Nama konter minimal terdiri dari 3 karakter.");
            } else {
                lblNamaKonter.setText(namaBaru.trim().toUpperCase());
                lblStatusBar.setText("Nama konter diperbarui menjadi: " + namaBaru.trim());
            }
        });
    }

    private void muatListNota(String filter) {
        lvDaftarNota.getItems().clear();
        indeksTampil.clear();

        String kunci = (filter == null) ? "" : filter.trim().toLowerCase();
        for (int i = 0; i < daftarNota.size(); i++) {
            LayananService item = daftarNota.get(i);
            if (kunci.isEmpty() || item.getNamaPelanggan().toLowerCase().contains(kunci)) {
                lvDaftarNota.getItems().add((indeksTampil.size() + 1) + ". " + item.getRingkasanList());
                indeksTampil.add(i);
            }
        }
        lblTotalNota.setText("Total Nota: " + daftarNota.size());
    }

    private void setErrorField(TextField field, Label labelError, String pesan) {
        field.setStyle("-fx-border-color: #dc2626;");
        labelError.setText(pesan);
    }

    private void bersihkanErrorForm() {
        tfNamaPelanggan.setStyle("");
        lblErrorNama.setText("");
        tfNomorHp.setStyle("");
        lblErrorNomorHp.setText("");
        cbMerekHp.setStyle("");
        lblErrorMerek.setText("");
        tfBiayaJasa.setStyle("");
        lblErrorBiayaJasa.setText("");
        dpTanggalMasuk.setStyle("");
        lblErrorTanggal.setText("");
        tfKhusus1.setStyle("");
        lblErrorKhusus1.setText("");
        tfKhusus2.setStyle("");
        lblErrorKhusus2.setText("");
    }

    private void resetForm() {
        bersihkanErrorForm();
        tfNamaPelanggan.clear();
        tfNomorHp.clear();
        cbMerekHp.setValue(null);
        tfBiayaJasa.clear();
        dpTanggalMasuk.setValue(LocalDate.now());
        tfKhusus1.clear();
        tfKhusus2.clear();
        taKeluhan.clear();
        chkPrioritas.setSelected(false);
    }
}
