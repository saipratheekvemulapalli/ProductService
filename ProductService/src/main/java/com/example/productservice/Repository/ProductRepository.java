package com.example.productservice.Repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.productservice.Entity.Product;


public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findByIdAndDeletedFalse(Long id);

    Page<Product> findAllByDeletedFalse(Pageable pageable);

    boolean existsByNameAndCategoryAndDeletedFalse(String name, String category);
    
    Page<Product> findAllByDeletedFalseAndCategoryIgnoreCase(
            Pageable pageable, String category);

}

