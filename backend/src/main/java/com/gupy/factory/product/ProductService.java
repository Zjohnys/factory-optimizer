package com.gupy.factory.product;

import com.gupy.factory.product.dto.ProductCompositionRequest;
import com.gupy.factory.product.dto.ProductCompositionResponse;
import com.gupy.factory.product.dto.ProductRequest;
import com.gupy.factory.product.dto.ProductResponse;
import com.gupy.factory.rawmaterial.RawMaterial;
import com.gupy.factory.rawmaterial.RawMaterialRepository;
import com.gupy.factory.shared.NotFoundException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final RawMaterialRepository rawMaterialRepository;

    public ProductService(ProductRepository productRepository, RawMaterialRepository rawMaterialRepository) {
        this.productRepository = productRepository;
        this.rawMaterialRepository = rawMaterialRepository;
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> findAll() {
        return productRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional
    public ProductResponse create(ProductRequest request) {
        productRepository.findByCode(request.code()).ifPresent(existing -> {
            throw new IllegalArgumentException("Product code already exists: " + request.code());
        });

        Product product = new Product();
        apply(product, request);
        return toResponse(productRepository.save(product));
    }

    @Transactional
    public ProductResponse update(Long id, ProductRequest request) {
        Product product = productRepository.findWithCompositionById(id)
            .orElseThrow(() -> new NotFoundException("Product not found: " + id));

        productRepository.findByCode(request.code())
            .filter(existing -> !existing.getId().equals(id))
            .ifPresent(existing -> {
                throw new IllegalArgumentException("Product code already exists: " + request.code());
            });

        apply(product, request);
        return toResponse(productRepository.save(product));
    }

    @Transactional
    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new NotFoundException("Product not found: " + id);
        }
        productRepository.deleteById(id);
    }

    private void apply(Product product, ProductRequest request) {
        product.setCode(request.code());
        product.setName(request.name());
        product.setValue(request.value());
        product.getComposition().clear();
        product.getComposition().addAll(buildComposition(product, request.composition()));
    }

    private List<ProductMaterial> buildComposition(Product product, List<ProductCompositionRequest> composition) {
        List<ProductMaterial> materials = new ArrayList<>();

        for (ProductCompositionRequest item : composition) {
            RawMaterial rawMaterial = rawMaterialRepository.findByCode(item.rawMaterialCode())
                .orElseThrow(() -> new NotFoundException("Raw material not found: " + item.rawMaterialCode()));

            ProductMaterial material = new ProductMaterial();
            material.setProduct(product);
            material.setRawMaterial(rawMaterial);
            material.setQuantity(item.quantity());
            materials.add(material);
        }

        return materials;
    }

    private ProductResponse toResponse(Product product) {
        return new ProductResponse(
            product.getId(),
            product.getCode(),
            product.getName(),
            product.getValue(),
            product.getComposition().stream()
                .map(item -> new ProductCompositionResponse(
                    item.getRawMaterial().getCode(),
                    item.getRawMaterial().getName(),
                    item.getQuantity(),
                    item.getRawMaterial().getUnit()
                ))
                .toList()
        );
    }
}
