package com.leo.sumatoriaarreglos.controller;

import com.leo.sumatoriaarreglos.model.SumatoriaRequest;
import com.leo.sumatoriaarreglos.model.SumatoriaResponse;
import com.leo.sumatoriaarreglos.service.SumatoriaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/sumatoria")
public class SumatoriaController {
    
    private final SumatoriaService sumatoriaService;
    
    public SumatoriaController(SumatoriaService sumatoriaService) {
        this.sumatoriaService = sumatoriaService;
    }
    
    @PostMapping("/array")
    public ResponseEntity<SumatoriaResponse> calcularSumatoriaArray(
    		@Valid @RequestBody 
    		SumatoriaRequest request) {
        SumatoriaResponse response = sumatoriaService.calcularSumatorias(request.getDatosEntrada());
        return ResponseEntity.ok(response);
    }
}