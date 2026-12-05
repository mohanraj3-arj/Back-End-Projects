package com.example.inventory_service.entitys;

import java.time.LocalDateTime;

import org.hibernate.annotations.Check;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@AllArgsConstructor 
@NoArgsConstructor 
@Getter 
@Setter 
@Check (constraints = "quantity > 0")
public class StockReservation extends BaseE {

    @Setter (AccessLevel.NONE)
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "id")
    private Long id;

    @Column (name = "orderid", nullable = false)
    private Long orderid;

    @ManyToOne (fetch = FetchType.LAZY, optional = false)
    @JoinColumn (name = "product_id", nullable = false, foreignKey = @ForeignKey (name="fk_reservation_product"))
    private Product product;

    @Column (name = "quantity", nullable = false)
    private Integer quantity;

    @Enumerated (EnumType.STRING)
    @Column (name = "status", nullable = false, length = 20)
    private ReservationStatus status = ReservationStatus.RESERVED;

    @Column (name = "expires_At", nullable = false)
    private LocalDateTime expiresAt;

    

}
