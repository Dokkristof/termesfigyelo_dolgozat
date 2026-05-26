/*
* File: AboutSceneController.java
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

public class AboutSceneController {

    @FXML
    private Button backButton;

    @FXML
    public void initialize() {
        initEvent();
    }

    void initEvent() {
        backButton.setOnAction(e -> onClickMainScene());
    }

    void onClickMainScene() {
        App.setRoot("mainScene");
    }
}
