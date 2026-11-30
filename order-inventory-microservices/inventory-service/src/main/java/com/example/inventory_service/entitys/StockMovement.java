package com.example.inventory_service.entitys;

import java.time.LocalDateTime;


import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity 
@EntityListeners (AuditingEntityListener.class)
@Table (name = "stock_movement",
    indexes = @Index (name="idx_movement_product", columnList = "product_id")
)
@AllArgsConstructor 
@NoArgsConstructor 
@Getter 
public class StockMovement{

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "id")
    private Long id;

    @ManyToOne (fetch = FetchType.LAZY,optional = false)
    @JoinColumn (name = "product_id", nullable = false, updatable = false, foreignKey = @ForeignKey (name="fk_movement_product"))
    private Product product;


    @Column (name = "reference_id", updatable  = false)
    private Long referenceId;

    @Column (name = "change_quantity", nullable = false, updatable = false)
    private Integer changeQuantity;

    @Column (name = "balance_after", nullable = false, updatable = false)
    private Integer balanceAfter;

    @Enumerated (EnumType.STRING)
    @Column (name = "reason", nullable = false, updatable = false, length = 20)
    private MovementReason reason;


    @CreatedDate 
    @Column (name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;




}
