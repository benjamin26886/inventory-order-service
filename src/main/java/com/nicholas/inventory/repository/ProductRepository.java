package com.nicholas.inventory.repository;

import com.nicholas.inventory.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA repository for Product catalog and stock queries.
 * Combines derived query methods with a custom JPQL @Query comparing two columns
 * on the same entity (stockQuantity <= reorderThreshold) for low-stock alerts.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    List<Product> findByCategoryIgnoreCase(String category);

    /**
     * Finds all products whose current stock has dropped to or below their configured reorder threshold.
     * Written in JPQL against the Product entity properties rather than raw SQL table column names.
     */
    @Query("SELECT p FROM Product p WHERE p.stockQuantity <= p.reorderThreshold")
    List<Product> findLowStockProducts();
}
