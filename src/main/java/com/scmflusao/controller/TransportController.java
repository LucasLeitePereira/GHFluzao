package com.scmflusao.controller;

import com.scmflusao.dto.TransportRequest;
import com.scmflusao.dto.TransportResponse;
import com.scmflusao.dto.TransportStatusUpdateRequest;
import com.scmflusao.service.TransportService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transports")
public class TransportController {

    private final TransportService transportService;

    public TransportController(TransportService transportService) {
        this.transportService = transportService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransportResponse create(@Valid @RequestBody TransportRequest request) {
        return transportService.create(request);
    }

    @PutMapping("/{transportId}/status")
    public TransportResponse updateStatus(@PathVariable String transportId,
                                          @Valid @RequestBody TransportStatusUpdateRequest request) {
        return transportService.updateStatus(transportId, request.status());
    }

    @GetMapping
    public List<TransportResponse> list() {
        return transportService.list();
    }
}
