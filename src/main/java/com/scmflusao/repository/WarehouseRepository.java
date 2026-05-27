package com.scmflusao.repository;

import com.scmflusao.model.Warehouse;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface WarehouseRepository extends MongoRepository<Warehouse, String> {
    List<Warehouse> findByCityId(String cityId);
}
