package com.example.billing.dao;

import com.example.billing.model.Invoice;
import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class InvoiceDao {

    private static final RowMapper<Invoice> MAPPER = (rs, i) -> new Invoice(
        rs.getLong("id"), rs.getString("supplier"), rs.getBigDecimal("amount"),
        rs.getString("status"), rs.getLong("created_by"), rs.getString("issued_on"));

    private final JdbcTemplate jdbc;

    public InvoiceDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Optional<Invoice> findById(long id) {
        return jdbc.query("SELECT * FROM invoices WHERE id = ?", MAPPER, id).stream().findFirst();
    }

    public List<Invoice> findByCreator(long userId) {
        return jdbc.query("SELECT * FROM invoices WHERE created_by = ? ORDER BY issued_on DESC", MAPPER, userId);
    }

    public List<Invoice> searchBySupplier(String term) {
        return jdbc.query("SELECT * FROM invoices WHERE LOWER(supplier) LIKE ?", MAPPER,
            "%" + term.toLowerCase() + "%");
    }

    public List<Invoice> findAll() {
        return jdbc.query("SELECT * FROM invoices ORDER BY id", MAPPER);
    }

    public void updateStatus(long id, String status) {
        jdbc.update("UPDATE invoices SET status = ? WHERE id = ?", status, id);
    }
}
