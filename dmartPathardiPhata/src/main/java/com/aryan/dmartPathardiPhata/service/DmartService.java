
package com.aryan.dmartPathardiPhata.service;

import com.aryan.dmartPathardiPhata.dto.ProductResponseDto;
import com.aryan.dmartPathardiPhata.entity.Dmart;
import com.aryan.dmartPathardiPhata.enums.ProductCategory;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface DmartService {

    List<Dmart> createProduct(List<Dmart> dmart);

    List<Dmart> getAllProduct();

    Dmart getProductById(UUID proId);

    Dmart getProductByName(String proName);

    Dmart updateProduct(UUID proId, Dmart dmart);

    Dmart updatebyName(String proName, Dmart dmart);

    Dmart updatePrice(UUID proId, double price);

    void deleteProduct(UUID proId);

    void deleteProductsByIds(List<UUID> proIds);

    List<Dmart> searchProducts(
            String name,
            Double minPrice,
            Double maxPrice
    );

    Dmart updateCategory(UUID proId, ProductCategory category);


    Page<ProductResponseDto> getProduct(
            int page,
            int size,
            String sortBy,
            String direction
    );

}
