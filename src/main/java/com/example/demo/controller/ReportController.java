package com.example.demo.controller;


import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

@RestController
public class ReportController {
    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }
    @GetMapping("/bangla-report")
    public ResponseEntity<byte[]> generateBanglaReport() throws Exception {

        // Load JRXML
        InputStream reportStream = new ClassPathResource("reports/bangla_report.jrxml").getInputStream();
        JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);

        // Sample data
        List<Map<String, Object>> data = List.of(
                Map.of("name", "আমি বাংলাদেশকে ভালোবাসি"),
                Map.of("name", "বাংলা ভাষা বিশ্বের অন্যতম সুন্দর ভাষা"),
                Map.of("name", "কর্মচারীর নাম: ক্ষ ত্র ক্ত")
        );

        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(data);

        // Fill report
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, null, dataSource);

        // Export PDF
        byte[] pdf = JasperExportManager.exportReportToPdf(jasperPrint);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.set(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=bangla_report.pdf");

        return ResponseEntity.ok().headers(headers).body(pdf);
    }

    // New endpoint: returns a tiny HTML page that opens /bangla-report in a new browser tab.
    @GetMapping("/open-bangla-report")
    public ResponseEntity<String> openBanglaReport() {
        String html = "<!doctype html>\n"
                + "<html><head><meta charset=\"utf-8\"><title>Open Bangla Report</title></head>\n"
                + "<body>\n"
                + "<p>If a new tab/window didn't open automatically, <a id=\"lnk\" href=\"/bangla-report\" target=\"_blank\">click here to open the report</a>.</p>\n"
                + "<script>\n"
                + "  try {\n"
                + "    // Try to open in a new tab; browsers may block pop-ups unless triggered by user gesture.\n"
                + "    window.open('/bangla-report', '_blank');\n"
                + "  } catch(e) { console.error(e); }\n"
                + "</script>\n"
                + "</body></html>";

        return ResponseEntity.ok().contentType(MediaType.TEXT_HTML).body(html);
    }
}
