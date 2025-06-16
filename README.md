🔍 What it does:
This tool reads large and verbose XML files containing radar information, isolates only the relevant <latitude>
and <longitude> values, and exports them in a flattened, clean .csv format:

lat,lon
41.6192,-0.9496

⚙️ Key features:
🔄 Fully automated conversion from XML to CSV

🔍 Maintains correct lat/lon pairing order

⚡ Fast parsing (supports hundreds or thousands of entries)

🚀 Designed for use with GPS projects (like MicroPython on Raspberry Pi Pico)

💡 Easy to extend for other XML formats or GPS alert systems

🛠️ Built with:
Java 21+
Spring Boot
DOM or XPath XML parsing
Lombok

📦 Use case:
Perfect for building DIY GPS radar alert systems, where you need to preprocess raw XML data and generate optimized input
files for low-memory microcontrollers.
