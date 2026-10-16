package com.example.billing.web;

import com.example.billing.service.SettingsImportService;
import java.util.Map;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/settings")
public class SettingsController {

    private final SettingsImportService importer;

    public SettingsController(SettingsImportService importer) {
        this.importer = importer;
    }

    @PostMapping(value = "/import", consumes = {MediaType.APPLICATION_XML_VALUE, MediaType.TEXT_XML_VALUE})
    public Map<String, String> importSettings(@RequestBody String xml) throws Exception {
        return importer.parse(xml);
    }
}
