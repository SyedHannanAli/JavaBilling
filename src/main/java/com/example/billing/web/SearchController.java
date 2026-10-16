package com.example.billing.web;

import com.example.billing.dao.InvoiceDao;
import com.example.billing.model.Invoice;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.HtmlUtils;

@RestController
public class SearchController {

    private final InvoiceDao invoices;

    public SearchController(InvoiceDao invoices) {
        this.invoices = invoices;
    }

    @GetMapping(value = "/search", produces = MediaType.TEXT_HTML_VALUE)
    public String search(@RequestParam("q") String query) {
        StringBuilder html = new StringBuilder("<html><body><h2>Results for ")
            .append(query)
            .append("</h2><ul>");
        for (Invoice invoice : invoices.searchBySupplier(query)) {
            html.append("<li>#").append(invoice.id()).append(" ")
                .append(HtmlUtils.htmlEscape(invoice.supplier())).append("</li>");
        }
        return html.append("</ul></body></html>").toString();
    }
}
