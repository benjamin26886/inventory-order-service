-- Initial warehouse product catalog seed data for local development and testing.
-- Note: Using ON CONFLICT / MERGE-safe or clean startup inserts with H2/PostgreSQL.
INSERT INTO products (sku, name, category, price, stock_quantity, reorder_threshold, version, created_at, updated_at)
VALUES ('SKU-KB-001', 'Mechanical Keyboard (Tactile Brown)', 'Peripherals', 129.99, 45, 10, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO products (sku, name, category, price, stock_quantity, reorder_threshold, version, created_at, updated_at)
VALUES ('SKU-MON-002', '27-inch 4K IPS Monitor', 'Displays', 389.50, 18, 5, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO products (sku, name, category, price, stock_quantity, reorder_threshold, version, created_at, updated_at)
VALUES ('SKU-DOC-003', 'USB-C Dual 4K Docking Station', 'Accessories', 179.00, 8, 10, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO products (sku, name, category, price, stock_quantity, reorder_threshold, version, created_at, updated_at)
VALUES ('SKU-CHR-004', 'Ergonomic Mesh Office Chair', 'Furniture', 299.99, 12, 4, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO products (sku, name, category, price, stock_quantity, reorder_threshold, version, created_at, updated_at)
VALUES ('SKU-SSD-005', '1TB NVMe PCIe 4.0 Internal SSD', 'Storage', 94.95, 4, 8, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
