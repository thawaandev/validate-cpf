package com.thawanlc.validate_cpf.services;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Service
public class ValidateService {
    
    private final RestTemplate restTemplate;
    public final String token = "26564|4KYJRBbmQ3cMqb85h63FYKEgmeq3KOJB";

    public ValidateService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public static class ValidateResponse {
        private boolean valid;
        private String formatted;

        public String getFormatted() {
            return formatted;
        }

        public void setFormatted(String formatted) {
            this.formatted = formatted;
        }

        public boolean isValid() {
            return valid;
        }

        public void setValid(boolean valid) {
            this.valid = valid;
        }
    }

    public boolean validateCPF(String cpf) {
        String url = "https://api.invertexto.com/v1/validator?token=" + token + "&value=" + cpf;
        try{
            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
            return response.getStatusCode().is2xxSuccessful();
        } catch(Exception e) {
            return false;
        }

    }

    public ValidateResponse getCpfDetails(String cpf) {
        String url = "https://api.invertexto.com/v1/validator?token=" + token + "&value=" + cpf;
        try {
            ResponseEntity<ValidateResponse> response = restTemplate.getForEntity(url, ValidateResponse.class);
            return response.getStatusCode().is2xxSuccessful() ? response.getBody() : null;
        } catch(Exception e) {
            throw new RuntimeException("Erro ao puxar dados do CPF ", e);
        }
    }



}
