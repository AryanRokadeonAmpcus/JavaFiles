
package com.aryan.dmartPathardiPhata.specification;

import com.aryan.dmartPathardiPhata.entity.Dmart;
import org.springframework.data.jpa.domain.Specification;

public class DmartSpecification {

    public static Specification<Dmart> searchProducts(
            String name,
            Double minPrice,
            Double maxPrice) {

        return (root, query, criteriaBuilder) -> {

            var predicate = criteriaBuilder.conjunction();

            if (name != null && !name.isBlank()) {

                predicate = criteriaBuilder.and(
                        predicate,
                        criteriaBuilder.like(
                                criteriaBuilder.lower(
                                        root.get("proName")
                                ),
                                "%" + name.toLowerCase() + "%"
                        )
                );
            }

            if (minPrice != null) {

                predicate = criteriaBuilder.and(
                        predicate,
                        criteriaBuilder.greaterThanOrEqualTo(
                                root.get("price"),
                                minPrice
                        )
                );
            }

            if (maxPrice != null) {

                predicate = criteriaBuilder.and(
                        predicate,
                        criteriaBuilder.lessThanOrEqualTo(
                                root.get("price"),
                                maxPrice
                        )
                );
            }

            return predicate;
        };
    }
}
