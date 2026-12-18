
package com.aryan.dmartPathardiPhata.repository;

import com.aryan.dmartPathardiPhata.entity.Dmart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface DmartRepo extends
        JpaRepository<Dmart, UUID>,
        JpaSpecificationExecutor<Dmart> {

    Dmart findByProName(String proName);
}
