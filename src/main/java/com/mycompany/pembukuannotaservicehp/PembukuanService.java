/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pembukuannotaservicehp;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
/**
 *
 * @author Bintang
 */
public class PembukuanService extends Application {

    private KonterService konter;
    private Stage primaryStage;
    private Scene sceneLogin;
    private Scene sceneDashboard;
    private Label lblKasirAktif;
    private Label lblStatistik;
    private Label lblStatusBar;
    private TextArea taDaftarNota;
    private TextField tfCari;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;

        konter = new KonterService("Konter Service HP Kejora", "POS-01", "v13.0");
        konter.muatDataObjek();

        sceneLogin = buatSceneLogin();
        sceneDashboard = buatSceneDashboard();

        primaryStage.setTitle("Pembukuan Service HP - Login");
        primaryStage.setScene(sceneLogin);
        primaryStage.setResizable(false);
        primaryStage.setMinWidth(420);
        primaryStage.setMinHeight(320);
        primaryStage.centerOnScreen();

        primaryStage.setOnCloseRequest(event -> {
            konter.simpanDataObjek();
            System.out.println("Aplikasi ditutup. Data otomatis tersimpan.");
        });

        primaryStage.show();
    }

    private Scene buatSceneLogin() {
        VBox rootLogin = new VBox(15);
        rootLogin.setPadding(new Insets(25));
        rootLogin.setAlignment(Pos.CENTER);
        rootLogin.setStyle("-fx-background-color: #f4f6f9;");

        Label lblJudul = new Label("PEMBUKUAN SERVICE HP");
        lblJudul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1f3a5f;");
        Label lblSubjudul = new Label("Silakan login menggunakan akun kasir (admin / 1234)");
        lblSubjudul.setStyle("-fx-font-size: 12px; -fx-text-fill: #555555;");

        GridPane gridForm = new GridPane();
        gridForm.setHgap(10);
        gridForm.setVgap(10);
        gridForm.setAlignment(Pos.CENTER);

        Label lblUser = new Label("Username:");
        TextField tfUsername = new TextField();
        tfUsername.setPromptText("Masukkan username...");
        tfUsername.setPrefWidth(210);

        Label lblPass = new Label("Password:");
        PasswordField pfPassword = new PasswordField();
        pfPassword.setPromptText("Masukkan password...");
        pfPassword.setPrefWidth(210);

        gridForm.add(lblUser, 0, 0);
        gridForm.add(tfUsername, 1, 0);
        gridForm.add(lblPass, 0, 1);
        gridForm.add(pfPassword, 1, 1);

        Label lblInfoLogin = new Label("Tips: Tekan Enter untuk masuk, atau ESC untuk reset form.");
        lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");

        Button btnLogin = new Button("Masuk");
        btnLogin.setStyle("-fx-background-color: #2563eb; -fx-text-fill: white; -fx-font-weight: bold;");
        btnLogin.setPrefWidth(100);

        Button btnReset = new Button("Reset");
        btnReset.setStyle("-fx-background-color: #e2e8f0; -fx-text-fill: #1e293b;");
        btnReset.setPrefWidth(100);

        HBox boxTombol = new HBox(10, btnLogin, btnReset);
        boxTombol.setAlignment(Pos.CENTER);

        rootLogin.getChildren().addAll(lblJudul, lblSubjudul, gridForm, boxTombol, lblInfoLogin);
        Scene scene = new Scene(rootLogin, 420, 310);

        Runnable aksiLogin = () -> {
            String user = tfUsername.getText().trim();
            String pass = pfPassword.getText();

            if (user.equalsIgnoreCase("admin") && pass.equals("1234")) {
                lblKasirAktif.setText("Kasir: " + user);
                perbaruiTampilanNota();
                lblStatusBar.setText("Berhasil login sebagai " + user + ".");

                primaryStage.setTitle("Pembukuan Service HP - Dashboard Utama");
                primaryStage.setScene(sceneDashboard);
                primaryStage.setResizable(true);
                primaryStage.setMinWidth(860);
                primaryStage.setMinHeight(560);
                primaryStage.centerOnScreen();

                tfUsername.clear();
                pfPassword.clear();
                lblInfoLogin.setText("Tips: Tekan Enter untuk masuk, atau ESC untuk reset form.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");
            } else {
                lblInfoLogin.setText("Login gagal! Gunakan username 'admin' dan password '1234'.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #dc2626;");
            }
        };

        btnLogin.setOnAction(event -> aksiLogin.run());
        pfPassword.setOnAction(event -> aksiLogin.run());
        btnReset.setOnAction(event -> {
            tfUsername.clear();
            pfPassword.clear();
            lblInfoLogin.setText("Form login telah dibersihkan.");
            lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");
        });

        btnLogin.setOnMouseEntered(event ->
            btnLogin.setStyle("-fx-background-color: #1d4ed8; -fx-text-fill: white; -fx-font-weight: bold;"));
        btnLogin.setOnMouseExited(event ->
            btnLogin.setStyle("-fx-background-color: #2563eb; -fx-text-fill: white; -fx-font-weight: bold;"));

        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                tfUsername.clear();
                pfPassword.clear();
                lblInfoLogin.setText("Shortcut [ESC] ditekan: Form direset.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #0284c7;");
            }
        });

        return scene;
    }

    private Scene buatSceneDashboard() {
        BorderPane rootDashboard = new BorderPane();

        HBox navbar = new HBox(15);
        navbar.setPadding(new Insets(12, 20, 12, 20));
        navbar.setAlignment(Pos.CENTER_LEFT);
        navbar.setStyle("-fx-background-color: #1f3a5f;");

        Label lblAppTitle = new Label("PEMBUKUAN NOTA SERVICE HP - DASHBOARD");
        lblAppTitle.setStyle("-fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        lblKasirAktif = new Label("Kasir: -");
        lblKasirAktif.setStyle("-fx-text-fill: #e2e8f0; -fx-font-size: 13px;");

        Button btnLogout = new Button("Logout");
        btnLogout.setStyle("-fx-background-color: #ef4444; -fx-text-fill: white; -fx-font-weight: bold;");

        navbar.getChildren().addAll(lblAppTitle, spacer, lblKasirAktif, btnLogout);
        rootDashboard.setTop(navbar);

        VBox sidebar = new VBox(12);
        sidebar.setPadding(new Insets(15));
        sidebar.setPrefWidth(220);
        sidebar.setStyle("-fx-background-color: #e9eef5; -fx-border-color: #cbd5e1; -fx-border-width: 0 1 0 0;");

        Label lblMenu = new Label("PANEL KONTROL");
        lblMenu.setStyle("-fx-font-weight: bold; -fx-text-fill: #1f3a5f;");

        lblStatistik = new Label();
        lblStatistik.setStyle("-fx-font-size: 12px; -fx-text-fill: #334155;");

        Button btnSimpanFile = new Button("Simpan Data (.dat)");
        btnSimpanFile.setMaxWidth(Double.MAX_VALUE);

        Button btnRefresh = new Button("Muat Ulang Daftar");
        btnRefresh.setMaxWidth(Double.MAX_VALUE);

        Label lblHintMouse = new Label("Tips: Klik ganda area daftar nota untuk refresh cepat.");
        lblHintMouse.setWrapText(true);
        lblHintMouse.setStyle("-fx-font-size: 11px; -fx-text-fill: #64748b;");

        sidebar.getChildren().addAll(lblMenu, lblStatistik, btnSimpanFile, btnRefresh, lblHintMouse);
        rootDashboard.setLeft(sidebar);

        VBox kontenUtama = new VBox(12);
        kontenUtama.setPadding(new Insets(15));

        Label lblFormHeader = new Label("Tambah Catatan Service Baru");
        lblFormHeader.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #1f3a5f;");

        GridPane gridNota = new GridPane();
        gridNota.setHgap(10);
        gridNota.setVgap(8);

        ComboBox<String> cbJenis = new ComboBox<>();
        cbJenis.getItems().addAll("Hardware", "Software", "Pembersihan");
        cbJenis.setValue("Hardware");
        cbJenis.setPrefWidth(230);

        TextField tfPelanggan = new TextField();
        tfPelanggan.setPromptText("Nama Pelanggan");
        tfPelanggan.setPrefWidth(230);

        TextField tfTipeHp = new TextField();
        tfTipeHp.setPromptText("Tipe/Brand HP");

        TextField tfBiayaJasa = new TextField();
        tfBiayaJasa.setPromptText("Nominal Biaya");

        Label lblKhusus1 = new Label("Nama Sparepart:");
        TextField tfKhusus1 = new TextField();
        tfKhusus1.setPromptText("Contoh: LCD OLED");

        Label lblKhusus2 = new Label("Biaya Sparepart (Rp):");
        TextField tfKhusus2 = new TextField();
        tfKhusus2.setPromptText("Contoh: 350000");

        Button btnTambah = new Button("Tambah Nota");
        btnTambah.setStyle("-fx-background-color: #16a34a; -fx-text-fill: white; -fx-font-weight: bold;");

        gridNota.add(new Label("Jenis Layanan:"), 0, 0);
        gridNota.add(cbJenis, 1, 0);
        gridNota.add(new Label("Nama Pelanggan:"), 0, 1);
        gridNota.add(tfPelanggan, 1, 1);
        gridNota.add(new Label("Tipe HP:"), 0, 2);
        gridNota.add(tfTipeHp, 1, 2);
        gridNota.add(new Label("Biaya Jasa Dasar (Rp):"), 0, 3);
        gridNota.add(tfBiayaJasa, 1, 3);
        gridNota.add(lblKhusus1, 0, 4);
        gridNota.add(tfKhusus1, 1, 4);
        gridNota.add(lblKhusus2, 0, 5);
        gridNota.add(tfKhusus2, 1, 5);
        gridNota.add(btnTambah, 1, 6);

        HBox barCari = new HBox(10);
        barCari.setAlignment(Pos.CENTER_LEFT);
        tfCari = new TextField();
        tfCari.setPromptText("Ketik nama pelanggan atau tipe HP untuk Live Search...");
        HBox.setHgrow(tfCari, Priority.ALWAYS);
        barCari.getChildren().addAll(new Label("Cari Nota:"), tfCari);

        taDaftarNota = new TextArea();
        taDaftarNota.setEditable(false);
        taDaftarNota.setPrefRowCount(8);
        taDaftarNota.setStyle("-fx-font-family: 'Monospaced'; -fx-font-size: 12px;");
        VBox.setVgrow(taDaftarNota, Priority.ALWAYS);

        kontenUtama.getChildren().addAll(lblFormHeader, gridNota, barCari, taDaftarNota);
        rootDashboard.setCenter(kontenUtama);

        HBox statusBar = new HBox();
        statusBar.setPadding(new Insets(8, 15, 8, 15));
        statusBar.setStyle("-fx-background-color: #f1f5f9; -fx-border-color: #cbd5e1; -fx-border-width: 1 0 0 0;");
        lblStatusBar = new Label("Siap digunakan.");
        lblStatusBar.setStyle("-fx-font-size: 12px; -fx-text-fill: #334155;");
        statusBar.getChildren().add(lblStatusBar);
        rootDashboard.setBottom(statusBar);

        cbJenis.setOnAction(event -> {
            String jenis = cbJenis.getValue();
            if ("Hardware".equals(jenis)) {
                lblKhusus1.setText("Nama Sparepart:");
                tfKhusus1.setPromptText("Contoh: LCD OLED");
                lblKhusus2.setVisible(true);
                tfKhusus2.setVisible(true);
            } else if ("Software".equals(jenis)) {
                lblKhusus1.setText("Jenis Tindakan:");
                tfKhusus1.setPromptText("Contoh: Flashing ROM / Bypass");
                lblKhusus2.setVisible(false);
                tfKhusus2.setVisible(false);
            } else {
                lblKhusus1.setText("Area Pembersihan:");
                tfKhusus1.setPromptText("Contoh: Speaker / Konektor");
                lblKhusus2.setVisible(false);
                tfKhusus2.setVisible(false);
            }
        });

        btnTambah.setOnAction(event -> {
            try {
                String jenis = cbJenis.getValue();
                String pelanggan = tfPelanggan.getText().trim();
                String tipeHp = tfTipeHp.getText().trim();
                String detail1 = tfKhusus1.getText().trim();

                if (pelanggan.isEmpty() || tipeHp.isEmpty() || tfBiayaJasa.getText().trim().isEmpty() || detail1.isEmpty()) {
                    lblStatusBar.setText("Gagal: Semua kolom wajib diisi!");
                    return;
                }

                double biayaJasa = Double.parseDouble(tfBiayaJasa.getText().trim());

                if ("Hardware".equals(jenis)) {
                    if (tfKhusus2.getText().trim().isEmpty()) {
                        lblStatusBar.setText("Gagal: Biaya sparepart wajib diisi!");
                        return;
                    }
                    double biayaPart = Double.parseDouble(tfKhusus2.getText().trim());
                    konter.tambahNota(new ServiceHardware(pelanggan, tipeHp, biayaJasa, detail1, biayaPart));
                } else if ("Software".equals(jenis)) {
                    konter.tambahNota(new ServiceSoftware(pelanggan, tipeHp, biayaJasa, detail1));
                } else {
                    konter.tambahNota(new ServicePembersihan(pelanggan, tipeHp, biayaJasa, detail1));
                }

                tfPelanggan.clear();
                tfTipeHp.clear();
                tfBiayaJasa.clear();
                tfKhusus1.clear();
                tfKhusus2.clear();
                perbaruiTampilanNota();
                lblStatusBar.setText("Sukses: Nota pelanggan \"" + pelanggan + "\" berhasil ditambahkan.");
            } catch (NumberFormatException e) {
                lblStatusBar.setText("Error: Biaya jasa dan biaya sparepart harus berupa angka!");
            } catch (IllegalArgumentException e) {
                lblStatusBar.setText("Error: " + e.getMessage());
            }
        });

        btnSimpanFile.setOnAction(event -> {
            konter.simpanDataObjek();
            lblStatusBar.setText("Data nota berhasil disimpan ke data_konter.dat.");
        });

        btnRefresh.setOnAction(event -> {
            tfCari.clear();
            perbaruiTampilanNota();
            lblStatusBar.setText("Daftar nota berhasil dimuat ulang.");
        });

        btnLogout.setOnAction(event -> {
            konter.simpanDataObjek();
            primaryStage.setTitle("Pembukuan Service HP - Login Kasir");
            primaryStage.setScene(sceneLogin);
            primaryStage.setResizable(false);
            primaryStage.setMinWidth(420);
            primaryStage.setMinHeight(320);
            primaryStage.setWidth(420);
            primaryStage.setHeight(330);
            primaryStage.centerOnScreen();
        });

        tfCari.setOnKeyReleased(event -> {
            String kataKunci = tfCari.getText();
            taDaftarNota.setText(konter.cariNotaLiveTeks(kataKunci));
            lblStatusBar.setText("Filter pencarian aktif: \"" + kataKunci + "\"");
        });

        btnTambah.setOnMouseEntered(event -> {
            btnTambah.setStyle("-fx-background-color: #15803d; -fx-text-fill: white; -fx-font-weight: bold;");
            lblStatusBar.setText("Klik untuk menyimpan catatan service baru.");
        });
        btnTambah.setOnMouseExited(event ->
            btnTambah.setStyle("-fx-background-color: #16a34a; -fx-text-fill: white; -fx-font-weight: bold;"));

        taDaftarNota.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                tfCari.clear();
                perbaruiTampilanNota();
                lblStatusBar.setText("Double-click terdeteksi: Daftar nota disegarkan.");
            }
        });

        return new Scene(rootDashboard, 880, 580);
    }

    private void perbaruiTampilanNota() {
        taDaftarNota.setText(konter.getSemuaNotaTeks());
        lblStatistik.setText(
            "Konter : " + konter.getNamaKonter() + "\n" +
            "Total Nota : " + konter.getJumlahNota() + "\n" +
            "Total Teknisi : " + konter.getJumlahTeknisi()
        );
    }

    public static void main(String[] args) {
        launch(args);
    }
}