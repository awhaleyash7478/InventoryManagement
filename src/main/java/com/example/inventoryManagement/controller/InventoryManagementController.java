package com.example.inventoryManagement.controller;

import com.example.inventoryManagement.entity.InventoryEntity;
import com.example.inventoryManagement.exception.IdNotFoundException;
import com.example.inventoryManagement.exception.ProductNotFoundException;
import com.example.inventoryManagement.services.InventoryServices;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/inventory")
public class InventoryManagementController {
InventoryServices inventoryServices;
    public InventoryManagementController(InventoryServices inventoryServices)
{
    this.inventoryServices=inventoryServices;


}
@PostMapping
    public String addProduct(@RequestBody InventoryEntity inventoryEntity)
    {
        return  inventoryServices.addProduct(inventoryEntity);

    }
    @GetMapping

    public List<InventoryEntity> viewAlLproducts()
    {
        return inventoryServices.viewAllProducts();
    }

    @GetMapping("/{id}")
    public InventoryEntity searchProduct(@PathVariable Long id) throws IdNotFoundException
    {
        return inventoryServices.searchProductById(id);
    }
    @PutMapping("/{id}")
    public String updateProduct(@PathVariable  Long id,@RequestBody  InventoryEntity entity) throws IdNotFoundException {
        return inventoryServices.updateProduct(id,entity);
    }
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) throws IdNotFoundException
    {
        return inventoryServices.deleteProduct(id);
    }
    @GetMapping("/name/{name}")
    public Optional<InventoryEntity> getProductByName(@PathVariable String name) throws ProductNotFoundException
    {
        return inventoryServices.searchByName(name);
    }

}
