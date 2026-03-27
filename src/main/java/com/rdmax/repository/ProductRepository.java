package com.rdmax.repository;

import com.rdmax.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Find all products by category slug
    List<Product> findByCategory_Slug(String categorySlug);

    // Find by category ID
    List<Product> findByCategory_Id(Long categoryId);

    // Find by sub type
    List<Product> findBySubType(String subType);

    // Find all on-sale products
    List<Product> findByIsSaleTrue();

    // Find all new products
    List<Product> findByIsNewTrue();

    // Search by name (case-insensitive)
    @Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Product> searchByName(@Param("keyword") String keyword);

    // Filter by price range
    @Query("SELECT p FROM Product p WHERE p.price BETWEEN :minPrice AND :maxPrice")
    List<Product> findByPriceRange(@Param("minPrice") BigDecimal minPrice,
                                   @Param("maxPrice") BigDecimal maxPrice);

    // Filter by category and price range
    @Query("SELECT p FROM Product p WHERE p.category.slug = :slug AND p.price BETWEEN :minPrice AND :maxPrice")
    List<Product> findByCategoryAndPriceRange(@Param("slug") String slug,
                                              @Param("minPrice") BigDecimal minPrice,
                                              @Param("maxPrice") BigDecimal maxPrice);
}
