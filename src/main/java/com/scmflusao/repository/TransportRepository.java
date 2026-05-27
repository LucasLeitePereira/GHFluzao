package com.scmflusao.repository;

import com.scmflusao.model.Transport;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TransportRepository extends MongoRepository<Transport, String> {
}
