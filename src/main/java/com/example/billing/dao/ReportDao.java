package com.example.billing.dao;

import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ReportDao {

    private final JdbcTemplate jdbc;

    public ReportDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Map<String, Object>> invoicesSorted(String sortBy) {
        return jdbc.queryForList("SELECT id, supplier, amount, status, issued_on FROM invoices ORDER BY " + sortBy);
    }

    public List<Map<String, Object>> yearlySummary(int year) {
        return jdbc.queryForList(
            "SELECT status, COUNT(*) AS invoices, SUM(amount) AS total FROM invoices "
                + "WHERE YEAR(issued_on) = ? GROUP BY status", year);
    }
}
