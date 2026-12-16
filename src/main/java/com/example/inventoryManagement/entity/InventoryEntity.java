package com.example.inventoryManagement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class InventoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;
    private String prodName;
    private String brand;
    private String category;
    private Double purchasePrice;
    private Double sellingPrice;
    private Long available;
    private String status;

}
