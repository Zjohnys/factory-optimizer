package com.gupy.factory.optimization;

import com.gupy.factory.product.Product;
import com.gupy.factory.product.ProductMaterial;
import com.gupy.factory.rawmaterial.RawMaterial;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class OptimizationCalculatorTest {

    @Test
    void shouldPrioritizeHigherValueProductsWhenRawMaterialConflicts() {
        RawMaterial steel = rawMaterial("STEEL");

        Product highValue = product("P-HIGH", "Premium Gear", "120.00", steel, "4");
        Product lowValue = product("P-LOW", "Basic Gear", "60.00", steel, "2");

        List<OptimizationCalculator.ProductionSuggestionItem> result = OptimizationCalculator.suggest(
            List.of(lowValue, highValue),
            Map.of("STEEL", new BigDecimal("8"))
        );

        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals("P-HIGH", result.get(0).product().getCode());
        Assertions.assertEquals(2, result.get(0).quantity());
    }

    @Test
    void shouldConsumeStockAndMoveToNextProfitableProduct() {
        RawMaterial steel = rawMaterial("STEEL");
        RawMaterial plastic = rawMaterial("PLASTIC");

        Product premium = product("P1", "Premium", "100.00", steel, "3");
        Product combo = product("P2", "Combo", "70.00", steel, "1", plastic, "2");

        List<OptimizationCalculator.ProductionSuggestionItem> result = OptimizationCalculator.suggest(
            List.of(combo, premium),
            Map.of("STEEL", new BigDecimal("5"), "PLASTIC", new BigDecimal("10"))
        );

        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals("P2", result.get(0).product().getCode());
        Assertions.assertEquals(5, result.get(0).quantity());
    }

    @Test
    void shouldMaximizeTotalValueNotOnlyUnitValue() {
        RawMaterial steel = rawMaterial("STEEL");
        RawMaterial plastic = rawMaterial("PLASTIC");

        Product expensiveUnit = product("A", "Expensive Unit", "10.00", steel, "10");
        Product betterTotal = product("B", "Better Total", "9.00", steel, "5", plastic, "5");

        List<OptimizationCalculator.ProductionSuggestionItem> result = OptimizationCalculator.suggest(
            List.of(expensiveUnit, betterTotal),
            Map.of("STEEL", new BigDecimal("10"), "PLASTIC", new BigDecimal("10"))
        );

        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals("B", result.get(0).product().getCode());
        Assertions.assertEquals(2, result.get(0).quantity());
    }

    private Product product(String code, String name, String value, RawMaterial m1, String q1) {
        Product product = new Product();
        product.setCode(code);
        product.setName(name);
        product.setValue(new BigDecimal(value));

        ProductMaterial pm1 = new ProductMaterial();
        pm1.setProduct(product);
        pm1.setRawMaterial(m1);
        pm1.setQuantity(new BigDecimal(q1));

        product.setComposition(List.of(pm1));
        return product;
    }

    private Product product(String code, String name, String value, RawMaterial m1, String q1, RawMaterial m2, String q2) {
        Product product = new Product();
        product.setCode(code);
        product.setName(name);
        product.setValue(new BigDecimal(value));

        ProductMaterial pm1 = new ProductMaterial();
        pm1.setProduct(product);
        pm1.setRawMaterial(m1);
        pm1.setQuantity(new BigDecimal(q1));

        ProductMaterial pm2 = new ProductMaterial();
        pm2.setProduct(product);
        pm2.setRawMaterial(m2);
        pm2.setQuantity(new BigDecimal(q2));

        product.setComposition(List.of(pm1, pm2));
        return product;
    }

    private RawMaterial rawMaterial(String code) {
        RawMaterial material = new RawMaterial();
        material.setCode(code);
        material.setName(code);
        material.setUnit("kg");
        material.setStockQuantity(BigDecimal.ZERO);
        return material;
    }
}
