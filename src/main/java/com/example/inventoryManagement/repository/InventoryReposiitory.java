package com.example.inventoryManagement.repository;

import com.example.inventoryManagement.entity.InventoryEntity;
import lombok.Data;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InventoryReposiitory extends JpaRepository <InventoryEntity,Long> {
    public Optional<InventoryEntity> searchByProdName(String name);
}
