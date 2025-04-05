package com.personal.converterfromxmltocsv.boot;

import com.personal.converterfromxmltocsv.repository.RadarXmlRepository;
import com.personal.converterfromxmltocsv.service.RadarConverterService;
import com.personal.converterfromxmltocsv.writter.CsvRadarWriter;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class ConverterFromXmlToCsvApplicationTest {

    @Test
    void main_shouldInvokeConvert() {
        RadarXmlRepository repository = mock(RadarXmlRepository.class);
        CsvRadarWriter writer = mock(CsvRadarWriter.class);
        RadarConverterService service = spy(new RadarConverterService(repository, writer));

        service.convert("content.xml", "radars.csv");

        verify(service, times(1)).convert("content.xml", "radars.csv");
    }
}
