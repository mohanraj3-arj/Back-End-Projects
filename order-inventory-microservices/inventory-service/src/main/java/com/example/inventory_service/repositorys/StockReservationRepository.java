package com.example.inventory_service.repositorys;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import com.example.inventory_service.entitys.StockReservation;

import com.example.inventory_service.entitys.ReservationStatus;

@Repository 
public interface StockReservationRepository extends JpaRepository<StockReservation, Long>{

    List<StockReservation> findByOrderId(Long id);

    List<StockReservation> findByOrderIdAndStatus(Long orderId, ReservationStatus status);

    boolean existsByOrderId(Long orderId);

    Optional<StockReservation> findByOrderIdAndProductId(Long orderId, Long productId);

List<StockReservation> findByStatusAndExpiresAtBeforeOrderByExpiresAtAsc(
        ReservationStatus status,
        LocalDateTime time,
        Pageable pageable
);

Page<StockReservation> findByProductIdAndStatus(Long productId, ReservationStatus status, Pageable pageable);

@Query("""
    SELECT COALESCE(SUM(sr.quantity), 0)
    FROM StockReservation sr
    WHERE sr.product.id = :productId
    AND sr.status = :status
    """)
Long sumQuantityByProductAndStatus(
        @Param("productId") Long productId,
        @Param("status") ReservationStatus status
);

Long countByStatus(ReservationStatus status);
}
