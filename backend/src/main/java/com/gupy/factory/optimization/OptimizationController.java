package com.gupy.factory.optimization;

import com.gupy.factory.optimization.dto.ProductionSuggestionResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/optimization")
public class OptimizationController {

    private final OptimizationService optimizationService;

    public OptimizationController(OptimizationService optimizationService) {
        this.optimizationService = optimizationService;
    }

    @GetMapping("/suggestion")
    public ProductionSuggestionResponse suggestProduction() {
        return optimizationService.suggestProduction();
    }
}
