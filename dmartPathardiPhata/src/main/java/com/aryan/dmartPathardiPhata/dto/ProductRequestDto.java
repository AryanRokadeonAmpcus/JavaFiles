
package com.aryan.dmartPathardiPhata.dto;

import com.aryan.dmartPathardiPhata.enums.ProductCategory;
import lombok.*;

@Data
//@NoArgsConstructor
//@AllArgsConstructor
public class ProductRequestDto {

    private String proName;

    private double price;

    private ProductCategory category;
}
