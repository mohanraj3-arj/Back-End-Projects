
package com.example.inventory_service.repositorys;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.inventory_service.entitys.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    boolean existsBySku(String sku);

    boolean existsBySkuAndIdNot(String sku, Long id);

    Page<Product> findByCategory(String category, Pageable pageable);

    Page<Product> findByActiveTrue(Pageable pageable);

   

     @Query("SELECT DISTINCT p.category FROM Product p ORDER BY p.category")
    List<String> findDistinctCategories();
    

    List<Product> findByIdIn(Collection <Long> ids);


 @Query(
        value = """
            SELECT p FROM Product p
            WHERE (:name     IS NULL OR p.name LIKE CONCAT('%', :name, '%'))
              AND (:category IS NULL OR p.category = :category)
              AND (:active   IS NULL OR p.active = :active)
              AND (:minPrice IS NULL OR p.price >= :minPrice)
              AND (:maxPrice IS NULL OR p.price <= :maxPrice)
            """,
        countQuery = """
            SELECT COUNT(p) FROM Product p
            WHERE (:name     IS NULL OR p.name LIKE CONCAT('%', :name, '%'))
              AND (:category IS NULL OR p.category = :category)
              AND (:active   IS NULL OR p.active = :active)
              AND (:minPrice IS NULL OR p.price >= :minPrice)
              AND (:maxPrice IS NULL OR p.price <= :maxPrice)
            """)
    Page<Product> search(@Param("name") String name,
                         @Param("category") String category,
                         @Param("active") Boolean active,
                         @Param("minPrice") BigDecimal minPrice,
                         @Param("maxPrice") BigDecimal maxPrice,
                         Pageable pageable);

}