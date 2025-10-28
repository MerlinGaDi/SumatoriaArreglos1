package com.leo.sumatoriaarreglos.service;

import com.leo.sumatoriaarreglos.model.SumatoriaResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.util.List;

//Camabio
@Service
public class SumatoriaService {
    
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    public SumatoriaResponse calcularSumatorias(List<Object> datosEntrada) {
        int[] resultados = new int[2]; // [0]=impares, [1]=pares
        procesarArrayRecursivo(datosEntrada, resultados);
        
        int totalImpar = resultados[0];
        int totalPar = resultados[1];
        int totalGeneral = totalImpar + totalPar;
        
        return new SumatoriaResponse(totalImpar, totalPar, totalGeneral);
    }
    
    public SumatoriaResponse calcularSumatorias(String datosEntrada) {
        try {
            List<Object> datos = objectMapper.readValue(datosEntrada, 
                objectMapper.getTypeFactory().constructCollectionType(List.class, Object.class));
            return calcularSumatorias(datos);
        } catch (Exception e) {
            throw new IllegalArgumentException("Formato de datos inválido: " + e.getMessage());
        }
    }
    
    private void procesarArrayRecursivo(List<Object> array, int[] resultados) {
        for (Object elemento : array) {
            if (elemento instanceof List) {
                procesarArrayRecursivo((List<Object>) elemento, resultados);
            } else if (elemento instanceof Integer) {
                clasificarNumero((Integer) elemento, resultados);
            } else if (elemento instanceof Number) {
                int numero = ((Number) elemento).intValue();
                clasificarNumero(numero, resultados);
            }
        }
    }
    
    private void clasificarNumero(int numero, int[] resultados) {
        if (numero % 2 == 0) {
            resultados[1] += numero;
        } else {
            resultados[0] += numero;
        }
    }
}