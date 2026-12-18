
package com.aryan.dmartPathardiPhata.dto;

import com.aryan.dmartPathardiPhata.entity.Dmart;

public class DmartMapper {
    // Request DTO to Entity
    public static Dmart toEntity(ProductRequestDto dto) {
        Dmart dmart = new Dmart();
        dmart.setProName(dto.getProName());
        dmart.setPrice(dto.getPrice());
        dmart.setCategory(dto.getCategory());
        return dmart;
    }
    // Entity to Response DTO
    public static ProductResponseDto toResponse(Dmart dmart) {
        return new ProductResponseDto(
                dmart.getProId(),
                dmart.getProName(),
                dmart.getPrice(),
                dmart.getCategory()
        );
    }
}
