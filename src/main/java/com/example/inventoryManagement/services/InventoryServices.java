package com.example.inventoryManagement.services;

import com.example.inventoryManagement.entity.InventoryEntity;
import com.example.inventoryManagement.exception.IdNotFoundException;
import com.example.inventoryManagement.exception.ProductNotFoundException;
import com.example.inventoryManagement.repository.InventoryReposiitory;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Transactional
@Service
public class InventoryServices {
    InventoryReposiitory inventoryReposiitory;
    public InventoryServices(InventoryReposiitory inventoryReposiitory)
    {
        this.inventoryReposiitory=inventoryReposiitory;
    }
    public String addProduct(InventoryEntity inventoryEntity)
    {

        InventoryEntity saveEntity=inventoryReposiitory.save(inventoryEntity);
 if(saveEntity.getProductId()!=null)
 {
     return "Product added successfully";
 }else
 {
     return "unable to add the product";
 }
    }


    public List<InventoryEntity> viewAllProducts()
    {
        return  inventoryReposiitory.findAll();
    }

    public InventoryEntity searchProductById(Long id) throws IdNotFoundException
    {
        return inventoryReposiitory.findById(id).orElseThrow(()->new IdNotFoundException("Id not Found"+id));

    }
    public String updateProduct(Long id,InventoryEntity inventoryEntity) throws IdNotFoundException

    {
        searchProductById(id);

        inventoryReposiitory.save(inventoryEntity);
        return "Product updated successfully";


    }
    public String deleteProduct(Long id) throws IdNotFoundException
    {
        searchProductById(id);
        inventoryReposiitory.deleteById(id);
        return "Product deleted Successfully";
    }
    public Optional<InventoryEntity> searchByName(String name) throws ProductNotFoundException

    {
        return Optional.of(inventoryReposiitory.searchByProdName(name).orElseThrow(()->new ProductNotFoundException("Product not Found"+name)));


    }




}
