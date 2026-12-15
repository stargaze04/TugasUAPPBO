/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pembukuannotaservicehp.util;

import java.util.List;
import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.TextInputDialog;
/**
 *
 * @author Bintang
 */
public class DialogHelper {

    public static void tampilkanAlert(AlertType tipe, String judul, String header, String konten) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(header);
        alert.setContentText(konten);
        alert.showAndWait();
    }

    public static boolean tampilkanKonfirmasi(String judul, String header, String konten) {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle(judul);
        alert.setHeaderText(header);
        alert.setContentText(konten);
        Optional<ButtonType> hasil = alert.showAndWait();
        return hasil.isPresent() && hasil.get() == ButtonType.OK;
    }

    public static Optional<String> tampilkanTextInput(String judul, String header, String konten, String nilaiAwal) {
        TextInputDialog dialog = new TextInputDialog(nilaiAwal);
        dialog.setTitle(judul);
        dialog.setHeaderText(header);
        dialog.setContentText(konten);
        return dialog.showAndWait();
    }

    public static Optional<String> tampilkanChoiceDialog(String judul, String header, String konten,
                                                         List<String> pilihan, String defaultPilihan) {
        ChoiceDialog<String> dialog = new ChoiceDialog<>(defaultPilihan, pilihan);
        dialog.setTitle(judul);
        dialog.setHeaderText(header);
        dialog.setContentText(konten);
        return dialog.showAndWait();
    }
}