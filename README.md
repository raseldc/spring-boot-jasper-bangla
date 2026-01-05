# Spring Boot JasperReports Bangla - Bengali PDF Report Generator 🇧🇩

> **Complete Solution: Spring Boot + JasperReports + Bangla Font Support**

A production-ready **Spring Boot JasperReports Bangla** application demonstrating how to properly configure and render **Bangla/Bengali text in PDF reports** using JasperReports. This project solves the common issue where Bangla characters appear as boxes or garbled text in PDFs.

**Keywords:** `spring boot`, `jasperreports`, `bangla`, `bengali`, `pdf generation`, `font embedding`, `identity-h encoding`, `complex scripts`, `internationalization`

## ⚠️ The Problem This Solves

When using JasperReports with Bangla text, developers often encounter:
- ❌ Bangla characters rendering as empty boxes
- ❌ Text appearing as mojibake (garbled characters)
- ❌ Font not recognized by JasperReports
- ❌ Identity-H encoding issues

**This project provides a complete, working solution!**

## ✨ Key Features

- ✅ **Bangla Text Rendering**: Full Bengali character support in PDF reports
- ✅ **Proper Font Configuration**: Complete font extension setup for JasperReports
- ✅ **Identity-H Encoding**: Correct PDF encoding for complex scripts
- ✅ **Spring Boot 3.3.3**: Modern Java 21+ application
- ✅ **JasperReports 6.21.5**: Latest stable version with font support
- ✅ **Noto Serif Bengali Fonts**: Professional TrueType fonts included
- ✅ **REST API**: Easy-to-use endpoints for health checks and PDF generation
- ✅ **Embedded Fonts**: Fonts embedded in PDFs for portability

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/example/demo/
│   │       ├── SpringBootJasperBangla.java          # Main Spring Boot application
│   │       └── controller/
│   │           └── ReportController.java            # REST endpoints (/ping, /bangla-report)
│   └── resources/
│       ├── application.properties                   # ⭐ JasperReports font extension config
│       ├── fonts/
│       │   ├── bangla-fonts.xml                    # ⭐ CRITICAL: Bangla font family definitions
│       │   ├── NotoSerifBengali-Regular.ttf        # Regular Bangla font (TTF)
│       │   └── NotoSerifBengali-Bold.ttf           # Bold Bangla font (TTF)
│       └── reports/
│           └── bangla_report.jrxml                 # Sample JasperReports template with Bangla
└── test/
    └── java/com/example/demo/
