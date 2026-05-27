package com.scmflusao.service;

import com.scmflusao.dto.AgentRequest;
import com.scmflusao.dto.AgentResponse;
import com.scmflusao.exception.ResourceNotFoundException;
import com.scmflusao.model.Agent;
import com.scmflusao.repository.AgentRepository;
import com.scmflusao.repository.PartnerCompanyRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AgentService {

    private final AgentRepository agentRepository;
    private final PartnerCompanyRepository partnerCompanyRepository;

    public AgentService(AgentRepository agentRepository, PartnerCompanyRepository partnerCompanyRepository) {
        this.agentRepository = agentRepository;
        this.partnerCompanyRepository = partnerCompanyRepository;
    }

    public AgentResponse create(AgentRequest request) {
        String companyId = request.companyId().trim();
        if (partnerCompanyRepository.findById(companyId).isEmpty()) {
            throw new ResourceNotFoundException("Partner company not found: " + companyId);
        }

        Agent agent = new Agent();
        agent.setName(request.name().trim());
        agent.setEmail(request.email().trim().toLowerCase());
        agent.setCompanyId(companyId);
        agent.setActive(request.active());

        Agent saved = agentRepository.save(agent);
        return new AgentResponse(saved.getId(), saved.getName(), saved.getEmail(), saved.getCompanyId(), saved.isActive());
    }

    public List<AgentResponse> listByCompany(String companyId) {
        return agentRepository.findByCompanyId(companyId)
                .stream()
                .map(a -> new AgentResponse(a.getId(), a.getName(), a.getEmail(), a.getCompanyId(), a.isActive()))
                .toList();
    }
}
