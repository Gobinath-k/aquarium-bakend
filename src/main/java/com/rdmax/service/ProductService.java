package com.rdmax.service;

import com.rdmax.entity.Category;
import com.rdmax.entity.Product;
import com.rdmax.repository.CategoryRepository;
import com.rdmax.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public List<Product> getProductsByCategory(String categorySlug) {
        return productRepository.findByCategory_Slug(categorySlug);
    }

    public List<Product> getSaleProducts() {
        return productRepository.findByIsSaleTrue();
    }

    public List<Product> getNewProducts() {
        return productRepository.findByIsNewTrue();
    }

    public List<Product> searchProducts(String keyword) {
        return productRepository.searchByName(keyword);
    }

    public List<Product> getProductsByPriceRange(BigDecimal min, BigDecimal max) {
        return productRepository.findByPriceRange(min, max);
    }

    public List<Product> filterProducts(String categorySlug, BigDecimal minPrice, BigDecimal maxPrice) {
        if (categorySlug != null && !categorySlug.isBlank() && minPrice != null && maxPrice != null) {
            return productRepository.findByCategoryAndPriceRange(categorySlug, minPrice, maxPrice);
        } else if (categorySlug != null && !categorySlug.isBlank()) {
            return productRepository.findByCategory_Slug(categorySlug);
        } else if (minPrice != null && maxPrice != null) {
            return productRepository.findByPriceRange(minPrice, maxPrice);
        }
        return productRepository.findAll();
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Optional<Category> getCategoryBySlug(String slug) {
        return categoryRepository.findBySlug(slug);
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product productDetails) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setName(productDetails.getName());
        product.setDescription(productDetails.getDescription());
        product.setPrice(productDetails.getPrice());
        product.setOriginalPrice(productDetails.getOriginalPrice());
        product.setEmoji(productDetails.getEmoji());
        product.setSubType(productDetails.getSubType());
        product.setStockQty(productDetails.getStockQty());
        product.setIsSale(productDetails.getIsSale());
        product.setIsNew(productDetails.getIsNew());
        product.setIsEnquiryOnly(productDetails.getIsEnquiryOnly());
        
        if (productDetails.getCategory() != null) {
            Category category = categoryRepository.findById(productDetails.getCategory().getId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            product.setCategory(category);
        }

        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        productRepository.delete(product);
    }
}
