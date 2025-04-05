package com.personal.converterfromxmltocsv.boot;

import com.personal.converterfromxmltocsv.repository.RadarXmlRepository;
import com.personal.converterfromxmltocsv.service.RadarConverterService;
import com.personal.converterfromxmltocsv.writter.CsvRadarWriter;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ConverterFromXmlToCsvApplication {

    public static void main(String[] args) {
        String input = "https://infocar.dgt.es/datex2/dgt/PredefinedLocationsPublication/radares/content.xml";
        String output = "radars.csv";

        RadarXmlRepository repository = new RadarXmlRepository();
        CsvRadarWriter writer = new CsvRadarWriter();
        RadarConverterService service = new RadarConverterService(repository, writer);

        service.convert(input, output);
    }
}
