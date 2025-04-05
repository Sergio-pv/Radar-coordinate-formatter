package com.personal.converterfromxmltocsv.service;

import com.personal.converterfromxmltocsv.model.Coordinate;
import com.personal.converterfromxmltocsv.repository.RadarXmlRepository;
import com.personal.converterfromxmltocsv.writter.CsvRadarWriter;

import java.util.List;

public class RadarConverterService {

    private final RadarXmlRepository repository;
    private final CsvRadarWriter writer;

    public RadarConverterService(RadarXmlRepository repository, CsvRadarWriter writer) {
        this.repository = repository;
        this.writer = writer;
    }

    public void convert(String inputXml, String outputCsv) {
        List<Coordinate> coords = repository.loadCoordinates(inputXml);
        if (coords.isEmpty()) {
            return;
        }
        writer.writeCoordinates(outputCsv, coords);
    }
}
