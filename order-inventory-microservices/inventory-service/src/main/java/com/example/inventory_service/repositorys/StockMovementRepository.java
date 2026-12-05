package com.example.inventory_service.repositorys;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.Repository;

import com.example.inventory_service.entitys.MovementReason;
import com.example.inventory_service.entitys.StockMovement;

public interface StockMovementRepository extends Repository<StockMovement, Long> {

    // ---------- insert ----------
    StockMovement save(StockMovement movement);

    List<StockMovement> saveAll(Iterable<StockMovement> movements);

    // ---------- read ----------
    // stock history screen, newest first
    Page<StockMovement> findByProductIdOrderByCreatedAtDesc(Long productId, Pageable pageable);

    // everything one order caused, oldest first
    List<StockMovement> findByReferenceIdOrderByCreatedAtAsc(Long orderId);

    // reports and audits (both ends of the range are included)
    Page<StockMovement> findByProductIdAndCreatedAtBetweenOrderByCreatedAtDesc(
            Long productId,
            LocalDateTime from,
            LocalDateTime to,
            Pageable pageable);

    // filter by why the stock changed
    Page<StockMovement> findByReasonOrderByCreatedAtDesc(MovementReason reason, Pageable pageable);
}