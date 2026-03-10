package com.gupy.factory.optimization;

import com.gupy.factory.product.Product;
import com.gupy.factory.product.ProductMaterial;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class OptimizationCalculator {

    private OptimizationCalculator() {
    }

    public static List<ProductionSuggestionItem> suggest(List<Product> products, Map<String, BigDecimal> stockByRawMaterialCode) {
        List<Product> sortedByValue = products.stream()
            .sorted(Comparator.comparing(Product::getValue).reversed())
            .toList();

        Result best = searchBestPlan(sortedByValue, 0, new HashMap<>(stockByRawMaterialCode));

        List<ProductionSuggestionItem> suggestion = new ArrayList<>();
        for (int i = 0; i < sortedByValue.size(); i++) {
            int quantity = best.quantities()[i];
            if (quantity > 0) {
                suggestion.add(new ProductionSuggestionItem(sortedByValue.get(i), quantity));
            }
        }

        return suggestion;
    }

    private static Result searchBestPlan(List<Product> products, int index, Map<String, BigDecimal> remaining) {
        if (index >= products.size()) {
            return new Result(BigDecimal.ZERO, new int[products.size()]);
        }

        Product current = products.get(index);
        int maxUnits = maxUnitsPossible(current.getComposition(), remaining);

        Result best = null;
        for (int units = maxUnits; units >= 0; units--) {
            Map<String, BigDecimal> nextRemaining = new HashMap<>(remaining);
            if (units > 0) {
                consumeRawMaterials(current.getComposition(), nextRemaining, units);
            }

            Result tail = searchBestPlan(products, index + 1, nextRemaining);
            BigDecimal totalValue = current.getValue().multiply(BigDecimal.valueOf(units)).add(tail.totalValue());

            int[] candidateQuantities = tail.quantities().clone();
            candidateQuantities[index] = units;
            Result candidate = new Result(totalValue, candidateQuantities);

            if (best == null || isBetter(candidate, best)) {
                best = candidate;
            }
        }

        return best;
    }

    private static boolean isBetter(Result candidate, Result currentBest) {
        int valueComparison = candidate.totalValue().compareTo(currentBest.totalValue());
        if (valueComparison > 0) {
            return true;
        }
        if (valueComparison < 0) {
            return false;
        }

        // Tie-break: favor plans that produce more units of higher-value products first.
        for (int i = 0; i < candidate.quantities().length; i++) {
            if (candidate.quantities()[i] > currentBest.quantities()[i]) {
                return true;
            }
            if (candidate.quantities()[i] < currentBest.quantities()[i]) {
                return false;
            }
        }
        return false;
    }

    private static int maxUnitsPossible(List<ProductMaterial> composition, Map<String, BigDecimal> remaining) {
        int maxUnits = Integer.MAX_VALUE;

        for (ProductMaterial item : composition) {
            BigDecimal available = remaining.getOrDefault(item.getRawMaterial().getCode(), BigDecimal.ZERO);
            BigDecimal possible = available.divide(item.getQuantity(), 0, RoundingMode.DOWN);
            maxUnits = Math.min(maxUnits, possible.intValue());
        }

        return maxUnits == Integer.MAX_VALUE ? 0 : maxUnits;
    }

    private static void consumeRawMaterials(List<ProductMaterial> composition, Map<String, BigDecimal> remaining, int units) {
        BigDecimal unitsAsDecimal = BigDecimal.valueOf(units);
        for (ProductMaterial item : composition) {
            String code = item.getRawMaterial().getCode();
            BigDecimal used = item.getQuantity().multiply(unitsAsDecimal);
            remaining.put(code, remaining.getOrDefault(code, BigDecimal.ZERO).subtract(used));
        }
    }

    public record ProductionSuggestionItem(Product product, int quantity) {
    }

    private record Result(BigDecimal totalValue, int[] quantities) {
    }
}
