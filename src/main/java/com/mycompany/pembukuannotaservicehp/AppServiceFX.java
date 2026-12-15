/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pembukuannotaservicehp;

import com.mycompany.pembukuannotaservicehp.controller.DashboardServiceController;
import com.mycompany.pembukuannotaservicehp.model.PembukuanModel;
import com.mycompany.pembukuannotaservicehp.util.DialogHelper;
import java.io.File;
import java.net.URL;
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
            PembukuanModel model = new PembukuanModel();
            try {
                model.muatDariFile();
            } catch (Exception e) {
                System.out.println("Memulai dengan database file baru.");
            }

            URL fxmlUrl = getClass().getResource("/com/mycompany/pembukuannotaservicehp/view/DashboardService.fxml");
            if (fxmlUrl == null) {
                fxmlUrl = new File("src/main/resources/com/mycompany/pembukuannotaservicehp/view/DashboardService.fxml").toURI().toURL();
            }
            FXMLLoader loader = new FXMLLoader(fxmlUrl);
            Parent root = loader.load();

            DashboardServiceController controller = loader.getController();
            controller.setModel(model);

            Scene scene = new Scene(root);
            primaryStage.setTitle("Sistem Pembukuan Nota Service HP — Arsitektur MVC");
            primaryStage.setScene(scene);

            primaryStage.setOnCloseRequest(event -> {
                boolean keluar = DialogHelper.tampilkanKonfirmasi(
                        "Konfirmasi Keluar",
                        "Tutup Aplikasi Pembukuan Service HP",
                        "Seluruh perubahan sudah tersimpan otomatis di data_nota.dat. Yakin keluar?");
                if (!keluar) {
                    event.consume();
                }
            });

            primaryStage.show();
        } catch (Exception e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Memuat Antarmuka",
                    "File FXML Tidak Ditemukan / Rusak", "Detail: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}