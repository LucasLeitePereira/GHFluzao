package com.scmflusao.repository;

import com.scmflusao.model.Item;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ItemRepository extends MongoRepository<Item, String> {
    List<Item> findByOriginCityId(String originCityId);
}
