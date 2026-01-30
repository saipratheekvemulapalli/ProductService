package com.example.productservice.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.productservice.DTO.ProductPatchDto;
import com.example.productservice.DTO.ProductRequestDto;
import com.example.productservice.DTO.ProductResponseDto;
import com.example.productservice.Entity.Product;
import com.example.productservice.Exception.ResourceNotFoundException;
import com.example.productservice.Mapper.ProductMapper;
import com.example.productservice.Repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductServiceImpl implements ProductService  {
	
	@Autowired
    private  ProductRepository repository;

    @Override
    public ProductResponseDto create(final ProductRequestDto dto) {
        if (repository.existsByNameAndCategoryAndDeletedFalse(dto.name(), dto.category())) {
            throw new IllegalArgumentException("Duplicate product");
        }

        Product product = ProductMapper.toEntity(dto);
        return ProductMapper.toDto(repository.save(product));
    }

    @Override
    public ProductResponseDto getById(final Long id) {
        Product product = repository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        return ProductMapper.toDto(product);
    }

    @Override
    public Page<ProductResponseDto> getAll(Pageable pageable, String category) {

        Page<Product> page;

        if (category != null) {
            page = repository.findAllByDeletedFalseAndCategoryIgnoreCase(pageable, category);
        } else {
            page = repository.findAllByDeletedFalse(pageable);
        }

        return page.map(ProductMapper::toDto);
    }


    @Override
    public ProductResponseDto update(final Long id, final ProductRequestDto dto) {
        Product product = repository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        ProductMapper.update(product, dto);
        return ProductMapper.toDto(product);
    }

    @Override
    public ProductResponseDto patch(final Long id, final ProductPatchDto dto) {
        Product product = repository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        ProductMapper.patch(product, dto);
        return ProductMapper.toDto(product);
    }

    @Override
    public void delete(final Long id) {
        Product product = repository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        product.setDeleted(true);
    }
}
