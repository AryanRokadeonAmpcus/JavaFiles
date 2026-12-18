package com.aryan.dmartPathardiPhata.serviceImpl;

import com.aryan.dmartPathardiPhata.dto.DmartMapper;
import com.aryan.dmartPathardiPhata.dto.ProductResponseDto;
import com.aryan.dmartPathardiPhata.entity.Dmart;
import com.aryan.dmartPathardiPhata.enums.ProductCategory;
import com.aryan.dmartPathardiPhata.repository.DmartRepo;
import com.aryan.dmartPathardiPhata.service.DmartService;
import com.aryan.dmartPathardiPhata.specification.DmartSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class DmartServiceImpl implements DmartService {

    @Autowired
    private DmartRepo dmartRepo;

    @Override
    public List<Dmart> createProduct(List<Dmart> dmart) {
        return dmartRepo.saveAll(dmart);
    }

    @Override
    public List<Dmart> getAllProduct() {
        return dmartRepo.findAll();
    }

    @Override
    public Dmart getProductById(UUID proId) {

        return dmartRepo.findById(proId)
                .orElseThrow(() -> notFoundById(proId));
    }

    @Override
    public Dmart getProductByName(String proName) {

        Dmart product = dmartRepo.findByProName(proName);

        if (product == null) {
            throw notFoundByName(proName);
        }

        return product;
    }

    @Override
    public Dmart updateProduct(UUID proId, Dmart dmart) {

        Dmart product = dmartRepo.findById(proId)
                .orElseThrow(() -> notFoundById(proId));

        product.setProName(dmart.getProName());
        product.setPrice(dmart.getPrice());
        product.setCategory(dmart.getCategory());

        return dmartRepo.save(product);
    }

    @Override
    public Dmart updatePrice(UUID proId, double price) {

        Dmart product = dmartRepo.findById(proId)
                .orElseThrow(() -> notFoundById(proId));

        product.setPrice(price);

        return dmartRepo.save(product);
    }

    @Override
    public Dmart updatebyName(String proName, Dmart dmart) {
        Dmart product = dmartRepo.findByProName(proName);
        if (product == null) {
            throw notFoundByName(proName);
        }
        product.setProName(dmart.getProName());
        product.setPrice(dmart.getPrice());
        product.setCategory(dmart.getCategory());
        return dmartRepo.save(product);
    }

    @Override
    public void deleteProduct(UUID proId) {
        if (!dmartRepo.existsById(proId)) {
            throw notFoundById(proId);
        }
        dmartRepo.deleteById(proId);
    }

    @Override
    public void deleteProductsByIds(List<UUID> proIds) {
        for (UUID proId : proIds) {
            if (!dmartRepo.existsById(proId)) {
                throw notFoundById(proId);
            }
        }
        dmartRepo.deleteAllById(proIds);
    }

    @Override
    public List<Dmart> searchProducts(
            String name,
            Double minPrice,
            Double maxPrice) {
        Specification<Dmart> spec =
                DmartSpecification.searchProducts(
                        name, minPrice, maxPrice
                );
        return dmartRepo.findAll(spec);
    }

    @Override
    public Dmart updateCategory(
            UUID proId,
            ProductCategory category) {
        Dmart product = dmartRepo.findById(proId)
                .orElseThrow(() -> notFoundById(proId));
        product.setCategory(category);
        return dmartRepo.save(product);
    }


    @Override
    public Page<ProductResponseDto> getProduct(
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Dmart> dmartPage = dmartRepo.findAll(pageable);

        return dmartPage.map(DmartMapper::toResponse);
    }


    private ResponseStatusException notFoundById(UUID proId) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found with ID: " + proId
        );
    }

    private ResponseStatusException notFoundByName(String proName) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found with name: " + proName
        );
    }
}
