package com.example.inventory_service.repositorys;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
//import org.hibernate.query.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import com.example.inventory_service.entitys.Stock;

@Repository 
public interface StockRepository extends JpaRepository<Stock, Long>{

    Optional<Stock> findByProductId(Long productId);

    List<Stock> findByProductIdIn(List<Long> productIds);

    boolean existsByProductId(Long productId);

   @Query("""
        SELECT s FROM Stock s
        JOIN s.product p
        WHERE (s.totalQuantity - s.reservedQuantity) <= p.lowStockThreshold
          AND p.active = true
        """)
Page<Stock> findLowStock(Pageable pageable);

  @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
            UPDATE Stock s
               SET s.reservedQuantity = s.reservedQuantity + :quantity,
                   s.version = s.version + 1,
                   s.updatedAt = :now
             WHERE s.product.id = :productId
               AND (s.totalQuantity - s.reservedQuantity) >= :quantity
            """)
    int reserve(@Param("productId") Long productId,
                @Param("quantity") int quantity,
                @Param("now") LocalDateTime now);

    // RELEASE: give held stock back. 0 rows = data is inconsistent, treat as an error.
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
            UPDATE Stock s
               SET s.reservedQuantity = s.reservedQuantity - :quantity,
                   s.version = s.version + 1,
                   s.updatedAt = :now
             WHERE s.product.id = :productId
               AND s.reservedQuantity >= :quantity
            """)
    int release(@Param("productId") Long productId,
                @Param("quantity") int quantity,
                @Param("now") LocalDateTime now);

    // CONFIRM: permanently deduct after payment (reduces BOTH total and reserved).
    // 0 rows = data is inconsistent, treat as an error.
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
            UPDATE Stock s
               SET s.totalQuantity = s.totalQuantity - :quantity,
                   s.reservedQuantity = s.reservedQuantity - :quantity,
                   s.version = s.version + 1,
                   s.updatedAt = :now
             WHERE s.product.id = :productId
               AND s.reservedQuantity >= :quantity
               AND s.totalQuantity >= :quantity
            """)
    int confirm(@Param("productId") Long productId,
                @Param("quantity") int quantity,
                @Param("now") LocalDateTime now);

    // ADJUST (admin): add (+) or remove (-) stock. The new total may never fall below what is reserved.
    // 0 rows = the change would make the total smaller than the reserved quantity.
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
            UPDATE Stock s
               SET s.totalQuantity = s.totalQuantity + :change,
                   s.version = s.version + 1,
                   s.updatedAt = :now
             WHERE s.product.id = :productId
               AND (s.totalQuantity + :change) >= s.reservedQuantity
            """)
    int adjustTotal(@Param("productId") Long productId,
                    @Param("change") int change,
                    @Param("now") LocalDateTime now);
}