```

### 🔑 Critical Files for Bangla Support

1. **`application.properties`** - Registers the font extension factory
2. **`fonts/bangla-fonts.xml`** - Defines the "Bangla" font family with Identity-H encoding
3. **`fonts/*.ttf`** - Actual TrueType font files (Noto Serif Bengali)
4. **`reports/*.jrxml`** - JasperReports templates using fontName="Bangla"

## 📋 Requirements

- **Java**: 21+
- **Maven**: 3.6+ (or use included mvnw/mvnw.cmd)
- **Spring Boot**: 3.3.3
- **JasperReports**: 6.21.5

## 🔴 The Bangla Font Problem (and How This Solves It)

### Why Does Bangla Not Work in JasperReports by Default?

1. **Encoding Issue**: JasperReports uses ASCII/WinAnsiEncoding by default, which doesn't support Bangla Unicode characters
2. **Font Support**: Most systems don't have Bangla fonts installed
3. **Complex Script**: Bangla is a complex script that requires proper shaping and encoding
4. **Glyph Mapping**: Characters need to be mapped to correct glyphs in the font file

### What This Project Does

| Problem | Solution |
|---------|----------|
| Default encoding doesn't support Bangla | Use **Identity-H encoding** in `bangla-fonts.xml` |
| System may not have Bangla font | **Embed font** directly in PDF (`pdfEmbedded=true`) |
| JasperReports doesn't know about Bangla font | Register font via **font extension factory** in `application.properties` |
| Characters render as boxes | Use proper **Noto Serif Bengali TTF** fonts designed for Bangla |
| Users see mojibake (garbage characters) | Combine all above: encoding + embedded font + proper TTF |

### The Complete Solution at a Glance

```
1. Place Bangla .ttf files → src/main/resources/fonts/
2. Create bangla-fonts.xml → Defines font with Identity-H encoding + embedding
3. Configure application.properties → Register the font with JasperReports
4. Use fontName="Bangla" in your .jrxml templates
5. Generate PDF → Bangla text renders correctly! ✅
```

## 🚀 Quick Start

### 1. Clone or Download the Project
```bash
git clone https://github.com/raseldc/spring-boot-jasper-bangla.git
cd spring-boot-jasper-bangla
```

### 2. Build the Project
Using Maven wrapper (Windows):
```powershell
mvnw.cmd clean package
```

Or using Maven (if installed):
```bash
mvn clean package
```

### 3. Run the Application

Using Maven wrapper:
```powershell
mvnw.cmd spring-boot:run
```

Or run the compiled JAR:
```powershell
java -jar target/SpringBootJasperBangla-0.0.1-SNAPSHOT.jar
```

**✅ Success!** The application will start on **http://localhost:8080**

### 4. Test the API

**Health Check:**
```bash
curl http://localhost:8080/ping
# Response: pong
```

**Generate Bangla Report (PDF):**
```bash
curl http://localhost:8080/bangla-report -o bangla_report.pdf
```

**Open Report in Browser:**
```
http://localhost:8080/open-bangla-report
```

## 📡 REST API Endpoints

### 1. Health Check
**GET** `/ping`
- Returns: `"pong"`
- Purpose: Verify the application is running

**Example:**
```bash
curl http://localhost:8080/ping
```

**Response:**
```
pong
```

---

### 2. Generate Bangla Report (PDF)
**GET** `/bangla-report`
- Returns: PDF file with Bangla text
- Content-Type: `application/pdf`
- Purpose: Generate a sample report with Bengali text

**Example:**
```bash
curl http://localhost:8080/bangla-report -o bangla_report.pdf
```

This will download a PDF file containing:
- "আমি বাংলাদেশকে ভালোবাসি" (I love Bangladesh)
- "বাংলা ভাষা বিশ্বের অন্যতম সুন্দর ভাষা" (Bangla is one of the world's most beautiful languages)
- "কর্মচারীর নাম: ক্ষ ত্র ক্ত" (Employee Name: [Bengali sample text])

---

### 3. Open Report in New Tab
**GET** `/open-bangla-report`
- Returns: HTML page that opens the PDF in a new browser tab
- Content-Type: `text/html`
- Purpose: User-friendly way to view the report

**Usage:**
1. Open http://localhost:8080/open-bangla-report in your browser
2. The PDF will attempt to open in a new tab (or click the fallback link if blocked)

---

## Configuration

### 🎯 application.properties - The Key to Bangla Support

Located in `src/main/resources/application.properties`:

```properties
# Server Configuration
spring.application.name=demo
server.port=8080

# ⭐ JasperReports Font Extension Configuration
# This is CRITICAL for Bangla font support

# 1. Register the font extension factory
net.sf.jasperreports.extension.registry.factory.fonts=net.sf.jasperreports.engine.fonts.SimpleFontExtensionsRegistryFactory

# 2. Load Bangla font definitions from bangla-fonts.xml
net.sf.jasperreports.extension.simple.font.families.bangla=fonts/bangla-fonts.xml

# 3. Ignore missing system fonts (won't fail if Bangla isn't installed on OS)
net.sf.jasperreports.awt.ignore.missing.font=true

# 4. Set default font to our Bangla font family
net.sf.jasperreports.default.font.name=Bangla
```

### 🔤 Bangla Font Configuration

Font definitions are stored in `src/main/resources/fonts/bangla-fonts.xml`:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<fontFamilies>
    <fontFamily name="Bangla">
        <normal>fonts/NotoSerifBengali-Regular.ttf</normal>
        <bold>fonts/NotoSerifBengali-Bold.ttf</bold>
        <pdfEncoding>Identity-H</pdfEncoding>    <!-- ⭐ Complex script encoding -->
        <pdfEmbedded>true</pdfEmbedded>          <!-- ⭐ Embed font in PDF -->
    </fontFamily>
</fontFamilies>
```

**Why Identity-H Encoding?**
- **Identity-H** is required for complex scripts like Bangla, Arabic, Thai, etc.
- Without it, Bangla characters won't render correctly
- It allows the PDF to map Unicode to glyph IDs in the embedded font

**Why pdfEmbedded=true?**
- Embeds the font directly in the PDF file
- Ensures Bangla text displays correctly on any system (no need for system-wide font installation)
- Slightly larger file size but much better portability

### 📝 Using Bangla in JasperReports Templates

In your `.jrxml` file, reference the Bangla font:

```xml
<textElement>
    <font fontName="Bangla" size="14" isBold="false"/>
</textElement>
<textFieldExpression><![CDATA["কর্মচারীর নাম: " + $F{name}]]></textFieldExpression>
```

**Included Fonts:**
- `NotoSerifBengali-Regular.ttf` - Regular Bangla font
- `NotoSerifBengali-Bold.ttf` - Bold Bangla font

Both are from the [Noto Fonts](https://fonts.google.com/noto) project (open-source, widely used)

## Dependencies

### Core
- `spring-boot-starter-web` - Spring Boot web starter
- `jasperreports` - JasperReports for PDF generation
- `openpdf` - PDF library

### Optional
- `jakarta.servlet.jsp.jstl-api` - JSTL support (if needed for dynamic templates)

See `pom.xml` for the complete dependency list.

## 🔧 Troubleshooting

### Issue: 404 Not Found on `/ping`
**Problem:** Getting 404 errors when accessing the endpoints
```
curl : HTTP Status 404 – Not Found
```

**Solution:**
1. Ensure the application is running: `mvnw.cmd spring-boot:run`
2. Check that the port is 8080 (see `application.properties`)
3. Verify the controller is being scanned: Check logs for "Mapped {GET [/ping]}"
4. Try: http://localhost:8080/ping (ensure exact URL)
5. Wait a few seconds for Spring Boot to fully initialize before making requests

**Debugging:**
```powershell
# Run with verbose logging
mvnw.cmd spring-boot:run -Dlogging.level.root=DEBUG
```

---

### Issue: PDF shows Bangla as boxes or mojibake (garbage characters)
**Problem:** Bangla text appears as empty boxes □□□ or garbled characters in the PDF

**Solution:**
1. Verify font files exist in `src/main/resources/fonts/`:
   - ✅ `NotoSerifBengali-Regular.ttf`
   - ✅ `NotoSerifBengali-Bold.ttf`
   - ✅ `bangla-fonts.xml`

2. Check that `bangla-fonts.xml` has correct encoding:
   ```xml
   <pdfEncoding>Identity-H</pdfEncoding>  <!-- MUST be Identity-H -->
   <pdfEmbedded>true</pdfEmbedded>        <!-- MUST be true -->
   ```

3. Verify `application.properties` has all required settings:
   ```properties
   net.sf.jasperreports.extension.registry.factory.fonts=net.sf.jasperreports.engine.fonts.SimpleFontExtensionsRegistryFactory
   net.sf.jasperreports.extension.simple.font.families.bangla=fonts/bangla-fonts.xml
   net.sf.jasperreports.default.font.name=Bangla
   ```

4. Verify `.jrxml` template uses correct font name:
   ```xml
   <font fontName="Bangla" size="14"/>  <!-- MUST match font family name -->
   ```

5. Rebuild and restart:
   ```powershell
   mvnw.cmd clean package
   mvnw.cmd spring-boot:run
   ```

6. Check application logs for font loading errors:
   ```
   Look for: "Bangla font loaded" or similar messages
   Look for errors: "Font not found", "Encoding not supported"
   ```

---

### Issue: Font file not found errors
**Problem:**
```
Exception: Font file not found: fonts/NotoSerifBengali-Regular.ttf
```

**Solution:**
1. Verify font files are in the correct directory:
   ```
   src/main/resources/fonts/NotoSerifBengali-Regular.ttf
   src/main/resources/fonts/NotoSerifBengali-Bold.ttf
   ```

2. Check that Maven includes resources in the build:
   ```powershell
   mvnw.cmd clean package
   ```

3. Verify files are copied to the target directory:
   ```
   target/classes/fonts/NotoSerifBengali-Regular.ttf
   ```

4. Use Maven's resource filtering if needed (update `pom.xml`):
   ```xml
   <build>
       <resources>
           <resource>
               <directory>src/main/resources</directory>
               <includes>
                   <include>**/*.ttf</include>
                   <include>**/*.xml</include>
               </includes>
           </resource>
       </resources>
   </build>
   ```

---

### Issue: Pop-up blocked when accessing `/open-bangla-report`
**Problem:** Browser blocks the pop-up window, no PDF appears

**Solution:**
- This is normal browser security behavior. Either:
  1. Click the fallback link on the page
  2. Allow pop-ups for localhost in browser settings
  3. Access `/bangla-report` directly instead (PDF opens in same tab)

---

### Issue: Connection refused - Application not running
**Problem:**
```
curl : Cannot connect to localhost:8080
```

**Solution:**
1. Make sure the application is running: `mvnw.cmd spring-boot:run`
2. Wait 10-15 seconds for Spring Boot to fully start
3. Check for port conflicts: `netstat -ano | findstr :8080` (Windows)
4. Look for startup errors in the console output
5. Try accessing the application logs file if available

---

### Issue: Slow PDF generation
**Problem:** First request takes 10+ seconds to generate PDF

**Solution:**
- This is normal! JasperReports compiles the JRXML template on first use
- Subsequent requests will be much faster (cached template)
- To pre-compile at startup, create a startup bean that calls `JasperCompileManager.compileReport()`

## Development

### Adding New Reports
1. Create a new `.jrxml` template file in `src/main/resources/reports/`
2. Add a new endpoint in `ReportController.java` similar to `generateBanglaReport()`
3. Rebuild and restart the application

### Modifying Fonts
1. Edit `src/main/resources/fonts/bangla-fonts.xml` to add/update font definitions
2. Place font files (`.ttf`) in `src/main/resources/fonts/`
3. Update `application.properties` if changing the extension path
4. Rebuild and restart

### Project Layout
```
SpringBootJasperBangla/
├── pom.xml                          # Maven dependencies and build config
├── mvnw                            # Maven wrapper (Linux/Mac)
├── mvnw.cmd                        # Maven wrapper (Windows)
│
├── src/main/
│   ├── java/com/example/demo/
│   │   ├── SpringBootJasperBangla.java      # @SpringBootApplication main class
│   │   └── controller/
│   │       └── ReportController.java        # @RestController with /ping, /bangla-report
│   │
│   └── resources/
│       ├── application.properties           # Spring Boot + JasperReports config
│       ├── jasperreports_extension.properties
│       │
│       ├── fonts/
│       │   ├── bangla-fonts.xml            # Font family definition for Bangla
│       │   ├── NotoSerifBengali-Regular.ttf
│       │   └── NotoSerifBengali-Bold.ttf
│       │
│       └── reports/
│           └── bangla_report.jrxml         # JasperReports template with Bangla
│
├── target/                          # Compiled classes and packaged JAR
└── README.md                       # This file
```

## Testing

Run tests using:
```powershell
mvnw.cmd test
```

## Build & Packaging

### Create Executable JAR
```powershell
mvnw.cmd clean package -DskipTests
```

Output: `target/SpringBootJasperBangla-0.0.1-SNAPSHOT.jar`

### Run JAR
```powershell
java -jar target/SpringBootJasperBangla-0.0.1-SNAPSHOT.jar
```

## Browser Compatibility

- **Chrome**: ✅ Supports PDF viewing inline and in new tabs
- **Firefox**: ✅ Supports PDF viewing inline and in new tabs
- **Edge**: ✅ Supports PDF viewing inline and in new tabs
- **Safari**: ✅ Supports PDF viewing inline and in new tabs

## Dependencies

### Core
- `spring-boot-starter-web` - Spring Boot web starter
- `jasperreports` - JasperReports for PDF generation
- `openpdf` - PDF library

### Optional
- `jakarta.servlet.jsp.jstl-api` - JSTL support (if needed for dynamic templates)

See `pom.xml` for the complete dependency list.

## Additional Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [JasperReports Documentation](https://community.jaspersoft.com/documentation)
- [Noto Fonts Project](https://fonts.google.com/noto)
- [Maven Guide](https://maven.apache.org/)

## Support

For issues or questions:
1. Check the Troubleshooting section above
2. Review application logs for error messages
3. Verify all font files and configuration files are in place
4. Ensure Java 21+ is installed: `java -version`

## License

This project is provided as-is for educational and demonstration purposes.

---

**Last Updated:** January 5, 2026  
**Version:** 0.0.1-SNAPSHOT  
**Author:** Spring Boot Community Contributors

## Support

For issues or questions:
1. Check the Troubleshooting section above
2. Review application logs for error messages
3. Verify all font files and configuration files are in place
4. Ensure Java 21+ is installed: `java -version`

---

**Last Updated:** January 5, 2026  
**Version:** 0.0.1-SNAPSHOT

