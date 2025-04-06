package com.personal.converterfromxmltocsv.boot;

import com.personal.converterfromxmltocsv.repository.RadarXmlRepository;
import com.personal.converterfromxmltocsv.service.RadarConverterService;
import com.personal.converterfromxmltocsv.writter.CsvRadarWriter;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.File;

@SpringBootApplication
public class ConverterFromXmlToCsvApplication {

    public static void main(String[] args) {
        String input = "https://infocar.dgt.es/datex2/dgt/PredefinedLocationsPublication/radares/content.xml";

        String outputDrive = findCircuitPythonDrive();
        if (outputDrive==null) {
            return;
        }

        String output = outputDrive + "radars.csv";

        RadarXmlRepository repository = new RadarXmlRepository();
        CsvRadarWriter writer = new CsvRadarWriter();
        RadarConverterService service = new RadarConverterService(repository, writer);

        service.convert(input, output);
    }

    private static String findCircuitPythonDrive() {
        File[] roots = File.listRoots();
        for (File root : roots) {
            File marker = new File(root, "boot_out.txt");
            if (marker.exists()) {
                return root.getAbsolutePath();
            }
        }
        return null;
    }
}
