package com.nicholas.inventory.repository;

import com.nicholas.inventory.model.CustomerOrder;
import com.nicholas.inventory.model.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA repository for CustomerOrder persistence and analytical queries.
 */
@Repository
public interface CustomerOrderRepository extends JpaRepository<CustomerOrder, Long> {

    Optional<CustomerOrder> findByOrderNumber(String orderNumber);

    List<CustomerOrder> findByStatus(OrderStatus status);

    /**
     * Calculates total revenue across all COMPLETED orders directly in the database.
     * COALESCE(..., 0) ensures we get BigDecimal.ZERO instead of null when no orders exist yet.
     */
    @Query("SELECT COALESCE(SUM(o.totalAmount), 0) FROM CustomerOrder o WHERE o.status = 'COMPLETED'")
    BigDecimal calculateTotalCompletedRevenue();
}
