INSERT INTO app_users (id, username, password_md5, role) VALUES
 (1, 'finance.admin', '0d107d09f5bbe40cade3de5c71e9e9b7', 'ADMIN'),
 (2, 'approver', '0d107d09f5bbe40cade3de5c71e9e9b7', 'APPROVER'),
 (3, 'clerk.amal', '0d107d09f5bbe40cade3de5c71e9e9b7', 'CLERK'),
 (4, 'clerk.omar', '0d107d09f5bbe40cade3de5c71e9e9b7', 'CLERK');

INSERT INTO invoices (id, supplier, amount, status, created_by, issued_on) VALUES
 (500, 'Example Supplies Co', 12500.00, 'PENDING', 3, '2026-09-01'),
 (501, 'Example Logistics', 3200.00, 'PENDING', 4, '2026-09-12'),
 (502, 'Example Office', 780.00, 'APPROVED', 4, '2025-11-20');
