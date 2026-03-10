package com.gupy.factory.product;

import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @EntityGraph(attributePaths = {"composition", "composition.rawMaterial"})
    Optional<Product> findWithCompositionById(Long id);

    @EntityGraph(attributePaths = {"composition", "composition.rawMaterial"})
    java.util.List<Product> findAll();

    Optional<Product> findByCode(String code);
}
