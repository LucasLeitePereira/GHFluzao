package com.scmflusao.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.scmflusao.config.SecurityConfig;
import com.scmflusao.dto.CountryRequest;
import com.scmflusao.dto.CountryResponse;
import com.scmflusao.service.CountryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(controllers = CountryController.class)
@Import({SecurityConfig.class, ApiExceptionHandler.class})
class CountryControllerSecurityTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CountryService countryService;

    @Test
    @WithMockUser(roles = "VISUALIZADOR")
    void shouldAllowGetForViewer() throws Exception {
        mockMvc.perform(get("/api/countries"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "VISUALIZADOR")
    void shouldDenyPostForViewer() throws Exception {
        CountryRequest request = new CountryRequest("BR", "Brasil");

        mockMvc.perform(post("/api/countries")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "OPERADOR")
    void shouldAllowPostForOperator() throws Exception {
        CountryRequest request = new CountryRequest("BR", "Brasil");
        when(countryService.create(any(CountryRequest.class))).thenReturn(new CountryResponse("1", "BR", "Brasil"));

        mockMvc.perform(post("/api/countries")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated());
    }
}
