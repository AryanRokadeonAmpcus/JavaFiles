package com.aryan.dmartPathardiPhata.controller;

import com.aryan.dmartPathardiPhata.dto.ProductResponseDto;
import com.aryan.dmartPathardiPhata.entity.Dmart;
import com.aryan.dmartPathardiPhata.enums.ProductCategory;
import com.aryan.dmartPathardiPhata.repository.DmartRepo;
import com.aryan.dmartPathardiPhata.service.DmartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/dmart")

public class DmartControl {
    private DmartService dmartService;

    public DmartControl(DmartService dmartService){
        this.dmartService = dmartService;
    }
    @PostMapping("/createPro")
    public List<Dmart> createProduct(@RequestBody List<Dmart> dmart) {
//making another dto class
        return dmartService.createProduct(dmart);
    }
    //making another response class for dto both
    @GetMapping("/getAll")
    public List<Dmart> getAllProduct() {
        return dmartService.getAllProduct();
    }

    //record class
    //response entity on every api
    @GetMapping("/proId/{proId}")
    public Dmart getProductById(@PathVariable UUID proId) {

        return dmartService.getProductById(proId);
    }

    @GetMapping("/proName/{proName}")
    public Dmart getProductByName(@PathVariable String proName) {
        return dmartService.getProductByName(proName);
    }

    @GetMapping("/search")
    public List<Dmart> searchProducts(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice) {
        return dmartService.searchProducts(name, minPrice, maxPrice);
    }

    @PutMapping("/updateById/{proId}")
    public Dmart updateProduct(@PathVariable UUID proId, @RequestBody Dmart dmart) {
        return dmartService.updateProduct(proId, dmart);
    }

    @PutMapping("/updatePrice/{proId}/{price}")
    public Dmart updatePrice(@PathVariable UUID proId, @PathVariable double price) {

        return dmartService.updatePrice(proId, price);
    }

    @PutMapping("/updateByName/{proName}")
    public Dmart updateByName(@PathVariable String proName,
                              @RequestBody Dmart dmart) {

        return dmartService.updatebyName(proName, dmart);
    }

    @DeleteMapping("/del/{proId}")
    public void deleteProduct(@PathVariable UUID proId) {
        dmartService.deleteProduct(proId);
    }

    @DeleteMapping("/deleteMul")
    public String deleteMultipleProIds(
            @RequestBody List<UUID> proId) {

        dmartService.deleteProductsByIds(proId);

        return "Products deleted successfully";
    }
    @PutMapping("/updateCategory/{proId}/{category}")
    public Dmart updateCategory(
            @PathVariable UUID proId,
            @PathVariable ProductCategory category) {

        return dmartService.updateCategory(proId, category);
    }

    @GetMapping("/paginations")
    public Page<ProductResponseDto> getProduct(

            @RequestParam int page,
            @RequestParam int size,

            @RequestParam(defaultValue = "price") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        return dmartService.getProduct(page, size, sortBy, direction);
    }

}