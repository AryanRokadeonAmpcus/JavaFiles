
package com.aryan.dmartPathardiPhata.entity;

import com.aryan.dmartPathardiPhata.enums.ProductCategory;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "Dmart")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Dmart {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID proId;

    private String proName;

    private double price;

    @Enumerated(EnumType.STRING)
    private ProductCategory category;
}
