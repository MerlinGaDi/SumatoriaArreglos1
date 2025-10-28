package com.leo.sumatoriaarreglos.model;

public class SumatoriaResponse {
    private int totalImpar;
    private int totalPar;
    private int totalGeneral;

    public SumatoriaResponse() {}

    public SumatoriaResponse(int totalImpar, int totalPar, int totalGeneral) {
        this.totalImpar = totalImpar;
        this.totalPar = totalPar;
        this.totalGeneral = totalGeneral;
    }

    public int getTotalImpar() {
        return totalImpar;
    }

    public void setTotalImpar(int totalImpar) {
        this.totalImpar = totalImpar;
    }

    public int getTotalPar() {
        return totalPar;
    }

    public void setTotalPar(int totalPar) {
        this.totalPar = totalPar;
    }

    public int getTotalGeneral() {
        return totalGeneral;
    }

    public void setTotalGeneral(int totalGeneral) {
        this.totalGeneral = totalGeneral;
    }
}