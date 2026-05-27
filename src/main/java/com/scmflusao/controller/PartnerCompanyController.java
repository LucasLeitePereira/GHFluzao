package com.scmflusao.controller;

import com.scmflusao.dto.PartnerCompanyRequest;
import com.scmflusao.dto.PartnerCompanyResponse;
import com.scmflusao.service.PartnerCompanyService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/partner-companies")
public class PartnerCompanyController {

    private final PartnerCompanyService partnerCompanyService;

    public PartnerCompanyController(PartnerCompanyService partnerCompanyService) {
        this.partnerCompanyService = partnerCompanyService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PartnerCompanyResponse create(@Valid @RequestBody PartnerCompanyRequest request) {
        return partnerCompanyService.create(request);
    }

    @GetMapping
    public List<PartnerCompanyResponse> list() {
        return partnerCompanyService.list();
    }
}
