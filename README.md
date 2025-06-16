# 🛰️ Radar Coordinate Formatter

**Radar Coordinate Formatter** is a Java-based tool that converts traffic radar coordinates from XML (provided by Spain’s [DGT - Dirección General de Tráfico](https://www.dgt.es/)) into a simple CSV file.

The CSV output is compatible with CircuitPython devices or can be used in any GIS or data analysis environment.

---

## 🚀 Features

- 🗂️ **Automatic XML parsing** – Extracts radar coordinates (latitude and longitude) from a remote or local XML file.
- 📄 **CSV generation** – Saves coordinates in a standard decimal format.
- 🔍 **CircuitPython ready** – Detects a mounted CircuitPython drive and saves the CSV file directly to it.
- ⚙️ **Modular architecture** – Includes repository, service, and writer layers.
- 🧩 Built with **Spring Boot**, although not as a web app.

---

## 📁 Project Structure

```
com.personal.converterfromxmltocsv
├── boot                 → Main application entry point
├── model               → Coordinate model (latitude, longitude)
├── repository          → XML parsing logic
├── service             → Orchestration of read/write operations
└── writter             → CSV writer component
```

---

## 📦 Requirements

- Java 11 or higher
- Internet connection (for downloading from remote XML URL)
- (Optional) CircuitPython-compatible device mounted as USB storage

---

## 🧪 How to Run

Run the application using Gradle or your preferred Java IDE:

```bash
./gradlew bootRun
```

The application will:

1. Download radar data from the DGT XML endpoint.
2. Parse latitude and longitude coordinates.
3. Save the data into a file named `radars.csv`.

If a CircuitPython device is detected (by checking for `boot_out.txt` in the root directory), the CSV will be saved there.

---

## 🔗 Data Source

The radar data is fetched from the DGT (Spain’s traffic authority):

```
https://infocar.dgt.es/datex2/dgt/PredefinedLocationsPublication/radares/content.xml
```

---

## 📜 Example Output (CSV)

```
40.416775,-3.703790
41.387917,2.169919
...
```

---

## 🤝 Contributing

Feel free to open issues or submit pull requests. All feedback and contributions are welcome!

---

## 📄 License

This project is licensed under the MIT License.

---

## ✨ Author

Developed by [Sergio](https://github.com/Sergio-pv) – based on real-world DGT traffic data parsing needs.
