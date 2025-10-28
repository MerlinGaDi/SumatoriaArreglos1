package com.leo.sumatoriaarreglos.model;

import java.util.List;

public class SumatoriaRequest {
    private List<Object> datosEntrada;

    public SumatoriaRequest() {}

    public SumatoriaRequest(List<Object> datosEntrada) {
        this.datosEntrada = datosEntrada;
    }

    public List<Object> getDatosEntrada() {
        return datosEntrada;
    }

    public void setDatosEntrada(List<Object> datosEntrada) {
        this.datosEntrada = datosEntrada;
    }
}