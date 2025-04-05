package com.personal.converterfromxmltocsv.repository;

import com.personal.converterfromxmltocsv.model.Coordinate;
import org.junit.jupiter.api.Test;

import java.net.URL;
import java.nio.file.Paths;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RadarXmlRepositoryTest {

    @Test
    void loadCoordinates_shouldReturnCorrectCoordinates() throws Exception {
        RadarXmlRepository repository = new RadarXmlRepository();

        URL resource = getClass().getClassLoader().getResource("test-content.xml");
        assertNotNull(resource, "Test XML not found");

        String path = Paths.get(resource.toURI()).toString();

        List<Coordinate> result = repository.loadCoordinates(path);

        assertEquals(2, result.size(), "Should return two coordinates");

        Coordinate first = result.get(0);
        Coordinate second = result.get(1);

        assertEquals(41.123456, first.getLatitude(), 0.000001);
        assertEquals(2.654321, first.getLongitude(), 0.000001);

        assertEquals(40.987654, second.getLatitude(), 0.000001);
        assertEquals(-3.123456, second.getLongitude(), 0.000001);
    }
}
