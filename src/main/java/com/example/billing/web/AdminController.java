package com.example.billing.web;

import com.example.billing.dao.InvoiceDao;
import com.example.billing.dao.UserDao;
import com.example.billing.model.Invoice;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final UserDao users;
    private final InvoiceDao invoices;

    public AdminController(UserDao users, InvoiceDao invoices) {
        this.users = users;
        this.invoices = invoices;
    }

    @GetMapping("/users")
    public List<Map<String, Object>> users() {
        return users.listUsers();
    }

    @GetMapping("/reports/export")
    public ResponseEntity<String> exportLedger() {
        StringBuilder csv = new StringBuilder("id,supplier,amount,status,created_by,issued_on\n");
        for (Invoice i : invoices.findAll()) {
            csv.append(i.id()).append(',').append(i.supplier()).append(',').append(i.amount()).append(',')
                .append(i.status()).append(',').append(i.createdBy()).append(',').append(i.issuedOn()).append('\n');
        }
        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=ledger.csv")
            .contentType(MediaType.parseMediaType("text/csv"))
            .body(csv.toString());
    }
}
