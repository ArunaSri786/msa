package com.inventory.product.service;
import com.inventory.product.entity.Product;
import com.inventory.product.repository.ProductRepository;
import com.inventory.product.request.ProductRequest;
import com.inventory.product.response.ProductResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository repository;

    public ProductResponse create(ProductRequest request) {
        if (repository.existsBySku(request.sku())) {
            throw new IllegalArgumentException("SKU already exists: " + request.sku());
        }
        Product product = new Product();
        product.setName(request.name());
        product.setSku(request.sku());
        product.setDescription(request.description());
        product.setPrice(request.price());
        Product saved=repository.saveAndFlush(product);
        return new ProductResponse(saved.getName(),saved.getDescription(),saved.getPrice());
    }

    public List<ProductResponse> getAll() {
        List<Product> products = repository.findAll();
        return products.stream()
                .map(p -> new ProductResponse(
                        p.getName(),
                        p.getDescription(),
                        p.getPrice()
                )).toList();
        //return new ProductResponse(prod.getName(),prod.getDescription(),prod.getPrice());;
    }

    public Product getById(String id) {
        return repository.findBySku(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }
}
