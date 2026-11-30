package com.example.inventory_service.entitys;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;

import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Version;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Getter 
@Setter 
@Table(name = "stock", uniqueConstraints = @UniqueConstraint(name="uk_stock_product", columnNames = "product_id"))
@AllArgsConstructor 
@NoArgsConstructor 
public class Stock extends BaseE {
    @Id 
    @Setter (AccessLevel.NONE)
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "id")
    private Long id;


  @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn (name = "product_id", nullable = false, foreignKey = @ForeignKey (name = "fk_stock_product"))
    private Product product;

    @Column (name = "total_quantity", nullable = false)
    private Integer totalQuantity = 0;

    @Column (name = "reserved_quantity", nullable = false)
    private Integer reservedQuantitiy = 0;

    @Setter (AccessLevel.NONE)
    @Column (name = "version")
    @Version 
    private Long version;

    public int availableQuantity(){
        return totalQuantity - reservedQuantitiy;
    }

}
