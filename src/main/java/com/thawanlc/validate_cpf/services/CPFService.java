package com.thawanlc.validate_cpf.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.thawanlc.validate_cpf.services.ValidateService.ValidateResponse;

@Service
public class CPFService {
    
    @Autowired
    private ValidateService validateService;

    public ValidateResponse buscarCPF(String cpf) {

        boolean cpfExiste = validateService.validateCPF(cpf);
        if(!cpfExiste) {
            throw new RuntimeException("Erro ao buscar pelo cpf " + cpf);
        }

        ValidateResponse externalCpf = validateService.getCpfDetails(cpf); 
        return externalCpf;
    }

}
