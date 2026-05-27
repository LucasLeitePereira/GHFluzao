package com.scmflusao.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.scmflusao.dto.AgentRequest;
import com.scmflusao.dto.AgentResponse;
import com.scmflusao.exception.ResourceNotFoundException;
import com.scmflusao.model.Agent;
import com.scmflusao.model.PartnerCompany;
import com.scmflusao.repository.AgentRepository;
import com.scmflusao.repository.PartnerCompanyRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AgentServiceTest {

    @Mock
    private AgentRepository agentRepository;

    @Mock
    private PartnerCompanyRepository partnerCompanyRepository;

    private AgentService agentService;

    @BeforeEach
    void setUp() {
        agentService = new AgentService(agentRepository, partnerCompanyRepository);
    }

    @Test
    void shouldCreateAgentWhenCompanyExists() {
        AgentRequest request = new AgentRequest("Maria", "maria@trans.com", "pc-1", true);
        when(partnerCompanyRepository.findById("pc-1")).thenReturn(Optional.of(
                new PartnerCompany("pc-1", "Trans", "111", true)
        ));
        when(agentRepository.save(any(Agent.class))).thenAnswer(invocation -> {
            Agent agent = invocation.getArgument(0);
            return new Agent("ag-1", agent.getName(), agent.getEmail(), agent.getCompanyId(), agent.isActive());
        });

        AgentResponse response = agentService.create(request);

        assertEquals("ag-1", response.id());
        assertEquals("maria@trans.com", response.email());
    }

    @Test
    void shouldRejectAgentWhenCompanyMissing() {
        when(partnerCompanyRepository.findById("missing")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> agentService.create(new AgentRequest("Ana", "ana@x.com", "missing", true)));
    }

    @Test
    void shouldListAgentsByCompany() {
        when(agentRepository.findByCompanyId("pc-1")).thenReturn(List.of(
                new Agent("ag-1", "Maria", "maria@x.com", "pc-1", true),
                new Agent("ag-2", "Ana", "ana@x.com", "pc-1", true)
        ));

        assertEquals(2, agentService.listByCompany("pc-1").size());
    }
}
