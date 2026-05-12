package com.hafsa.ecommerce_api;

import com.hafsa.ecommerce_api.dto.ProductRequest;
import com.hafsa.ecommerce_api.dto.ProductResponse;
import com.hafsa.ecommerce_api.model.Category;
import com.hafsa.ecommerce_api.model.Product;
import com.hafsa.ecommerce_api.repository.CategoryRepository;
import com.hafsa.ecommerce_api.repository.ProductRepository;
import com.hafsa.ecommerce_api.service.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void getAll_shouldReturnListOfProducts() {
        Category category = Category.builder().id(1L).name("Électronique").build();
        Product product = Product.builder()
                .id(1L).name("iPhone 15")
                .description("Smartphone")
                .price(new BigDecimal("9999.99"))
                .stock(50)
                .category(category)
                .build();

        when(productRepository.findAll()).thenReturn(List.of(product));

        List<ProductResponse> result = productService.getAll();

        assertEquals(1, result.size());
        assertEquals("iPhone 15", result.get(0).getName());
        verify(productRepository, times(1)).findAll();
    }

    @Test
    void getById_shouldReturnProduct_whenExists() {
        Category category = Category.builder().id(1L).name("Électronique").build();
        Product product = Product.builder()
                .id(1L).name("iPhone 15")
                .price(new BigDecimal("9999.99"))
                .stock(50)
                .category(category)
                .build();

        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        ProductResponse result = productService.getById(1L);

        assertEquals("iPhone 15", result.getName());
        assertEquals(new BigDecimal("9999.99"), result.getPrice());
    }

    @Test
    void getById_shouldThrowException_whenNotFound() {
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> productService.getById(99L));

        assertEquals("Product not found", ex.getMessage());
    }

    @Test
    void create_shouldSaveAndReturnProduct() {
        Category category = Category.builder().id(1L).name("Électronique").build();
        ProductRequest request = new ProductRequest();
        request.setName("Samsung S24");
        request.setDescription("Smartphone Samsung");
        request.setPrice(new BigDecimal("8999.99"));
        request.setStock(30);
        request.setCategoryId(1L);

        Product saved = Product.builder()
                .id(2L).name("Samsung S24")
                .description("Smartphone Samsung")
                .price(new BigDecimal("8999.99"))
                .stock(30)
                .category(category)
                .build();

        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
        when(productRepository.save(any(Product.class))).thenReturn(saved);

        ProductResponse result = productService.create(request);

        assertEquals("Samsung S24", result.getName());
        assertEquals(new BigDecimal("8999.99"), result.getPrice());
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    void delete_shouldCallRepository() {
        doNothing().when(productRepository).deleteById(1L);

        productService.delete(1L);

        verify(productRepository, times(1)).deleteById(1L);
    }
}