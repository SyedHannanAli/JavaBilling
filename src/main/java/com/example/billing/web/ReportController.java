package com.example.billing.web;

import com.example.billing.dao.ReportDao;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reports")
public class ReportController {

    private final ReportDao reports;

    public ReportController(ReportDao reports) {
        this.reports = reports;
    }

    @GetMapping("/invoices")
    public List<Map<String, Object>> invoices(@RequestParam(defaultValue = "issued_on") String sort) {
        return reports.invoicesSorted(sort);
    }

    @GetMapping("/summary")
    public List<Map<String, Object>> summary(@RequestParam int year) {
        return reports.yearlySummary(year);
    }
}
