/*
* File: Crop.java
* Author: Doktor Kristóf Márk
* Copyright: 2026, Doktor Kristóf Márk
* Group: Szoft I/N
* Date: 2026-06-26
* Github: https://github.com/Dokkristof/
* Licenc: MIT
*/

package com.example;

import java.time.LocalDate;

public class Crop {
    
    private int id;
    private String name;
    private String sitting;
    private int harvestAmount;
    private LocalDate harvestEnd;

    public Crop() {}

    public Crop(String name, String sitting, int harvestAmount, LocalDate harvestEnd) {
        this.name = name;
        this.sitting = sitting;
        this.harvestAmount = harvestAmount;
        this.harvestEnd = harvestEnd;
    }

    public Crop(int id, String name, String sitting, int harvestAmount, LocalDate harvestEnd) {
        this.id = id;
        this.name = name;
        this.sitting = sitting;
        this.harvestAmount = harvestAmount;
        this.harvestEnd = harvestEnd;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSitting() {
        return sitting;
    }

    public void setSitting(String sitting) {
        this.sitting = sitting;
    }

    public int getHarvestAmount() {
        return harvestAmount;
    }

    public void setHarvestAmount(int harvestAmount) {
        this.harvestAmount = harvestAmount;
    }

    public LocalDate getHarvestEnd() {
        return harvestEnd;
    }

    public void setHarvestEnd(LocalDate harvestEnd) {
        this.harvestEnd = harvestEnd;
    }
}
