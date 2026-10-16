package com.example.billing.web;

import com.example.billing.model.Invoice;
import com.example.billing.model.SessionUser;
import com.example.billing.service.InvoiceService;
import com.example.billing.service.NumberingService;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;

@RestController
@RequestMapping("/invoices")
public class InvoiceController {

    private final InvoiceService invoices;
    private final NumberingService numbering;

    public InvoiceController(InvoiceService invoices, NumberingService numbering) {
        this.invoices = invoices;
        this.numbering = numbering;
    }

    @GetMapping("/mine")
    public List<Invoice> mine(@SessionAttribute(SessionUser.KEY) SessionUser user) {
        return invoices.mine(user);
    }

    @GetMapping("/{id}")
    public Invoice get(@PathVariable long id) {
        return invoices.get(id);
    }

    @PostMapping("/{id}/approve")
    public Invoice approve(@PathVariable long id, @SessionAttribute(SessionUser.KEY) SessionUser user) {
        return invoices.approve(id, user);
    }

    @GetMapping("/number-preview")
    public Map<String, String> numberPreview(@RequestParam String pattern,
                                             @RequestParam(defaultValue = "Example Supplies Co") String supplier) {
        return Map.of("preview", numbering.preview(pattern, supplier));
    }
}
