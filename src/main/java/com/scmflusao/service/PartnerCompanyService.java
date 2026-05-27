package com.scmflusao.service;

import com.scmflusao.dto.PartnerCompanyRequest;
import com.scmflusao.dto.PartnerCompanyResponse;
import com.scmflusao.exception.DuplicateResourceException;
import com.scmflusao.model.PartnerCompany;
import com.scmflusao.repository.PartnerCompanyRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PartnerCompanyService {

    private final PartnerCompanyRepository partnerCompanyRepository;

    public PartnerCompanyService(PartnerCompanyRepository partnerCompanyRepository) {
        this.partnerCompanyRepository = partnerCompanyRepository;
    }

    public PartnerCompanyResponse create(PartnerCompanyRequest request) {
        String taxId = request.taxId().trim();
        if (partnerCompanyRepository.findByTaxId(taxId).isPresent()) {
            throw new DuplicateResourceException("Company taxId already exists: " + taxId);
        }

        PartnerCompany company = new PartnerCompany();
        company.setName(request.name().trim());
        company.setTaxId(taxId);
        company.setActive(request.active());

        PartnerCompany saved = partnerCompanyRepository.save(company);
        return new PartnerCompanyResponse(saved.getId(), saved.getName(), saved.getTaxId(), saved.isActive());
    }

    public List<PartnerCompanyResponse> list() {
        return partnerCompanyRepository.findAll()
                .stream()
                .map(c -> new PartnerCompanyResponse(c.getId(), c.getName(), c.getTaxId(), c.isActive()))
                .toList();
    }
}
