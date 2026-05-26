package com.thawanlc.validate_cpf.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thawanlc.validate_cpf.services.CPFService;
import com.thawanlc.validate_cpf.services.ValidateService.ValidateResponse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/validate")
public class ValidateController {
    @Autowired
    private CPFService cpfService;

    @GetMapping("/{cpf}")
    public ResponseEntity<ValidateResponse> validateCpf(@PathVariable String cpf) {
        return ResponseEntity.ok(cpfService.buscarCPF(cpf));
    }
    


}
