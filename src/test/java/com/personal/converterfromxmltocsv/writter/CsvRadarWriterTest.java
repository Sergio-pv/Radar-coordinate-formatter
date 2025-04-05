package com.personal.converterfromxmltocsv.writter;

import com.personal.converterfromxmltocsv.model.Coordinate;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.*;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CsvRadarWriterTest {

    private final String testOutputFile = "test-output.csv";

    @AfterEach
    void cleanup() throws IOException {
        Files.deleteIfExists(new File(testOutputFile).toPath());
    }

    @Test
    void writeCoordinates_writesCorrectFormat() throws IOException {
        List<Coordinate> coords = Arrays.asList(
                new Coordinate(41.40338, 2.17403),
                new Coordinate(40.71278, -74.00594)
        );

        CsvRadarWriter writer = new CsvRadarWriter();

        writer.writeCoordinates(testOutputFile, coords);

        File file = new File(testOutputFile);
        assertTrue(file.exists(), "The output file should exist");

        List<String> lines = Files.readAllLines(file.toPath());
        assertEquals(2, lines.size(), "There should be 2 lines in the CSV");
        assertEquals("41.403380,2.174030", lines.get(0));
        assertEquals("40.712780,-74.005940", lines.get(1));
    }
}
