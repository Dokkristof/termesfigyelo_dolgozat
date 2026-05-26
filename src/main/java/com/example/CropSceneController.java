/*
* File: CropSceneController.java
* Author: Doktor Kristóf Márk
* Copyright: 2026, Doktor Kristóf Márk
* Group: Szoft I/N
* Date: 2026-06-26
* Github: https://github.com/Dokkristof/
* Licenc: MIT
*/

package com.example;

import java.time.LocalDate;
import java.util.List;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class CropSceneController {

    @FXML
    private Button backButton;

    @FXML
    private TableView<Crop> cropTable;

    @FXML
    private TableColumn<Crop, Integer> harvestAmountCol;

    @FXML
    private TableColumn<Crop, LocalDate> harvestEndCol;

    @FXML
    private TableColumn<Crop, Integer> idCol;

    @FXML
    private TableColumn<Crop, String> nameCol;

    @FXML
    private TableColumn<Crop, String> sittingCol;
    
    @FXML
    private Label wheatAmount;

    @FXML
    private Label wheatSettingNumber;


    @FXML
    public void initialize() {
        List<Crop> cropList = Storage.readFile();
        initEvent();
        renderTable(cropList);
        loadWheatStats(cropList);
    }

    void initEvent() {
        backButton.setOnAction(e -> onClickMainScene());
    }

    void renderTable(List<Crop> cropList) {
        this.idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        this.nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        this.sittingCol.setCellValueFactory(new PropertyValueFactory<>("sitting"));
        this.harvestAmountCol.setCellValueFactory(new PropertyValueFactory<>("harvestAmount"));
        this.harvestEndCol.setCellValueFactory(new PropertyValueFactory<>("harvestEnd"));
        cropTable.getItems().addAll(cropList);
    }

    void loadWheatStats(List<Crop> cropList) {
        int wheatCounter = 0;
        int wheatWeight = 0;
        for (Crop crop : cropList) {
            if(crop.getName().equals("búza")) {
                wheatCounter++;
                wheatWeight += crop.getHarvestAmount();
            }
        }
        this.wheatSettingNumber.setText("A búza dűlők száma: " + wheatCounter);
        this.wheatAmount.setText("Az összes termesztett búza (q): " + wheatWeight);
    }

    void onClickMainScene() {
        App.setRoot("mainScene");
    }
}
