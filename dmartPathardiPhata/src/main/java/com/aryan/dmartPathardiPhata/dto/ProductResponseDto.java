
package com.aryan.dmartPathardiPhata.dto;

import com.aryan.dmartPathardiPhata.enums.ProductCategory;
import lombok.*;

import java.util.UUID;

@Data
//@NoArgsConstructor
//@AllArgsConstructor
public class ProductResponseDto {

    private UUID proId;

    private String proName;

    private double price;

    private ProductCategory category;
    public ProductResponseDto(UUID proId,
                              String proName,
                              double price,
                              ProductCategory productCategory){

        this.proId = proId;
        this.price = price;
        this.category = productCategory;
        this.proName = proName;


    }
}

