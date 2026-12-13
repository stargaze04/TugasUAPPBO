/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pembukuannotaservicehp;
import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;
/**
 *
 * @author Bintang
 */
public class AppServiceFX extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            java.net.URL fxmlUrl = getClass().getResource("/com/mycompany/pembukuannotaservicehp/DashboardService.fxml");
            if (fxmlUrl == null) {
                fxmlUrl = new java.io.File("src/main/resources/com/mycompany/pembukuannotaservicehp/DashboardService.fxml").toURI().toURL();
            }
            FXMLLoader loader = new FXMLLoader(fxmlUrl);
            Parent root = loader.load();

            Scene scene = new Scene(root);
            primaryStage.setTitle("Sistem Pembukuan Nota Service HP - JavaFX FXML");
            primaryStage.setScene(scene);

            primaryStage.setOnCloseRequest(event -> {
                boolean keluar = DialogHelper.tampilkanKonfirmasi(
                        "Konfirmasi Keluar",
                        "Tutup Aplikasi Pembukuan Service HP",
                        "Pastikan seluruh transaksi hari ini sudah dicatat. Yakin ingin keluar?");
                if (!keluar) {
                    event.consume();
                }
            });

            primaryStage.show();
        } catch (IOException | NullPointerException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Memuat Antarmuka",
                    "File FXML Tidak Ditemukan / Rusak",
                    "Pastikan DashboardService.fxml berada di folder resources yang sesuai.\nDetail: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
