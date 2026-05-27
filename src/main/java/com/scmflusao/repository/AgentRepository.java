package com.scmflusao.repository;

import com.scmflusao.model.Agent;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AgentRepository extends MongoRepository<Agent, String> {
    List<Agent> findByCompanyId(String companyId);
}
