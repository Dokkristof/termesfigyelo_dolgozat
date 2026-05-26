/*
* File: MainSceneController.java
* Author: Doktor Kristóf Márk
* Copyright: 2026, Doktor Kristóf Márk
* Group: Szoft I/N
* Date: 2026-06-26
* Github: https://github.com/Dokkristof/
* Licenc: MIT
*/

package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class MainSceneController {

    @FXML
    private Button aboutButton;

    @FXML
    private Button cropButton;

    @FXML
    public void initialize() {
        initEvent();
    }

    void initEvent() {
        aboutButton.setOnAction(e -> onClickAboutScene());
        cropButton.setOnAction(e -> onClickCropScene());
    }

    void onClickAboutScene() {
        App.setRoot("aboutScene");
    }

    void onClickCropScene() {
        App.setRoot("cropScene");
    }
}
