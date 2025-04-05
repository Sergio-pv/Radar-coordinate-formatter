package com.personal.converterfromxmltocsv.writter;

import com.personal.converterfromxmltocsv.model.Coordinate;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.List;
import java.util.Locale;
import java.util.logging.Logger;

public class CsvRadarWriter {

    private static final Logger logger = Logger.getLogger(CsvRadarWriter.class.getName());

    public void writeCoordinates(String outputFile, List<Coordinate> coordinates) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile))) {
            for (Coordinate coord : coordinates) {
                writer.printf(Locale.US, "%.6f,%.6f%n", coord.getLatitude(), coord.getLongitude());
            }
        } catch (Exception e) {
            logger.severe("Error writing CSV: " + e.getMessage());
        }
    }
}