package com.personal.converterfromxmltocsv.service;

import com.personal.converterfromxmltocsv.model.Coordinate;
import com.personal.converterfromxmltocsv.repository.RadarXmlRepository;
import com.personal.converterfromxmltocsv.writter.CsvRadarWriter;

import java.util.List;

public class RadarConverterService {

    private final RadarXmlRepository repository = new RadarXmlRepository();
    private final CsvRadarWriter writer = new CsvRadarWriter();

    public void convert(String inputXml, String outputCsv) {
        List<Coordinate> coords = repository.loadCoordinates(inputXml);
        if (coords.isEmpty()) {
            System.out.println("⚠️ No coordinates found.");
            return;
        }
        writer.writeCoordinates(outputCsv, coords);
    }
}
