package com.scmflusao.repository;

import com.scmflusao.model.PartnerCompany;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PartnerCompanyRepository extends MongoRepository<PartnerCompany, String> {
    Optional<PartnerCompany> findByTaxId(String taxId);
}
