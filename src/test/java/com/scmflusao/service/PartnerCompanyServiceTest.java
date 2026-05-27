package com.scmflusao.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.scmflusao.dto.PartnerCompanyRequest;
import com.scmflusao.dto.PartnerCompanyResponse;
import com.scmflusao.exception.DuplicateResourceException;
import com.scmflusao.model.PartnerCompany;
import com.scmflusao.repository.PartnerCompanyRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PartnerCompanyServiceTest {

    @Mock
    private PartnerCompanyRepository partnerCompanyRepository;

    private PartnerCompanyService partnerCompanyService;

    @BeforeEach
    void setUp() {
        partnerCompanyService = new PartnerCompanyService(partnerCompanyRepository);
    }

    @Test
    void shouldCreateCompanyWhenTaxIdIsUnique() {
        PartnerCompanyRequest request = new PartnerCompanyRequest("Trans Brasil", "12345678000100", true);
        when(partnerCompanyRepository.findByTaxId("12345678000100")).thenReturn(Optional.empty());
        when(partnerCompanyRepository.save(any(PartnerCompany.class))).thenAnswer(invocation -> {
            PartnerCompany company = invocation.getArgument(0);
            return new PartnerCompany("pc-1", company.getName(), company.getTaxId(), company.isActive());
        });

        PartnerCompanyResponse response = partnerCompanyService.create(request);

        assertEquals("pc-1", response.id());
        assertEquals("Trans Brasil", response.name());
    }

    @Test
    void shouldRejectDuplicateTaxId() {
        when(partnerCompanyRepository.findByTaxId("111")).thenReturn(Optional.of(
                new PartnerCompany("pc-1", "A", "111", true)
        ));

        assertThrows(DuplicateResourceException.class,
                () -> partnerCompanyService.create(new PartnerCompanyRequest("B", "111", true)));
    }

    @Test
    void shouldListCompanies() {
        when(partnerCompanyRepository.findAll()).thenReturn(List.of(
                new PartnerCompany("pc-1", "A", "111", true),
                new PartnerCompany("pc-2", "B", "222", true)
        ));

        assertEquals(2, partnerCompanyService.list().size());
    }
}
