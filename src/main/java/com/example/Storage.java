/*
* File: Storage.java
* Author: Doktor Kristóf Márk
* Copyright: 2026, Doktor Kristóf Márk
* Group: Szoft I/N
* Date: 2026-06-26
* Github: https://github.com/Dokkristof/
* Licenc: MIT
*/

package com.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Storage {
    
    private final static File FILENAME = new File("termes.txt");

    public static List<Crop> readFile() {
        try {
            return tryReadFile();
        } catch (FileNotFoundException e) {
            System.err.println(e.getMessage() + "\nHiba a fájl betöltése közben.");
            return new ArrayList<>();
        }
    }

    private static List<Crop> tryReadFile() throws FileNotFoundException {
        List<Crop> cropList = new ArrayList<>();
        try(Scanner sc = new Scanner(FILENAME, "utf8")) {
            sc.nextLine();
            while(sc.hasNextLine()) {
                String[] row = sc.nextLine().split(":");
                Crop crop = new Crop(
                    Integer.parseInt(row[0]),
                    row[1],
                    row[2],
                    Integer.parseInt(row[3]),
                    LocalDate.parse(row[4])
                );
                cropList.add(crop);
            }
        }
        return cropList;
    }
}
