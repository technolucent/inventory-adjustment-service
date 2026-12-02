package com.technolucent.inventory.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AdjustmentRepository extends JpaRepository<SkuQuantityEntity, String> {
}
