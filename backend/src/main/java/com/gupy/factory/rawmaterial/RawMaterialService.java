package com.gupy.factory.rawmaterial;

import com.gupy.factory.rawmaterial.dto.RawMaterialRequest;
import com.gupy.factory.rawmaterial.dto.RawMaterialResponse;
import com.gupy.factory.shared.NotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RawMaterialService {

    private final RawMaterialRepository rawMaterialRepository;

    public RawMaterialService(RawMaterialRepository rawMaterialRepository) {
        this.rawMaterialRepository = rawMaterialRepository;
    }

    @Transactional(readOnly = true)
    public List<RawMaterialResponse> findAll() {
        return rawMaterialRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional
    public RawMaterialResponse create(RawMaterialRequest request) {
        rawMaterialRepository.findByCode(request.code()).ifPresent(existing -> {
            throw new IllegalArgumentException("Raw material code already exists: " + request.code());
        });
        RawMaterial material = new RawMaterial();
        apply(material, request);
        return toResponse(rawMaterialRepository.save(material));
    }

    @Transactional
    public RawMaterialResponse update(Long id, RawMaterialRequest request) {
        RawMaterial material = rawMaterialRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Raw material not found: " + id));

        rawMaterialRepository.findByCode(request.code())
            .filter(existing -> !existing.getId().equals(id))
            .ifPresent(existing -> {
                throw new IllegalArgumentException("Raw material code already exists: " + request.code());
            });

        apply(material, request);
        return toResponse(rawMaterialRepository.save(material));
    }

    @Transactional
    public void delete(Long id) {
        if (!rawMaterialRepository.existsById(id)) {
            throw new NotFoundException("Raw material not found: " + id);
        }
        rawMaterialRepository.deleteById(id);
    }

    private void apply(RawMaterial material, RawMaterialRequest request) {
        material.setCode(request.code());
        material.setName(request.name());
        material.setStockQuantity(request.stockQuantity());
        material.setUnit(request.unit());
    }

    private RawMaterialResponse toResponse(RawMaterial material) {
        return new RawMaterialResponse(
            material.getId(),
            material.getCode(),
            material.getName(),
            material.getStockQuantity(),
            material.getUnit()
        );
    }
}
