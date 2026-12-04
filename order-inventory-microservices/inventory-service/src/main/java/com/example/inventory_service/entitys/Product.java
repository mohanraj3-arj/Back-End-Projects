package com.example.inventory_service.entitys;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Getter 
@Setter
@NoArgsConstructor 
@AllArgsConstructor 

@Table(
        name = "product",
        uniqueConstraints = @UniqueConstraint(name = "uk_product_sku", columnNames = "sku"),
        indexes = @Index(name = "idx_product_category", columnList = "category")
)

   

public class Product extends BaseE{

    @Setter(AccessLevel.NONE)
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

     @Column(name = "sku", nullable = false, length = 50)
    private String sku;

    @Column(name = "product_name", nullable = false, length = 150)
    private String name;

    @Column (name = "description", length = 500)
    private String descriptin;

    @Column(name = "catagory", nullable = false, length = 60)
    private String catagory;

    @Column (name = "price", nullable = false,precision = 10, scale = 2)
    private BigDecimal price;

    @Column (name = "low_stock_thershould", nullable = false)
    private Integer lowstockthershould;

    @Column (name = "active", nullable = false)
    private boolean active = true;

    // ***** Relationships ****** */

    @Setter(AccessLevel.NONE)
    @OneToOne(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Stock stock;

    @Setter(AccessLevel.NONE)
@ManyToMany(mappedBy = "product", fetch = FetchType.LAZY)
    private List<StockReservation> reservation = new ArrayList<>();

    @Setter(AccessLevel.NONE)
    @ManyToMany(mappedBy="product", fetch=FetchType.LAZY)
    private List<StockMovement> movement = new ArrayList<>();

    public void attachStock(Stock newStock) {
        this.stock = newStock;
        newStock.setProduct(this);
    }

}
