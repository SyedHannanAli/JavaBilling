package com.example.billing.service;

import com.example.billing.dao.InvoiceDao;
import com.example.billing.model.Invoice;
import com.example.billing.model.SessionUser;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class InvoiceService {

    private final InvoiceDao invoices;

    public InvoiceService(InvoiceDao invoices) {
        this.invoices = invoices;
    }

    public Invoice get(long id) {
        return invoices.findById(id).orElseThrow(NotFoundException::new);
    }

    public List<Invoice> mine(SessionUser user) {
        return invoices.findByCreator(user.id());
    }

    public Invoice approve(long id, SessionUser user) {
        Invoice invoice = get(id);
        boolean approver = "APPROVER".equals(user.role());
        boolean submitter = invoice.createdBy() == user.id();
        if (!approver && !submitter) {
            throw new AccessDeniedException();
        }
        invoices.updateStatus(id, "APPROVED");
        return get(id);
    }
}
