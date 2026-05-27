package com.scmflusao.controller;

import com.scmflusao.dto.AgentRequest;
import com.scmflusao.dto.AgentResponse;
import com.scmflusao.service.AgentService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AgentController {

    private final AgentService agentService;

    public AgentController(AgentService agentService) {
        this.agentService = agentService;
    }

    @PostMapping("/agents")
    @ResponseStatus(HttpStatus.CREATED)
    public AgentResponse create(@Valid @RequestBody AgentRequest request) {
        return agentService.create(request);
    }

    @GetMapping("/partner-companies/{companyId}/agents")
    public List<AgentResponse> listByCompany(@PathVariable String companyId) {
        return agentService.listByCompany(companyId);
    }
}
