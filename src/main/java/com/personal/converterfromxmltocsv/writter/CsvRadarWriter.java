package com.personal.converterfromxmltocsv.writter;

import com.personal.converterfromxmltocsv.model.Coordinate;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.List;

public class CsvRadarWriter {

    public void writeCoordinates(String outputFile, List<Coordinate> coordinates) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile))) {
            for (Coordinate coord : coordinates) {
                writer.printf("%.6f,%.6f%n", coord.getLatitude(), coord.getLongitude());
            }
            System.out.printf("✅ Saved %d coordinates to %s%n", coordinates.size(), outputFile);
        } catch (Exception e) {
            System.err.println("❌ Error writing CSV: " + e.getMessage());
        }
    }
}