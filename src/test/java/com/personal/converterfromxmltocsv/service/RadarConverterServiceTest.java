package com.personal.converterfromxmltocsv.service;

import com.personal.converterfromxmltocsv.model.Coordinate;
import com.personal.converterfromxmltocsv.repository.RadarXmlRepository;
import com.personal.converterfromxmltocsv.writter.CsvRadarWriter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.Arrays;
import java.util.Collections;

import static org.mockito.Mockito.*;

class RadarConverterServiceTest {

    @Mock
    private RadarXmlRepository repository;

    @Mock
    private CsvRadarWriter writer;

    @InjectMocks
    private RadarConverterService service;

    @BeforeEach
    void setup() {
        repository = mock(RadarXmlRepository.class);
        writer = mock(CsvRadarWriter.class);
        service = new RadarConverterService(repository, writer);
    }

    @Test
    void convert_shouldWriteWhenCoordinatesArePresent() {
        Coordinate coord1 = new Coordinate(41.0, 2.0);
        Coordinate coord2 = new Coordinate(40.0, -3.0);
        when(repository.loadCoordinates("input.xml")).thenReturn(Arrays.asList(coord1, coord2));

        service.convert("input.xml", "output.csv");

        verify(writer).writeCoordinates("output.csv", Arrays.asList(coord1, coord2));
    }

    @Test
    void convert_shouldNotWriteWhenNoCoordinates() {
        when(repository.loadCoordinates("input.xml")).thenReturn(Collections.emptyList());

        service.convert("input.xml", "output.csv");

        verify(writer, never()).writeCoordinates(any(), any());
    }
}