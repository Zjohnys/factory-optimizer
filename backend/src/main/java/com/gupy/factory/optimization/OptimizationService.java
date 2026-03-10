package com.gupy.factory.optimization;

import com.gupy.factory.optimization.dto.ProductionSuggestionItemResponse;
import com.gupy.factory.optimization.dto.ProductionSuggestionResponse;
import com.gupy.factory.product.ProductRepository;
import com.gupy.factory.rawmaterial.RawMaterialRepository;
import java.math.BigDecimal;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OptimizationService {

    private final ProductRepository productRepository;
    private final RawMaterialRepository rawMaterialRepository;

    public OptimizationService(ProductRepository productRepository, RawMaterialRepository rawMaterialRepository) {
        this.productRepository = productRepository;
        this.rawMaterialRepository = rawMaterialRepository;
    }

    @Transactional(readOnly = true)
    public ProductionSuggestionResponse suggestProduction() {
        Map<String, BigDecimal> stock = rawMaterialRepository.findAll().stream()
            .collect(java.util.stream.Collectors.toMap(
                raw -> raw.getCode(),
                raw -> raw.getStockQuantity()
            ));

        var suggestionItems = OptimizationCalculator.suggest(productRepository.findAll(), stock).stream()
            .map(item -> {
                BigDecimal totalValue = item.product().getValue().multiply(BigDecimal.valueOf(item.quantity()));
                return new ProductionSuggestionItemResponse(
                    item.product().getCode(),
                    item.product().getName(),
                    item.quantity(),
                    item.product().getValue(),
                    totalValue
                );
            })
            .toList();

        BigDecimal totalValue = suggestionItems.stream()
            .map(ProductionSuggestionItemResponse::totalValue)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new ProductionSuggestionResponse(suggestionItems, totalValue);
    }
}
